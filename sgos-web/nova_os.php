<?php
session_start();
require_once __DIR__ . '/api_client.php';

$descricaoVal = '';
$clienteIdVal = 0;
$tecnicoIdVal = 0;
$erro = null;

if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $descricaoVal = trim($_POST['descricao'] ?? '');
    $clienteIdVal = (int) ($_POST['cliente_id'] ?? 0);
    $tecnicoIdVal = (int) ($_POST['tecnico_id'] ?? 0);

    if ($descricaoVal === '' || $clienteIdVal <= 0 || $tecnicoIdVal <= 0) {
        $erro = 'Todos os campos do formulário são obrigatórios.';
    } else {
        $resultado = api_criar_ordem($descricaoVal, $clienteIdVal, $tecnicoIdVal);
        if ($resultado['sucesso']) {
            $idCriado = (int) ($resultado['dados']['id'] ?? 0);
            $_SESSION['flash'] = [
                'tipo' => 'success',
                'mensagem' => "Ordem de Serviço #{$idCriado} criada com sucesso no backend Java!"
            ];
            header('Location: index.php');
            exit;
        } else {
            $erro = 'Erro ao cadastrar ordem: ' . ($resultado['erro'] ?? 'Falha de comunicação.');
        }
    }
}

// Consulta direta dos clientes sem chamada dupla previa
$resClientes = api_listar_clientes();
$apiOnline = ($resClientes['status'] !== 0 && $resClientes['sucesso']);
$latenciaMs = $resClientes['latencia_ms'] ?? null;

$clientes = [];
$tecnicos = [];

if ($apiOnline) {
    $clientes = is_array($resClientes['dados']) ? $resClientes['dados'] : [];

    $resUsuarios = api_listar_usuarios();
    if ($resUsuarios['sucesso'] && is_array($resUsuarios['dados'])) {
        $tecnicos = array_values(array_filter($resUsuarios['dados'], function ($u) {
            $perfil = $u['perfil'] ?? '';
            return $perfil === 'TECNICO' || $perfil === 'GESTOR';
        }));
    }
} elseif ($erro === null) {
    $erro = 'A API RESTful Java está indisponível no momento. Inicie o backend para carregar clientes e técnicos.';
}
?>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Nova Ordem de Serviço — SGOS</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
  <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="style.css">
</head>
<body>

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
          <span>Abertura de Chamado Técnico</span>
        </div>
      </a>

      <div class="header-actions">
        <div class="api-badge <?= $apiOnline ? 'online' : 'offline' ?>">
          <span class="pulse-dot"></span>
          <span><?= $apiOnline ? 'API Online' . ($latenciaMs !== null ? " • {$latenciaMs} ms" : '') : 'API Indisponível' ?></span>
        </div>

        <a href="index.php" class="btn btn-secondary">
          <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round">
            <line x1="19" y1="12" x2="5" y2="12"></line>
            <polyline points="12 19 5 12 12 5"></polyline>
          </svg>
          Voltar ao Painel
        </a>
      </div>
    </div>
  </header>

  <main class="container main-content" style="max-width: 720px;">
    <?php if (!empty($erro)): ?>
      <div class="alert alert-danger" role="alert">
        <div class="alert-content">
          <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round">
            <circle cx="12" cy="12" r="10"></circle>
            <line x1="12" y1="8" x2="12" y2="12"></line>
            <line x1="12" y1="16" x2="12.01" y2="16"></line>
          </svg>
          <span><strong>Atenção:</strong> <?= e($erro) ?></span>
        </div>
      </div>
    <?php endif; ?>

    <section class="table-section">
      <div class="table-header">
        <div class="table-title">
          <h2>Formulário de Nova Ordem de Serviço</h2>
          <p>Envio desacoplado via cURL POST (JSON) para a API Java Spring Boot</p>
        </div>
      </div>

      <form method="POST" action="nova_os.php" class="dedicated-form">
        <div class="form-group">
          <label for="cliente_id">Cliente Demandante</label>
          <select name="cliente_id" id="cliente_id" class="form-control" required <?= !$apiOnline ? 'disabled' : '' ?>>
            <option value="">Selecione o cliente cadastrado...</option>
            <?php foreach ($clientes as $c): ?>
              <?php $cid = (int) $c['id']; ?>
              <option value="<?= $cid ?>" <?= $clienteIdVal === $cid ? 'selected' : '' ?>>
                <?= e($c['nome']) ?><?= !empty($c['telefone']) ? ' — ' . e($c['telefone']) : '' ?>
              </option>
            <?php endforeach; ?>
          </select>
        </div>

        <div class="form-group">
          <label for="tecnico_id">Técnico Responsável</label>
          <select name="tecnico_id" id="tecnico_id" class="form-control" required <?= !$apiOnline ? 'disabled' : '' ?>>
            <option value="">Selecione o técnico responsável...</option>
            <?php foreach ($tecnicos as $t): ?>
              <?php $tid = (int) $t['id']; ?>
              <option value="<?= $tid ?>" <?= $tecnicoIdVal === $tid ? 'selected' : '' ?>>
                <?= e($t['nome']) ?> (<?= e($t['perfil']) ?>)
              </option>
            <?php endforeach; ?>
          </select>
        </div>

        <div class="form-group">
          <label for="descricao">Descrição Detalhada do Serviço</label>
          <textarea name="descricao" id="descricao" class="form-control" maxlength="2000" style="min-height: 130px;" placeholder="Descreva o problema técnico ou atendimento solicitado..." required <?= !$apiOnline ? 'disabled' : '' ?>><?= e($descricaoVal) ?></textarea>
        </div>

        <div class="form-actions-end">
          <a href="index.php" class="btn btn-secondary">Cancelar</a>
          <button type="submit" class="btn btn-primary" <?= !$apiOnline ? 'disabled' : '' ?>>
            <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.4" stroke-linecap="round" stroke-linejoin="round">
              <polyline points="20 6 9 17 4 12"></polyline>
            </svg>
            Registrar Ordem de Serviço
          </button>
        </div>
      </form>
    </section>
  </main>

  <footer class="footer">
    <div class="container">
      <p>SGOS &copy; 2026 • <strong>Sistema de Gestão de Ordens de Serviço</strong> • Arquitetura RESTful Desacoplada</p>
    </div>
  </footer>

</body>
</html>
