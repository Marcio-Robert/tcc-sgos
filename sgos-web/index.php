<?php
session_start();
require_once __DIR__ . '/api_client.php';

// =============================================================================
// PROCESSAMENTO DE ACOES (POST / REDIRECT / GET - PRG)
// =============================================================================
if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $acao = $_POST['acao'] ?? '';

    if ($acao === 'criar_os') {
        $descricao = trim($_POST['descricao'] ?? '');
        $clienteId = (int) ($_POST['cliente_id'] ?? 0);
        $tecnicoId = (int) ($_POST['tecnico_id'] ?? 0);

        if ($descricao === '' || $clienteId <= 0 || $tecnicoId <= 0) {
            $_SESSION['flash'] = [
                'tipo' => 'danger',
                'mensagem' => 'Todos os campos do formulário de ordem de serviço são obrigatórios.'
            ];
        } else {
            $resultado = api_criar_ordem($descricao, $clienteId, $tecnicoId);
            if ($resultado['sucesso']) {
                $idCriado = (int) ($resultado['dados']['id'] ?? 0);
                $_SESSION['flash'] = [
                    'tipo' => 'success',
                    'mensagem' => "Ordem de Serviço #{$idCriado} aberta com sucesso no backend Java!"
                ];
            } else {
                $_SESSION['flash'] = [
                    'tipo' => 'danger',
                    'mensagem' => 'Erro ao abrir ordem: ' . ($resultado['erro'] ?? 'Falha de comunicação.')
                ];
            }
        }
        header('Location: index.php');
        exit;
    }

    if ($acao === 'mudar_status') {
        $id = (int) ($_POST['id'] ?? 0);
        $novoStatus = trim($_POST['novo_status'] ?? '');

        if ($id > 0 && $novoStatus !== '') {
            $resultado = api_atualizar_status($id, $novoStatus);
            if ($resultado['sucesso']) {
                $statusLegivel = str_replace('_', ' ', strtoupper($novoStatus));
                $_SESSION['flash'] = [
                    'tipo' => 'success',
                    'mensagem' => "Status da OS #{$id} atualizado para {$statusLegivel} com sucesso!"
                ];
            } else {
                $_SESSION['flash'] = [
                    'tipo' => 'danger',
                    'mensagem' => "Não foi possível atualizar a OS #{$id}: " . ($resultado['erro'] ?? 'Falha de comunicação.')
                ];
            }
        }
        header('Location: index.php');
        exit;
    }

    if ($acao === 'criar_cliente') {
        $nome = trim($_POST['nome'] ?? '');
        $telefone = trim($_POST['telefone'] ?? '');
        $endereco = trim($_POST['endereco'] ?? '');

        if ($nome === '') {
            $_SESSION['flash'] = [
                'tipo' => 'danger',
                'mensagem' => 'O nome do cliente demandante é obrigatório.'
            ];
        } else {
            $resultado = api_criar_cliente($nome, $telefone, $endereco);
            if ($resultado['sucesso']) {
                $nomeCriado = $resultado['dados']['nome'] ?? $nome;
                $_SESSION['flash'] = [
                    'tipo' => 'success',
                    'mensagem' => "Cliente '{$nomeCriado}' cadastrado com sucesso!"
                ];
            } else {
                $_SESSION['flash'] = [
                    'tipo' => 'danger',
                    'mensagem' => 'Erro ao cadastrar cliente: ' . ($resultado['erro'] ?? 'Falha de comunicação.')
                ];
            }
        }
        header('Location: index.php');
        exit;
    }
}

$flash = $_SESSION['flash'] ?? null;
unset($_SESSION['flash']);

// =============================================================================
// CONSULTA UNICA DE DADOS NA API RESTFUL JAVA (SEM DUPLA REQUISICAO)
// =============================================================================
$filtroStatusUrl = isset($_GET['status']) ? trim($_GET['status']) : null;
$resOrdens = api_listar_ordens($filtroStatusUrl);
$apiOnline = ($resOrdens['status'] !== 0 && $resOrdens['sucesso']);
$latenciaMs = $resOrdens['latencia_ms'] ?? null;

$ordens = [];
$clientes = [];
$tecnicos = [];
$erroConexao = null;

