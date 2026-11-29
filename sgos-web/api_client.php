<?php
/**
 * SGOS - Sistema de Gestao de Ordens de Servico
 * Modulo: api_client.php
 *
 * Responsabilidade:
 * Cliente HTTP desacoplado para comunicacao com a API RESTful Java (Spring Boot).
 * Nao acessa banco de dados diretamente; consome exclusivamente endpoints REST via cURL
 * com payloads em formato JSON (RFC 8259).
 */

$envApiUrl = getenv('SGOS_API_URL');
$envApiHost = getenv('SGOS_API_HOST');

if ($envApiUrl !== false && trim($envApiUrl) !== '') {
    $resolvedApiBaseUrl = rtrim(trim($envApiUrl), '/');
} elseif ($envApiHost !== false && trim($envApiHost) !== '') {
    $hostTrim = rtrim(trim($envApiHost), '/');
    if (preg_match('#^https?://#i', $hostTrim)) {
        $resolvedApiBaseUrl = preg_match('#/api$#i', $hostTrim) ? $hostTrim : "{$hostTrim}/api";
    } elseif (strpos($hostTrim, ':') !== false && strpos($hostTrim, '.') === false) {
        $resolvedApiBaseUrl = "http://{$hostTrim}/api";
    } else {
        $resolvedApiBaseUrl = "https://{$hostTrim}/api";
    }
} else {
    $resolvedApiBaseUrl = 'http://127.0.0.1:8080/api';
}

$envTimeout = getenv('SGOS_API_TIMEOUT');
$resolvedTimeout = ($envTimeout !== false && is_numeric($envTimeout))
    ? max(3, min(120, (int) $envTimeout))
    : 5;

define('API_BASE_URL', $resolvedApiBaseUrl);
define('API_TIMEOUT_SECONDS', $resolvedTimeout);

/**
 * Escapa strings para renderizacao segura em HTML (prevencao contra XSS).
 */
function e(?string $valor): string {
    return htmlspecialchars((string) ($valor ?? ''), ENT_QUOTES | ENT_SUBSTITUTE, 'UTF-8');
}

/**
 * Executa uma requisicao HTTP generica via cURL contra a API Java.
 *
 * @param string $endpoint   Caminho relativo (ex: '/ordens')
 * @param string $method     Verbo HTTP ('GET', 'POST', 'PUT', 'DELETE')
 * @param array|null $data   Payload a ser enviado no corpo em formato JSON
 * @return array             ['sucesso' => bool, 'status' => int, 'dados' => mixed, 'erro' => string|null, 'latencia_ms' => int]
 */
