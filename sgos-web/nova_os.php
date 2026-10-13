<?php
session_start();
require_once __DIR__ . '/api_client.php';

// Processamento do formulário de criação
if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $descricao = trim($_POST['descricao'] ?? '');
    $clienteId = (int) ($_POST['cliente_id'] ?? 0);
    $tecnicoId = (int) ($_POST['tecnico_id'] ?? 0);

    if (empty($descricao) || $clienteId <= 0 || $tecnicoId <= 0) {
        $erro = 'Todos os campos do formulário são obrigatórios.';
    } else {
        $resultado = api_criar_ordem($descricao, $clienteId, $tecnicoId);
        if ($resultado['sucesso']) {
            $idCriado = $resultado['dados']['id'] ?? '';
            $_SESSION['flash'] = [
                'tipo' => 'success',
                'mensagem' => "Ordem de Serviço #{$idCriado} criada com sucesso via POST RESTful!"
            ];
            header('Location: index.php');
            exit;
        } else {
            $erro = "Erro ao cadastrar ordem: " . ($resultado['erro'] ?? 'Falha de comunicação.');
        }
    }
}

// Busca dados da API Java para os selects
$apiOnline = api_verificar_saude();
$clientes = [];
$tecnicos = [];

if ($apiOnline) {
    $resClientes = api_listar_clientes();
    if ($resClientes['sucesso']) $clientes = $resClientes['dados'] ?? [];

    $resUsuarios = api_listar_usuarios();
    if ($resUsuarios['sucesso'] && is_array($resUsuarios['dados'])) {
        $tecnicos = array_filter($resUsuarios['dados'], function($u) {
            return ($u['perfil'] ?? '') === 'TECNICO' || ($u['perfil'] ?? '') === 'GESTOR';
        });
    }
}
?>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Nova Ordem de Serviço - SGOS</title>
  <link rel="stylesheet" href="style.css">
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
</head>
<body>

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
          <span>Abertura de Chamado Técnico</span>
        </div>
      </a>

      <div class="header-actions">
        <a href="index.php" class="btn btn-secondary">
          &larr; Voltar ao Painel
        </a>
      </div>
    </div>
  </header>

  <main class="container" style="max-width: 680px; margin-top: 40px; margin-bottom: 60px;">
    <?php if (!empty($erro)): ?>
      <div class="alert alert-danger" style="margin-bottom: 24px;">
        <span><strong>Atenção:</strong> <?= htmlspecialchars($erro) ?></span>
      </div>
    <?php endif; ?>

    <div class="table-section">
      <div class="table-header">
        <div class="table-title">
          <h2>Formulário de Nova Ordem de Serviço</h2>
          <p>Os dados serão despachados via cURL POST para a API Java Spring Boot</p>
        </div>
      </div>

      <form method="POST" action="nova_os.php">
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
          <textarea name="descricao" id="descricao" class="form-control" style="min-height: 120px;" placeholder="Ex: Substituição da placa-mãe da estação de trabalho da triagem e formatação do sistema operacional..." required></textarea>
        </div>

        <div style="display: flex; justify-content: flex-end; gap: 12px; margin-top: 24px;">
          <a href="index.php" class="btn btn-secondary">Cancelar</a>
          <button type="submit" class="btn btn-primary">
            <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5" stroke-linecap="round" stroke-linejoin="round">
              <polyline points="20 6 9 17 4 12"></polyline>
            </svg>
            Registrar Ordem de Serviço
          </button>
        </div>
      </form>
    </div>
  </main>

  <footer class="footer">
    <div class="container">
      <p>SGOS &copy; 2026 • <strong>Sistema de Gestão de Ordens de Serviço</strong></p>
    </div>
  </footer>

</body>
</html>
