<?php
session_start();
require_once __DIR__ . '/api_client.php';

// =============================================================================
// PROCESSAMENTO DE AÇÕES (POST / REDIRECT / GET)
// =============================================================================
if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $acao = $_POST['acao'] ?? '';

    if ($acao === 'criar_os') {
        $descricao = trim($_POST['descricao'] ?? '');
        $clienteId = (int) ($_POST['cliente_id'] ?? 0);
        $tecnicoId = (int) ($_POST['tecnico_id'] ?? 0);

        if (empty($descricao) || $clienteId <= 0 || $tecnicoId <= 0) {
            $_SESSION['flash'] = [
                'tipo' => 'danger',
                'mensagem' => 'Todos os campos do formulário são obrigatórios.'
            ];
        } else {
            $resultado = api_criar_ordem($descricao, $clienteId, $tecnicoId);
            if ($resultado['sucesso']) {
                $idCriado = $resultado['dados']['id'] ?? '';
                $_SESSION['flash'] = [
                    'tipo' => 'success',
                    'mensagem' => "Ordem de Serviço #{$idCriado} aberta com sucesso no backend Java!"
                ];
            } else {
                $_SESSION['flash'] = [
                    'tipo' => 'danger',
                    'mensagem' => "Erro ao abrir Ordem: " . htmlspecialchars($resultado['erro'])
                ];
            }
        }
        header('Location: index.php');
        exit;
    }

    if ($acao === 'mudar_status') {
        $id = (int) ($_POST['id'] ?? 0);
        $novoStatus = trim($_POST['novo_status'] ?? '');

        if ($id > 0 && !empty($novoStatus)) {
            $resultado = api_atualizar_status($id, $novoStatus);
            if ($resultado['sucesso']) {
                $_SESSION['flash'] = [
                    'tipo' => 'success',
                    'mensagem' => "Status da OS #{$id} atualizado para '{$novoStatus}' com sucesso!"
                ];
            } else {
                $_SESSION['flash'] = [
                    'tipo' => 'danger',
                    'mensagem' => "Não foi possível atualizar o status da OS #{$id}: " . htmlspecialchars($resultado['erro'])
                ];
            }
        }
        header('Location: index.php');
        exit;
    }
}

// Recupera mensagem de feedback da sessão
$flash = $_SESSION['flash'] ?? null;
unset($_SESSION['flash']);

// =============================================================================
// CONSULTA DE DADOS NA API RESTful JAVA (DESACOPLAMENTO TOTAL)
// =============================================================================
$apiOnline = api_verificar_saude();
$ordens = [];
$clientes = [];
$tecnicos = [];
$erroConexao = null;

if ($apiOnline) {
    $resOrdens = api_listar_ordens();
    if ($resOrdens['sucesso'] && is_array($resOrdens['dados'])) {
        $ordens = $resOrdens['dados'];
    }

    $resClientes = api_listar_clientes();
    if ($resClientes['sucesso'] && is_array($resClientes['dados'])) {
        $clientes = $resClientes['dados'];
    }

    $resUsuarios = api_listar_usuarios();
    if ($resUsuarios['sucesso'] && is_array($resUsuarios['dados'])) {
        $tecnicos = array_filter($resUsuarios['dados'], function($u) {
            return ($u['perfil'] ?? '') === 'TECNICO' || ($u['perfil'] ?? '') === 'GESTOR';
        });
    }
} else {
    $erroConexao = "A API RESTful Java (Spring Boot) está temporariamente inacessível na porta 8080. Verifique se o servidor backend está ativo.";
}