function api_request(string $endpoint, string $method = 'GET', ?array $data = null): array {
    $url = API_BASE_URL . $endpoint;
    $ch = curl_init();

    $headers = [
        'Accept: application/json',
        'Content-Type: application/json; charset=UTF-8'
    ];

    curl_setopt($ch, CURLOPT_URL, $url);
    curl_setopt($ch, CURLOPT_RETURNTRANSFER, true);
    curl_setopt($ch, CURLOPT_CUSTOMREQUEST, strtoupper($method));
    curl_setopt($ch, CURLOPT_TIMEOUT, API_TIMEOUT_SECONDS);
    curl_setopt($ch, CURLOPT_CONNECTTIMEOUT, min(15, API_TIMEOUT_SECONDS));
    curl_setopt($ch, CURLOPT_HTTPHEADER, $headers);

    if ($data !== null && in_array(strtoupper($method), ['POST', 'PUT', 'PATCH'], true)) {
        $jsonPayload = json_encode($data, JSON_UNESCAPED_UNICODE | JSON_UNESCAPED_SLASHES);
        curl_setopt($ch, CURLOPT_POSTFIELDS, $jsonPayload);
    }

    $response = curl_exec($ch);
    $curlErrno = curl_errno($ch);
    $curlError = curl_error($ch);
    $httpStatus = (int) curl_getinfo($ch, CURLINFO_HTTP_CODE);
    $latenciaMs = (int) round(((float) curl_getinfo($ch, CURLINFO_TOTAL_TIME)) * 1000);

    curl_close($ch);

    // Tratamento de falha de conexao (API Java offline ou porta inacessivel - CT-16)
    if ($curlErrno !== 0) {
        return [
            'sucesso' => false,
            'status' => 0,
            'dados' => null,
            'erro' => "Falha de comunicação com a API Java (cURL Erro {$curlErrno}: {$curlError}). Verifique se o backend está ativo.",
            'latencia_ms' => $latenciaMs
        ];
    }

    $decoded = is_string($response) && $response !== '' ? json_decode($response, true) : null;

    if ($httpStatus >= 200 && $httpStatus < 300) {
        return [
            'sucesso' => true,
            'status' => $httpStatus,
            'dados' => $decoded,
            'erro' => null,
            'latencia_ms' => $latenciaMs
        ];
    }

    $mensagemErro = is_array($decoded)
        ? ($decoded['mensagem'] ?? ($decoded['erro'] ?? "Erro HTTP {$httpStatus} retornado pela API Java."))
        : "Erro HTTP {$httpStatus} retornado pela API Java.";

    return [
        'sucesso' => false,
        'status' => $httpStatus,
        'dados' => $decoded,
        'erro' => $mensagemErro,
        'latencia_ms' => $latenciaMs
    ];
}

/**
 * Consulta a listagem de ordens de servico (com filtro opcional por status).
 */
function api_listar_ordens(?string $status = null): array {
    $endpoint = '/ordens';
    if ($status !== null && trim($status) !== '') {
        $endpoint .= '?status=' . rawurlencode(strtoupper(trim($status)));
    }
    return api_request($endpoint, 'GET');
}

/**
 * Consulta os detalhes de uma ordem de servico especifica por ID.
 */
function api_buscar_ordem(int $id): array {
    return api_request("/ordens/{$id}", 'GET');
}

/**
 * Cadastra uma nova ordem de servico via POST.
 */
function api_criar_ordem(string $descricao, int $clienteId, int $tecnicoId): array {
    $payload = [
        'descricao' => trim($descricao),
        'clienteId' => $clienteId,
        'tecnicoId' => $tecnicoId
    ];
    return api_request('/ordens', 'POST', $payload);
}

/**
 * Atualiza o status de uma ordem de servico via PUT.
 */
function api_atualizar_status(int $id, string $novoStatus): array {
    $payload = [
        'status' => strtoupper(trim($novoStatus))
    ];
    return api_request("/ordens/{$id}/status", 'PUT', $payload);
}

/**
 * Consulta a lista de clientes cadastrados.
 */
function api_listar_clientes(): array {
    return api_request('/clientes', 'GET');
}

/**
 * Cadastra um novo cliente demandante via POST.
 */
function api_criar_cliente(string $nome, ?string $telefone = null, ?string $endereco = null): array {
    $payload = [
        'nome' => trim($nome),
        'telefone' => ($telefone !== null && trim($telefone) !== '') ? trim($telefone) : null,
        'endereco' => ($endereco !== null && trim($endereco) !== '') ? trim($endereco) : null
    ];
    return api_request('/clientes', 'POST', $payload);
}

/**
 * Exclui um cliente pelo ID via DELETE (sujeito a integridade referencial).
 */
function api_excluir_cliente(int $id): array {
    return api_request("/clientes/{$id}", 'DELETE');
}

/**
 * Consulta a lista de usuarios/tecnicos cadastrados.
 */
function api_listar_usuarios(): array {
    return api_request('/usuarios', 'GET');
}

/**
 * Verifica a disponibilidade da API Java.
 */
function api_verificar_saude(): bool {
    $res = api_request('/ordens', 'GET');
    return $res['sucesso'] === true;
}