if ($apiOnline) {
    if (is_array($resOrdens['dados'])) {
        $ordens = $resOrdens['dados'];
    }

    $resClientes = api_listar_clientes();
    if ($resClientes['sucesso'] && is_array($resClientes['dados'])) {
        $clientes = $resClientes['dados'];
    }

    $resUsuarios = api_listar_usuarios();
    if ($resUsuarios['sucesso'] && is_array($resUsuarios['dados'])) {
        $tecnicos = array_values(array_filter($resUsuarios['dados'], function ($u) {
            $perfil = $u['perfil'] ?? '';
            return $perfil === 'TECNICO' || $perfil === 'GESTOR';
        }));
    }
} else {
    $erroConexao = $resOrdens['status'] === 0
        ? 'A API RESTful Java (Spring Boot) está temporariamente indisponível. Verifique se o servidor backend está ativo.'
        : ($resOrdens['erro'] ?? 'Não foi possível carregar os dados da API Java.');
}

// Metricas em tempo real para os 5 KPIs
$totalOrdens = count($ordens);
$totalAbertas = 0;
$totalAndamento = 0;
$totalConcluidas = 0;
$totalCanceladas = 0;

foreach ($ordens as $o) {
    $st = $o['status'] ?? '';
    if ($st === 'ABERTA') $totalAbertas++;
    elseif ($st === 'EM_ANDAMENTO') $totalAndamento++;
    elseif ($st === 'CONCLUIDA') $totalConcluidas++;
    elseif ($st === 'CANCELADA') $totalCanceladas++;
}
?>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>SGOS — Sistema de Gestão de Ordens de Serviço</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
  <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="style.css">
