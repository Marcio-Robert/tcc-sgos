<?php
/**
 * SGOS - Sistema de Gestão de Ordens de Serviço
 * Módulo: api_client.php
 * 
 * Responsabilidade:
 * Cliente HTTP desacoplado para comunicação com a API RESTful Java (Spring Boot).
 * Não acessa banco de dados diretamente; consome exclusivamente endpoints REST via cURL
 * com payloads em formato JSON (RFC 8259).
 */

define('API_BASE_URL', 'http://localhost:8080/api');
define('API_TIMEOUT_SECONDS', 5);

/**
 * Executa uma requisição HTTP genérica via cURL contra a API Java.
 *
 * @param string $endpoint   Caminho relativo (ex: '/ordens')
 * @param string $method     Verbo HTTP ('GET', 'POST', 'PUT', 'DELETE')
 * @param array|null $data   Payload a ser enviado no corpo em formato JSON
 * @return array             Array associativo contendo ['sucesso' => bool, 'status' => int, 'dados' => mixed, 'erro' => string|null]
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
    curl_setopt($ch, CURLOPT_CONNECTTIMEOUT, 3);
    curl_setopt($ch, CURLOPT_HTTPHEADER, $headers);

    if ($data !== null && in_array(strtoupper($method), ['POST', 'PUT', 'PATCH'])) {
        $jsonPayload = json_encode($data, JSON_UNESCAPED_UNICODE | JSON_UNESCAPED_SLASHES);
        curl_setopt($ch, CURLOPT_POSTFIELDS, $jsonPayload);
    }

    $response = curl_exec($ch);
    $curlErrno = curl_errno($ch);
    $curlError = curl_error($ch);
    $httpStatus = (int) curl_getinfo($ch, CURLINFO_HTTP_CODE);

    curl_close($ch);

    // Tratamento de falha de conexão (API Java offline ou porta inacessível)
    if ($curlErrno !== 0) {
        return [
            'sucesso' => false,
            'status' => 0,
            'dados' => null,
            'erro' => "Falha de comunicação com a API Java (cURL Erro {$curlErrno}: {$curlError}). Verifique se a API está ativa na porta 8080."
        ];
    }

    $decoded = json_decode($response, true);

    // Se o código HTTP for 2xx, a requisição foi bem-sucedida
    if ($httpStatus >= 200 && $httpStatus < 300) {
        return [
            'sucesso' => true,
            'status' => $httpStatus,
            'dados' => $decoded,
            'erro' => null
        ];
    }

    // Se a API retornou erro de negócio ou recurso não encontrado (4xx ou 5xx)
    $mensagemErro = $decoded['mensagem'] ?? ($decoded['erro'] ?? "Erro HTTP {$httpStatus} retornado pela API Java.");

    return [
        'sucesso' => false,
        'status' => $httpStatus,
        'dados' => $decoded,
        'erro' => $mensagemErro
    ];
}

/**
 * Consulta a listagem geral de ordens de serviço.
 */
function api_listar_ordens(): array {
    return api_request('/ordens', 'GET');
}

/**
 * Consulta os detalhes de uma ordem de serviço específica por ID.
 */
function api_buscar_ordem(int $id): array {
    return api_request("/ordens/{$id}", 'GET');
}

/**
 * Cadastra uma nova ordem de serviço via POST.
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
 * Atualiza o status de uma ordem de serviço via PUT.
 */
function api_atualizar_status(int $id, string $novoStatus): array {
    $payload = [
        'status' => strtoupper(trim($novoStatus))
    ];
    return api_request("/ordens/{$id}/status", 'PUT', $payload);
}

/**
 * Consulta a lista de clientes cadastrados para popular selects da UI.
 */
function api_listar_clientes(): array {
    return api_request('/clientes', 'GET');
}

/**
 * Consulta a lista de técnicos e usuários cadastrados para popular selects da UI.
 */
function api_listar_usuarios(): array {
    return api_request('/usuarios', 'GET');
}

/**
 * Verifica o status de saúde da API Java.
 */
function api_verificar_saude(): bool {
    $res = api_request('/ordens', 'GET');
    return $res['sucesso'] === true;
}