// Cálculo das métricas para os cards de KPIs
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
  <title>SGOS - Sistema de Gestão de Ordens de Serviço</title>
  <link rel="stylesheet" href="style.css">
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
</head>
<body>

  <!-- ========================================================================
       HEADER / NAVBAR SUPERIOR
       ======================================================================== -->
  <header class="header">
    <div class="container header-content">
      <a href="index.php" class="brand">
        <div class="brand-icon">
          <svg width="22" height="22" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5" stroke-linecap="round" stroke-linejoin="round">
            <path d="M14.7 6.3a1 1 0 0 0 0 1.4l1.6 1.6a1 1 0 0 0 1.4 0l3.77-3.77a6 6 0 0 1-7.94 7.94l-6.91 6.91a2.12 2.12 0 0 1-3-3l6.91-6.91a6 6 0 0 1 7.94-7.94l-3.76 3.76z"/>
          </svg>
        </div>
        <div class="brand-text">
          <h1>SGOS</h1>
          <span>Gestão Integrada de Ordens de Serviço</span>
        </div>
      </a>

      <div class="header-actions">
        <!-- Indicador de Status da API Java -->
        <div class="api-badge <?= $apiOnline ? 'online' : 'offline' ?>" title="Comunicação desacoplada HTTP/REST com a API Java (porta 8080)">
          <span class="pulse-dot"></span>
          <span>API Java: <?= $apiOnline ? 'Conectada (200 OK)' : 'Indisponível' ?></span>
        </div>

        <button type="button" class="btn btn-primary" onclick="abrirModalNovaOS()">
          <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5" stroke-linecap="round" stroke-linejoin="round">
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
  <main class="container">

    <!-- Mensagens de Feedback Flash -->
    <?php if ($flash): ?>
      <div class="alert alert-<?= $flash['tipo'] ?>">
        <span><?= $flash['mensagem'] ?></span>
        <button type="button" class="modal-close" onclick="this.parentElement.style.display='none'">&times;</button>
      </div>
    <?php endif; ?>

    <?php if ($erroConexao): ?>
      <div class="alert alert-danger">
        <span><strong>Aviso de Conectividade:</strong> <?= htmlspecialchars($erroConexao) ?></span>
      </div>
    <?php endif; ?>

    <!-- Grid de Métricas (KPIs Executivos) -->
    <section class="metrics-grid">
      <div class="metric-card total">
        <div class="metric-icon">
          <svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
            <path d="M16 4h2a2 2 0 0 1 2 2v14a2 2 0 0 1-2 2H6a2 2 0 0 1-2-2V6a2 2 0 0 1 2-2h2"></path>
            <rect x="8" y="2" width="8" height="4" rx="1" ry="1"></rect>
          </svg>
        </div>
        <div class="metric-info">
          <h3>Total de Ordens</h3>
          <div class="metric-value"><?= $totalOrdens ?></div>
        </div>
      </div>

      <div class="metric-card aberta">
        <div class="metric-icon">
          <svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
            <circle cx="12" cy="12" r="10"></circle>
            <polyline points="12 6 12 12 16 14"></polyline>
          </svg>
        </div>
        <div class="metric-info">
          <h3>Abertas</h3>
          <div class="metric-value"><?= $totalAbertas ?></div>
        </div>
      </div>

      <div class="metric-card andamento">
        <div class="metric-icon">
          <svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
            <polyline points="23 4 23 10 17 10"></polyline>
            <polyline points="1 20 1 14 7 14"></polyline>
            <path d="M3.51 9a9 9 0 0 1 14.85-3.36L23 10M1 14l4.64 4.36A9 9 0 0 0 20.49 15"></path>
          </svg>
        </div>
        <div class="metric-info">
          <h3>Em Andamento</h3>
          <div class="metric-value"><?= $totalAndamento ?></div>
        </div>
      </div>

      <div class="metric-card concluida">
        <div class="metric-icon">
          <svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
            <path d="M22 11.08V12a10 10 0 1 1-5.93-9.14"></path>
            <polyline points="22 4 12 14.01 9 11.01"></polyline>
          </svg>
        </div>
        <div class="metric-info">
          <h3>Concluídas</h3>
          <div class="metric-value"><?= $totalConcluidas ?></div>
        </div>
      </div>
    </section>

    <!-- Tabela Geral de Ordens de Serviço -->
    <section class="table-section">
      <div class="table-header">
        <div class="table-title">
          <h2>Painel Geral de Ordens de Serviço</h2>
          <p>Dados consumidos em tempo real da API Java RESTful via HTTP JSON (RFC 8259)</p>
        </div>
        <div class="table-actions">
          <button type="button" class="btn btn-secondary btn-sm" onclick="location.reload()">
            <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
              <polyline points="23 4 23 10 17 10"></polyline>
              <path d="M20.49 15a9 9 0 1 1-2.12-9.36L23 10"></path>
            </svg>
            Atualizar
          </button>
        </div>
      </div>

      <div class="table-responsive">
        <?php if (empty($ordens)): ?>
          <div class="empty-state">
            <div class="empty-state-icon">📋</div>
            <p>Nenhuma ordem de serviço encontrada no momento ou backend desconectado.</p>
          </div>
        <?php else: ?>
          <table class="custom-table">
            <thead>
              <tr>
                <th style="width: 70px;">ID</th>
                <th>Cliente</th>
                <th>Descrição do Chamado</th>
                <th>Técnico Responsável</th>
                <th>Abertura</th>
                <th>Status</th>
                <th style="text-align: right;">Ações de Fluxo</th>
              </tr>
            </thead>
            <tbody>
              <?php foreach ($ordens as $os): 
                $id = (int) ($os['id'] ?? 0);
                $clienteNome = htmlspecialchars($os['cliente']['nome'] ?? 'Cliente Desconhecido');
                $clienteTel = htmlspecialchars($os['cliente']['telefone'] ?? '');
                $clienteEnd = htmlspecialchars($os['cliente']['endereco'] ?? '');
                $descricao = htmlspecialchars($os['descricao'] ?? '');
                $tecnicoNome = htmlspecialchars($os['tecnico']['nome'] ?? 'Não Atribuído');
                $statusRaw = $os['status'] ?? 'ABERTA';
                $statusClass = strtolower($statusRaw);
                
                // Formatação amigável de data
                $dataAberturaRaw = $os['dataAbertura'] ?? '';
                $dataAberturaFormatada = 'N/D';
                if (!empty($dataAberturaRaw)) {
                    $timestamp = strtotime($dataAberturaRaw);
                    if ($timestamp) {
                        $dataAberturaFormatada = date('d/m/Y H:i', $timestamp);
                    }
                }
              ?>
              <tr>
                <td class="col-id">#<?= str_pad($id, 3, '0', STR_PAD_LEFT) ?></td>
                <td class="col-cliente">
                  <div class="cliente-nome"><?= $clienteNome ?></div>
                  <?php if ($clienteTel || $clienteEnd): ?>
                    <div class="cliente-detalhes"><?= $clienteTel ? "📞 {$clienteTel}" : '' ?> <?= $clienteEnd ? "• 📍 {$clienteEnd}" : '' ?></div>
                  <?php endif; ?>
                </td>
                <td class="col-descricao"><?= $descricao ?></td>
                <td class="col-tecnico">
                  <span style="display: inline-flex; align-items: center; gap: 6px;">
                    <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                      <path d="M20 21v-2a4 4 0 0 0-4-4H8a4 4 0 0 0-4 4v2"></path>
                      <circle cx="12" cy="7" r="4"></circle>
                    </svg>
                    <?= $tecnicoNome ?>
                  </span>
                </td>
                <td class="col-data"><?= $dataAberturaFormatada ?></td>
                <td>
                  <span class="status-badge status-<?= $statusClass ?>">
                    ● <?= str_replace('_', ' ', $statusRaw) ?>
                  </span>
                </td>
                <td style="text-align: right;">
                  <div class="actions-group" style="justify-content: flex-end;">
                    <?php if ($statusRaw === 'ABERTA'): ?>
                      <form method="POST" action="index.php" style="display: inline;">
                        <input type="hidden" name="acao" value="mudar_status">
                        <input type="hidden" name="id" value="<?= $id ?>">
                        <input type="hidden" name="novo_status" value="EM_ANDAMENTO">
                        <button type="submit" class="btn btn-sm btn-action-status" title="Iniciar atendimento">
                          Iniciar
                        </button>
                      </form>
                    <?php elseif ($statusRaw === 'EM_ANDAMENTO'): ?>
                      <form method="POST" action="index.php" style="display: inline;">
                        <input type="hidden" name="acao" value="mudar_status">
                        <input type="hidden" name="id" value="<?= $id ?>">
                        <input type="hidden" name="novo_status" value="CONCLUIDA">
                        <button type="submit" class="btn btn-sm btn-action-concluir" title="Concluir chamado">
                          Concluir
                        </button>
                      </form>
                      <form method="POST" action="index.php" style="display: inline;" onsubmit="return confirm('Deseja realmente cancelar esta OS?');">
                        <input type="hidden" name="acao" value="mudar_status">
                        <input type="hidden" name="id" value="<?= $id ?>">
                        <input type="hidden" name="novo_status" value="CANCELADA">
                        <button type="submit" class="btn btn-sm btn-action-cancelar" title="Cancelar chamado">
                          Cancelar
                        </button>
                      </form>
                    <?php else: ?>
                      <span style="font-size: 0.75rem; color: var(--text-dim);">Finalizada</span>
                    <?php endif; ?>
                  </div>
                </td>
              </tr>
              <?php endforeach; ?>
            </tbody>
          </table>
        <?php endif; ?>
      </div>
    </section>

  </main>

  <!-- ========================================================================
       MODAL DE CADASTRO: NOVA ORDEM DE SERVIÇO
       ======================================================================== -->
  <div class="modal-overlay" id="modalNovaOS" onclick="fecharModalFora(event)">
    <div class="modal-card">
      <div class="modal-header">
        <h3>Abertura de Nova Ordem de Serviço</h3>
        <button type="button" class="modal-close" onclick="fecharModalNovaOS()">&times;</button>
      </div>
      <form method="POST" action="index.php">
        <input type="hidden" name="acao" value="criar_os">
        <div class="modal-body">
          <div class="form-group">
            <label for="cliente_id">Cliente Demandante</label>
            <select name="cliente_id" id="cliente_id" class="form-control" required>
              <option value="">Selecione o cliente cadastrado...</option>
              <?php foreach ($clientes as $c): ?>
                <option value="<?= $c['id'] ?>">
                  <?= htmlspecialchars($c['nome']) ?> <?= !empty($c['telefone']) ? ' - ' . htmlspecialchars($c['telefone']) : '' ?>
                </option>
              <?php endforeach; ?>
            </select>
          </div>

          <div class="form-group">
            <label for="tecnico_id">Técnico Responsável</label>
            <select name="tecnico_id" id="tecnico_id" class="form-control" required>
              <option value="">Selecione o técnico responsável...</option>
              <?php foreach ($tecnicos as $t): ?>
                <option value="<?= $t['id'] ?>">
                  <?= htmlspecialchars($t['nome']) ?> (<?= htmlspecialchars($t['perfil']) ?>)
                </option>
              <?php endforeach; ?>
            </select>
          </div>

          <div class="form-group">
            <label for="descricao">Descrição Detalhada do Problema / Serviço</label>
            <textarea name="descricao" id="descricao" class="form-control" placeholder="Ex: Substituição da placa de rede do servidor de banco e teste de conexão..." required></textarea>
          </div>
        </div>
        <div class="modal-footer">
          <button type="button" class="btn btn-secondary" onclick="fecharModalNovaOS()">Cancelar</button>
          <button type="submit" class="btn btn-primary">
            <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5" stroke-linecap="round" stroke-linejoin="round">
              <polyline points="20 6 9 17 4 12"></polyline>
            </svg>
            Registrar Ordem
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
       SCRIPTS JAVASCRIPT NATIVO (INTERATIVIDADE DA UI)
       ======================================================================== -->
  <script>
    function abrirModalNovaOS() {
      document.getElementById('modalNovaOS').classList.add('active');
    }

    function fecharModalNovaOS() {
      document.getElementById('modalNovaOS').classList.remove('active');
    }

    function fecharModalFora(e) {
      if (e.target.id === 'modalNovaOS') {
        fecharModalNovaOS();
      }
    }

    document.addEventListener('keydown', function(e) {
      if (e.key === 'Escape') {
        fecharModalNovaOS();
      }
    });
  </script>
</body>
</html>