</head>
<body>

  <!-- ========================================================================
       HEADER / NAVBAR SUPERIOR (CLEAN LIGHT TRANSLUCIDO)
       ======================================================================== -->
  <header class="header">
    <div class="container header-content">
      <a href="index.php" class="brand">
        <div class="brand-icon" aria-hidden="true">
          <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round">
            <path d="M14.7 6.3a1 1 0 0 0 0 1.4l1.6 1.6a1 1 0 0 0 1.4 0l3.77-3.77a6 6 0 0 1-7.94 7.94l-6.91 6.91a2.12 2.12 0 0 1-3-3l6.91-6.91a6 6 0 0 1 7.94-7.94l-3.76 3.76z"/>
          </svg>
        </div>
        <div class="brand-text">
          <h1>SGOS</h1>
          <span>Gestão de Ordens de Serviço</span>
        </div>
      </a>

      <div class="header-actions">
        <div class="api-badge <?= $apiOnline ? 'online' : 'offline' ?>" title="Comunicação desacoplada HTTP/REST JSON (RFC 8259)">
          <span class="pulse-dot"></span>
          <span>
            <?= $apiOnline ? 'API Online' . ($latenciaMs !== null ? " • {$latenciaMs} ms" : '') : 'API Indisponível' ?>
          </span>
        </div>

        <button type="button" class="btn btn-secondary" onclick="abrirModal('modalNovoCliente')" <?= !$apiOnline ? 'disabled' : '' ?>>
          <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round">
            <path d="M16 21v-2a4 4 0 0 0-4-4H5a4 4 0 0 0-4 4v2"></path>
            <circle cx="8.5" cy="7" r="4"></circle>
            <line x1="20" y1="8" x2="20" y2="14"></line>
            <line x1="23" y1="11" x2="17" y2="11"></line>
          </svg>
          Novo Cliente
        </button>

        <button type="button" class="btn btn-primary" onclick="abrirModal('modalNovaOS')" <?= !$apiOnline ? 'disabled' : '' ?>>
          <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.4" stroke-linecap="round" stroke-linejoin="round">
            <line x1="12" y1="5" x2="12" y2="19"></line>
            <line x1="5" y1="12" x2="19" y2="12"></line>
          </svg>
          Nova Ordem
        </button>
      </div>
    </div>
  </header>

  <!-- ========================================================================
       CONTEÚDO PRINCIPAL
       ======================================================================== -->
  <main class="container main-content">

    <?php if ($flash): ?>
      <div class="alert alert-<?= e($flash['tipo']) ?>" role="alert">
        <div class="alert-content">
          <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round">
            <?php if (($flash['tipo'] ?? '') === 'success'): ?>
              <path d="M22 11.08V12a10 10 0 1 1-5.93-9.14"></path>
              <polyline points="22 4 12 14.01 9 11.01"></polyline>
            <?php else: ?>
              <circle cx="12" cy="12" r="10"></circle>
              <line x1="12" y1="8" x2="12" y2="12"></line>
              <line x1="12" y1="16" x2="12.01" y2="16"></line>
            <?php endif; ?>
          </svg>
          <span><?= e($flash['mensagem']) ?></span>
        </div>
        <button type="button" class="alert-close" onclick="this.parentElement.remove()" aria-label="Fechar aviso">&times;</button>
      </div>
    <?php endif; ?>

    <?php if ($erroConexao): ?>
      <div class="alert alert-danger" role="alert">
        <div class="alert-content">
          <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round">
            <path d="M10.29 3.86L1.82 18a2 2 0 0 0 1.71 3h16.94a2 2 0 0 0 1.71-3L13.71 3.86a2 2 0 0 0-3.42 0z"></path>
            <line x1="12" y1="9" x2="12" y2="13"></line>
            <line x1="12" y1="17" x2="12.01" y2="17"></line>
          </svg>
          <span><strong>Aviso de Conectividade:</strong> <?= e($erroConexao) ?></span>
        </div>
      </div>
    <?php endif; ?>

    <!-- Grid de 5 KPIs Clicáveis -->
    <section class="metrics-grid" aria-label="Resumo de Ordens de Serviço">
      <button type="button" class="metric-card total active-filter" data-filter="TODOS" onclick="filtrarPorStatus('TODOS', this)">
        <div class="metric-icon">
          <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
            <path d="M16 4h2a2 2 0 0 1 2 2v14a2 2 0 0 1-2 2H6a2 2 0 0 1-2-2V6a2 2 0 0 1 2-2h2"></path>
            <rect x="8" y="2" width="8" height="4" rx="1" ry="1"></rect>
          </svg>
        </div>
        <div class="metric-info">
          <h3>Total</h3>
          <div class="metric-value"><?= $totalOrdens ?></div>
        </div>
      </button>

      <button type="button" class="metric-card aberta" data-filter="ABERTA" onclick="filtrarPorStatus('ABERTA', this)">
        <div class="metric-icon">
          <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
            <circle cx="12" cy="12" r="10"></circle>
            <polyline points="12 6 12 12 16 14"></polyline>
          </svg>
        </div>
        <div class="metric-info">
          <h3>Abertas</h3>
          <div class="metric-value"><?= $totalAbertas ?></div>
        </div>
      </button>

      <button type="button" class="metric-card andamento" data-filter="EM_ANDAMENTO" onclick="filtrarPorStatus('EM_ANDAMENTO', this)">
        <div class="metric-icon">
          <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
            <polyline points="23 4 23 10 17 10"></polyline>
            <polyline points="1 20 1 14 7 14"></polyline>
            <path d="M3.51 9a9 9 0 0 1 14.85-3.36L23 10M1 14l4.64 4.36A9 9 0 0 0 20.49 15"></path>
          </svg>
        </div>
        <div class="metric-info">
          <h3>Em Andamento</h3>
          <div class="metric-value"><?= $totalAndamento ?></div>
        </div>
      </button>

      <button type="button" class="metric-card concluida" data-filter="CONCLUIDA" onclick="filtrarPorStatus('CONCLUIDA', this)">
        <div class="metric-icon">
          <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
            <path d="M22 11.08V12a10 10 0 1 1-5.93-9.14"></path>
            <polyline points="22 4 12 14.01 9 11.01"></polyline>
          </svg>
        </div>
        <div class="metric-info">
          <h3>Concluídas</h3>
          <div class="metric-value"><?= $totalConcluidas ?></div>
        </div>
      </button>

      <button type="button" class="metric-card cancelada" data-filter="CANCELADA" onclick="filtrarPorStatus('CANCELADA', this)">
        <div class="metric-icon">
          <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
            <circle cx="12" cy="12" r="10"></circle>
            <line x1="15" y1="9" x2="9" y2="15"></line>
            <line x1="9" y1="9" x2="15" y2="15"></line>
          </svg>
        </div>
        <div class="metric-info">
          <h3>Canceladas</h3>
          <div class="metric-value"><?= $totalCanceladas ?></div>
        </div>
      </button>
    </section>

    <!-- Painel de Listagem de Ordens -->
    <section class="table-section">
      <div class="table-header">
        <div class="table-title">
          <div class="title-row">
            <h2>Painel de Ordens de Serviço</h2>
            <span class="count-pill" id="contadorVisiveis"><?= $totalOrdens ?> registro(s)</span>
          </div>
          <p>Consumo em tempo real da API RESTful Java via HTTP/JSON</p>
        </div>

        <div class="table-toolbar">
          <div class="search-box">
            <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
              <circle cx="11" cy="11" r="8"></circle>
              <line x1="21" y1="21" x2="16.65" y2="16.65"></line>
            </svg>
            <input type="search" id="campoBusca" placeholder="Buscar por ID, cliente, técnico..." oninput="aplicarFiltros()" aria-label="Buscar ordens de serviço">
          </div>

          <a href="nova_os.php" class="btn btn-secondary btn-sm desktop-only-link" title="Abrir em página dedicada">
            Formulário Dedicado
          </a>

          <button type="button" class="btn btn-secondary btn-sm" onclick="location.reload()">
            <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round">
              <polyline points="23 4 23 10 17 10"></polyline>
              <path d="M20.49 15a9 9 0 1 1-2.12-9.36L23 10"></path>
            </svg>
            Atualizar
          </button>
        </div>
      </div>

      <div class="filter-pills" role="tablist" aria-label="Filtro por status">
        <button type="button" class="filter-pill active" data-filter="TODOS" onclick="filtrarPorStatus('TODOS', this)">Todas (<?= $totalOrdens ?>)</button>
        <button type="button" class="filter-pill" data-filter="ABERTA" onclick="filtrarPorStatus('ABERTA', this)">Abertas (<?= $totalAbertas ?>)</button>
        <button type="button" class="filter-pill" data-filter="EM_ANDAMENTO" onclick="filtrarPorStatus('EM_ANDAMENTO', this)">Em Andamento (<?= $totalAndamento ?>)</button>
        <button type="button" class="filter-pill" data-filter="CONCLUIDA" onclick="filtrarPorStatus('CONCLUIDA', this)">Concluídas (<?= $totalConcluidas ?>)</button>
        <button type="button" class="filter-pill" data-filter="CANCELADA" onclick="filtrarPorStatus('CANCELADA', this)">Canceladas (<?= $totalCanceladas ?>)</button>
      </div>

      <div class="table-responsive">
        <?php if (empty($ordens)): ?>
          <div class="empty-state">
            <div class="empty-state-icon" aria-hidden="true">
              <svg width="40" height="40" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6" stroke-linecap="round" stroke-linejoin="round">
                <path d="M14 2H6a2 2 0 0 0-2 2v16a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2V8z"></path>
                <polyline points="14 2 14 8 20 8"></polyline>
                <line x1="9" y1="15" x2="15" y2="15"></line>
              </svg>
            </div>
            <p><?= $apiOnline ? 'Nenhuma ordem de serviço cadastrada até o momento.' : 'Não foi possível carregar as ordens porque a API Java está desconectada.' ?></p>
          </div>
        <?php else: ?>
          <table class="custom-table" id="tabelaOrdens">
            <thead>
              <tr>
                <th style="width: 82px;">ID</th>
                <th>Cliente</th>
                <th>Descrição do Chamado</th>
                <th>Técnico</th>
                <th>Abertura</th>
                <th>Status</th>
                <th style="text-align: right;">Ações de Fluxo</th>
              </tr>
            </thead>
            <tbody>
              <?php foreach ($ordens as $os):
                $id = (int) ($os['id'] ?? 0);
                $clienteNome = e($os['cliente']['nome'] ?? 'Cliente Desconhecido');
                $clienteTel = e($os['cliente']['telefone'] ?? '');
                $clienteEnd = e($os['cliente']['endereco'] ?? '');
                $descricao = e($os['descricao'] ?? '');
                $tecnicoNome = e($os['tecnico']['nome'] ?? 'Não Atribuído');
                $statusRaw = strtoupper((string) ($os['status'] ?? 'ABERTA'));
                $statusClass = strtolower($statusRaw);

                $dataAberturaRaw = $os['dataAbertura'] ?? '';
                $dataAberturaFormatada = 'N/D';
                if (!empty($dataAberturaRaw)) {
                    $timestamp = strtotime((string) $dataAberturaRaw);
                    if ($timestamp !== false) {
                        $dataAberturaFormatada = date('d/m/Y H:i', $timestamp);
                    }
                }
                $textoBusca = mb_strtolower("#{$id} {$clienteNome} {$descricao} {$tecnicoNome}", 'UTF-8');
              ?>
              <tr class="ordem-row" data-status="<?= e($statusRaw) ?>" data-search="<?= e($textoBusca) ?>">
                <td class="col-id" data-label="ID">#<?= str_pad((string) $id, 3, '0', STR_PAD_LEFT) ?></td>
                <td class="col-cliente" data-label="Cliente">
                  <div class="cliente-nome"><?= $clienteNome ?></div>
                  <?php if ($clienteTel !== '' || $clienteEnd !== ''): ?>
                    <div class="cliente-detalhes">
                      <?php if ($clienteTel !== ''): ?>
                        <span class="meta-item">
                          <svg width="12" height="12" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                            <path d="M22 16.92v3a2 2 0 0 1-2.18 2 19.79 19.79 0 0 1-8.63-3.07 19.5 19.5 0 0 1-6-6 19.79 19.79 0 0 1-3.07-8.67A2 2 0 0 1 4.11 2h3a2 2 0 0 1 2 1.72 12.84 12.84 0 0 0 .7 2.81 2 2 0 0 1-.45 2.11L8.09 9.91a16 16 0 0 0 6 6l1.27-1.27a2 2 0 0 1 2.11-.45 12.84 12.84 0 0 0 2.81.7A2 2 0 0 1 22 16.92z"></path>
                          </svg>
                          <?= $clienteTel ?>
                        </span>
                      <?php endif; ?>
                      <?php if ($clienteEnd !== ''): ?>
                        <span class="meta-item">
                          <svg width="12" height="12" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                            <path d="M21 10c0 7-9 13-9 13s-9-6-9-13a9 9 0 0 1 18 0z"></path>
                            <circle cx="12" cy="10" r="3"></circle>
                          </svg>
                          <?= $clienteEnd ?>
                        </span>
                      <?php endif; ?>
                    </div>
                  <?php endif; ?>
                </td>
                <td class="col-descricao" data-label="Descrição"><?= $descricao ?></td>
                <td class="col-tecnico" data-label="Técnico">
                  <span class="tecnico-chip">
                    <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                      <path d="M20 21v-2a4 4 0 0 0-4-4H8a4 4 0 0 0-4 4v2"></path>
                      <circle cx="12" cy="7" r="4"></circle>
                    </svg>
                    <?= $tecnicoNome ?>
                  </span>
                </td>
                <td class="col-data" data-label="Abertura"><?= e($dataAberturaFormatada) ?></td>
                <td data-label="Status">
                  <span class="status-badge status-<?= e($statusClass) ?>">
                    <span class="status-dot"></span>
                    <?= e(str_replace('_', ' ', $statusRaw)) ?>
                  </span>
                </td>
                <td class="col-acoes" data-label="Ações">
                  <div class="actions-group">
                    <?php if ($statusRaw === 'ABERTA'): ?>
                      <form method="POST" action="index.php" class="inline-form">
                        <input type="hidden" name="acao" value="mudar_status">
                        <input type="hidden" name="id" value="<?= $id ?>">
                        <input type="hidden" name="novo_status" value="EM_ANDAMENTO">
                        <button type="submit" class="btn btn-sm btn-action-status" title="Iniciar atendimento">
                          Iniciar
                        </button>
                      </form>
                      <form method="POST" action="index.php" class="inline-form" onsubmit="return confirm('Deseja realmente cancelar esta ordem de serviço?');">
                        <input type="hidden" name="acao" value="mudar_status">
                        <input type="hidden" name="id" value="<?= $id ?>">
                        <input type="hidden" name="novo_status" value="CANCELADA">
                        <button type="submit" class="btn btn-sm btn-action-cancelar" title="Cancelar chamado">
                          Cancelar
                        </button>
                      </form>
                    <?php elseif ($statusRaw === 'EM_ANDAMENTO'): ?>
                      <form method="POST" action="index.php" class="inline-form">
                        <input type="hidden" name="acao" value="mudar_status">
                        <input type="hidden" name="id" value="<?= $id ?>">
                        <input type="hidden" name="novo_status" value="CONCLUIDA">
                        <button type="submit" class="btn btn-sm btn-action-concluir" title="Concluir chamado">
                          Concluir
                        </button>
                      </form>
                      <form method="POST" action="index.php" class="inline-form" onsubmit="return confirm('Deseja realmente cancelar esta ordem de serviço?');">
                        <input type="hidden" name="acao" value="mudar_status">
                        <input type="hidden" name="id" value="<?= $id ?>">
                        <input type="hidden" name="novo_status" value="CANCELADA">
                        <button type="submit" class="btn btn-sm btn-action-cancelar" title="Cancelar chamado">
                          Cancelar
                        </button>
                      </form>
                    <?php else: ?>
                      <span class="immutable-tag" title="Estado terminal imutável">
                        <svg width="13" height="13" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                          <rect x="3" y="11" width="18" height="11" rx="2" ry="2"></rect>
                          <path d="M7 11V7a5 5 0 0 1 10 0v4"></path>
                        </svg>
                        Finalizada
                      </span>
                    <?php endif; ?>
                  </div>
                </td>
              </tr>
              <?php endforeach; ?>
            </tbody>
          </table>
          <div class="empty-state hidden" id="estadoSemFiltro">
            <p>Nenhuma ordem corresponde aos filtros selecionados.</p>
          </div>
        <?php endif; ?>
      </div>
    </section>

  </main>

  <!-- ========================================================================
       MODAL: ABERTURA DE NOVA ORDEM DE SERVIÇO
       ======================================================================== -->
  <div class="modal-overlay" id="modalNovaOS" onclick="fecharModalFora(event, 'modalNovaOS')" role="dialog" aria-modal="true" aria-labelledby="tituloModalOS">
    <div class="modal-card">
      <div class="modal-header">
        <h3 id="tituloModalOS">Abertura de Nova Ordem de Serviço</h3>
        <button type="button" class="modal-close" onclick="fecharModal('modalNovaOS')" aria-label="Fechar modal">&times;</button>
      </div>
      <form method="POST" action="index.php">
        <input type="hidden" name="acao" value="criar_os">
        <div class="modal-body">
          <div class="form-group">
            <label for="cliente_id">Cliente Demandante</label>
            <select name="cliente_id" id="cliente_id" class="form-control" required>
              <option value="">Selecione o cliente cadastrado...</option>
              <?php foreach ($clientes as $c): ?>
                <option value="<?= (int) $c['id'] ?>">
                  <?= e($c['nome']) ?><?= !empty($c['telefone']) ? ' — ' . e($c['telefone']) : '' ?>
                </option>
              <?php endforeach; ?>
            </select>
          </div>

          <div class="form-group">
            <label for="tecnico_id">Técnico Responsável</label>
            <select name="tecnico_id" id="tecnico_id" class="form-control" required>
              <option value="">Selecione o técnico responsável...</option>
              <?php foreach ($tecnicos as $t): ?>
                <option value="<?= (int) $t['id'] ?>">
                  <?= e($t['nome']) ?> (<?= e($t['perfil']) ?>)
                </option>
              <?php endforeach; ?>
            </select>
          </div>

          <div class="form-group">
            <label for="descricao">Descrição Detalhada do Serviço</label>
            <textarea name="descricao" id="descricao" class="form-control" maxlength="2000" placeholder="Descreva o problema relatado ou serviço técnico solicitado..." required></textarea>
          </div>
        </div>
        <div class="modal-footer">
          <button type="button" class="btn btn-secondary" onclick="fecharModal('modalNovaOS')">Cancelar</button>
          <button type="submit" class="btn btn-primary">
            <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.4" stroke-linecap="round" stroke-linejoin="round">
              <polyline points="20 6 9 17 4 12"></polyline>
            </svg>
            Registrar Ordem
          </button>
        </div>
      </form>
    </div>
  </div>

  <!-- ========================================================================
       MODAL: CADASTRO DE NOVO CLIENTE
       ======================================================================== -->
  <div class="modal-overlay" id="modalNovoCliente" onclick="fecharModalFora(event, 'modalNovoCliente')" role="dialog" aria-modal="true" aria-labelledby="tituloModalCliente">
    <div class="modal-card">
      <div class="modal-header">
        <h3 id="tituloModalCliente">Cadastro de Novo Cliente</h3>
        <button type="button" class="modal-close" onclick="fecharModal('modalNovoCliente')" aria-label="Fechar modal">&times;</button>
      </div>
      <form method="POST" action="index.php">
        <input type="hidden" name="acao" value="criar_cliente">
        <div class="modal-body">
          <div class="form-group">
            <label for="cliente_nome">Nome / Razão Social</label>
            <input type="text" name="nome" id="cliente_nome" class="form-control" maxlength="120" placeholder="Ex: Clínica Saúde Integrada Ltda" required>
          </div>

          <div class="form-group">
            <label for="cliente_telefone">Telefone</label>
            <input type="text" name="telefone" id="cliente_telefone" class="form-control" maxlength="20" placeholder="Ex: (86) 99999-0000">
          </div>

          <div class="form-group">
            <label for="cliente_endereco">Endereço</label>
            <input type="text" name="endereco" id="cliente_endereco" class="form-control" maxlength="255" placeholder="Ex: Av. Frei Serafim, 1200 — Teresina/PI">
          </div>
        </div>
        <div class="modal-footer">
          <button type="button" class="btn btn-secondary" onclick="fecharModal('modalNovoCliente')">Cancelar</button>
          <button type="submit" class="btn btn-primary">
            <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.4" stroke-linecap="round" stroke-linejoin="round">
              <polyline points="20 6 9 17 4 12"></polyline>
            </svg>
            Salvar Cliente
          </button>
        </div>
      </form>
    </div>
  </div>

  <!-- ========================================================================
       RODAPÉ
       ======================================================================== -->
  <footer class="footer">
    <div class="container">
      <p>SGOS &copy; 2026 • <strong>Sistema de Gestão de Ordens de Serviço</strong> • Arquitetura RESTful Desacoplada (Java Spring Boot + PHP 8 + MySQL)</p>
    </div>
  </footer>

  <!-- ========================================================================
       SCRIPTS JAVASCRIPT NATIVO (MODAIS, FILTROS & BUSCA INSTANTÂNEA)
       ======================================================================== -->
  <script>
    let statusAtivo = 'TODOS';

    function abrirModal(id) {
      const overlay = document.getElementById(id);
      if (!overlay) return;
      overlay.classList.add('active');
      const primeiroCampo = overlay.querySelector('select, input[type="text"], textarea');
      if (primeiroCampo) {
        setTimeout(() => primeiroCampo.focus(), 60);
      }
    }

    function fecharModal(id) {
      const overlay = document.getElementById(id);
      if (overlay) {
        overlay.classList.remove('active');
      }
    }

    function fecharModalFora(e, id) {
      if (e.target && e.target.id === id) {
        fecharModal(id);
      }
    }

    function filtrarPorStatus(status, origem) {
      statusAtivo = status;
      document.querySelectorAll('.filter-pill').forEach(el => {
        el.classList.toggle('active', el.dataset.filter === status);
      });
      document.querySelectorAll('.metric-card').forEach(el => {
        el.classList.toggle('active-filter', el.dataset.filter === status);
      });
      aplicarFiltros();
    }

    function aplicarFiltros() {
      const busca = (document.getElementById('campoBusca')?.value || '').trim().toLowerCase();
      const linhas = document.querySelectorAll('.ordem-row');
      let visiveis = 0;

      linhas.forEach(tr => {
        const matchStatus = statusAtivo === 'TODOS' || tr.dataset.status === statusAtivo;
        const matchBusca = busca === '' || (tr.dataset.search || '').includes(busca);
        const exibir = matchStatus && matchBusca;
        tr.style.display = exibir ? '' : 'none';
        if (exibir) visiveis++;
      });

      const contador = document.getElementById('contadorVisiveis');
      if (contador) {
        contador.textContent = visiveis + ' registro(s)';
      }

      const vazioFiltro = document.getElementById('estadoSemFiltro');
      if (vazioFiltro) {
        vazioFiltro.classList.toggle('hidden', !(linhas.length > 0 && visiveis === 0));
      }
    }

    document.addEventListener('keydown', function (e) {
      if (e.key === 'Escape') {
        fecharModal('modalNovaOS');
        fecharModal('modalNovoCliente');
      }
    });
  </script>
</body>
</html>
