package com.tcc.sgos.config;

import com.tcc.sgos.models.Cliente;
import com.tcc.sgos.models.OrdemServico;
import com.tcc.sgos.models.PerfilUsuario;
import com.tcc.sgos.models.StatusOrdem;
import com.tcc.sgos.models.Usuario;
import com.tcc.sgos.repositories.ClienteRepository;
import com.tcc.sgos.repositories.OrdemServicoRepository;
import com.tcc.sgos.repositories.UsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Popula dados iniciais de demonstração de forma idempotente quando o banco
 * estiver vazio (ex.: primeiro deploy em nuvem com TiDB Cloud / MySQL).
 */
@Component
public class DataSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

    private final UsuarioRepository usuarioRepository;
    private final ClienteRepository clienteRepository;
    private final OrdemServicoRepository ordemServicoRepository;

    public DataSeeder(UsuarioRepository usuarioRepository,
                      ClienteRepository clienteRepository,
                      OrdemServicoRepository ordemServicoRepository) {
        this.usuarioRepository = usuarioRepository;
        this.clienteRepository = clienteRepository;
        this.ordemServicoRepository = ordemServicoRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (usuarioRepository.count() > 0
                || clienteRepository.count() > 0
                || ordemServicoRepository.count() > 0) {
            return;
        }

        Usuario gestor = new Usuario(null, "Carlos Eduardo (Gestor)", "carlos.gestor@sgos.com.br", "123456", PerfilUsuario.GESTOR, null);
        Usuario tecnicoLucas = new Usuario(null, "Lucas Oliveira (Técnico)", "lucas.tecnico@sgos.com.br", "123456", PerfilUsuario.TECNICO, null);
        Usuario tecnicoMariana = new Usuario(null, "Mariana Costa (Técnica)", "mariana.tecnico@sgos.com.br", "123456", PerfilUsuario.TECNICO, null);
        usuarioRepository.saveAll(List.of(gestor, tecnicoLucas, tecnicoMariana));

        Cliente c1 = new Cliente(null, "Tech Solutions Informática Ltda", "(11) 98765-4321", "Av. Paulista, 1000 - Bela Vista, São Paulo - SP", null);
        Cliente c2 = new Cliente(null, "Hospital Santa Clara", "(11) 97654-3210", "Rua das Flores, 500 - Jardim América, São Paulo - SP", null);
        Cliente c3 = new Cliente(null, "Escola Nova Geração", "(11) 96543-2109", "Rua Rui Barbosa, 120 - Bela Vista, São Paulo - SP", null);
        clienteRepository.saveAll(List.of(c1, c2, c3));

        List<OrdemServico> ordens = List.of(
                new OrdemServico(null, "Manutenção preventiva no servidor de arquivos principal e verificação do volume RAID 5.", LocalDateTime.of(2026, 10, 10, 9, 30), StatusOrdem.ABERTA, c1, tecnicoLucas),
                new OrdemServico(null, "Substituição de placa-mãe e fonte na estação de trabalho da triagem médica.", LocalDateTime.of(2026, 10, 11, 11, 15), StatusOrdem.EM_ANDAMENTO, c2, tecnicoMariana),
                new OrdemServico(null, "Troca de switch de borda de 24 portas no rack do 2º andar e identificação de cabeamento.", LocalDateTime.of(2026, 10, 11, 14, 0), StatusOrdem.EM_ANDAMENTO, c1, tecnicoLucas),
                new OrdemServico(null, "Configuração de rede Wi-Fi corporativa para convidados com isolamento de VLAN.", LocalDateTime.of(2026, 10, 9, 16, 45), StatusOrdem.CONCLUIDA, c3, tecnicoMariana),
                new OrdemServico(null, "Instalação de novo ponto de rede de fibra no laboratório (cancelado por contingenciamento da diretoria).", LocalDateTime.of(2026, 10, 8, 10, 0), StatusOrdem.CANCELADA, c3, tecnicoLucas)
        );
        ordemServicoRepository.saveAll(ordens);

        log.info("Carga inicial SGOS inserida com sucesso (3 usuarios, 3 clientes, 5 ordens).");
    }
}
