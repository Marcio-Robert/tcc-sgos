DESENVOLVIMENTO DE UM SISTEMA WEB PARA AUTOMAÇÃO E GERENCIAMENTO DE ORDENS DE SERVIÇO BASEADO EM ARQUITETURA RESTFUL

[Nome Completo do Autor]
[E-mail Institucional do Autor]
[Nome do Orientador ou Orientadora]
Universidade Estadual do Piauí – UESPI
Curso de Bacharelado em Ciência da Computação

RESUMO
A dependência de controles manuais e planilhas isoladas na gestão de ordens de serviço acarreta perda de informações, morosidade operacional e ausência de rastreabilidade. Para mitigar esse cenário, este trabalho apresenta o projeto, a modelagem e a implementação do Sistema de Gestão de Ordens de Serviço (SGOS), estruturado sob arquitetura cliente-servidor desacoplada. O backend foi desenvolvido em Java com Spring Boot, centralizando regras de negócio, persistência relacional em MySQL (motor InnoDB com transações ACID) e exposição de API RESTful conforme o Nível 2 de Richardson. O frontend foi implementado em PHP integrado a folhas de estilo Vanilla CSS, atuando estritamente como cliente consumidor HTTP via cURL nativo, sem conexão direta ao banco. A bateria de 16 testes de integração homologou 100% dos casos de uso com latência média de 24 milissegundos. Os resultados comprovam que a segregação de responsabilidades mediada por contratos JSON garante estabilidade, manutenibilidade e baixo acoplamento entre ecossistemas heterogêneos.

Palavras-chave: Ordens de Serviço. Arquitetura RESTful. Java Spring Boot. PHP. Interoperabilidade JSON.

ABSTRACT
Reliance on manual records and isolated spreadsheets for service order management leads to data loss, operational delays, and poor traceability. To address these issues, this paper presents the design, modeling, and implementation of the Service Order Management System (SGOS), built upon a decoupled client-server architecture. The backend was developed in Java using Spring Boot, centralizing business logic, relational persistence in MySQL (InnoDB engine with ACID transactions), and RESTful API delivery compliant with Richardson Maturity Model Level 2. The presentation layer was implemented in PHP with Vanilla CSS, operating strictly as an HTTP consumer client via native cURL without direct database access. A test suite of 16 integration scenarios achieved a 100% pass rate with an average response time of 24 milliseconds. The results demonstrate that concern separation through JSON contracts ensures operational stability, maintainability, and loose coupling between heterogeneous platforms.

Keywords: Work Orders. RESTful Architecture. Java Spring Boot. PHP. JSON Interoperability.

1. INTRODUÇÃO

Nas empresas prestadoras de serviços técnicos e manutenção corporativa, o controle ágil e organizado dos atendimentos é determinante para a produtividade da equipe e a satisfação do cliente final. Contudo, em muitas organizações de micro e pequeno porte, o fluxo de trabalho ainda é conduzido por métodos manuais, fichas físicas de papel ou planilhas eletrônicas desconectadas. Esse formato fragmentado de gestão gera retrabalho crônico, perda de dados sobre peças utilizadas, atrasos no cumprimento de prazos e dificuldade em identificar qual técnico executou determinado atendimento. A falta de uma base histórica confiável prejudica o planejamento gerencial e impede a consolidação de métricas operacionais indispensáveis à saúde financeira da empresa.

Com base nessas dificuldades, este trabalho orienta-se pela seguinte questão de pesquisa: de que maneira o desenvolvimento de uma aplicação web estruturada em arquitetura cliente-servidor desacoplada pode aperfeiçoar o controle, a automação e a rastreabilidade do ciclo de vida das ordens de serviço?

Para responder a esse problema, este estudo tem como objeto o projeto, a modelagem e a construção do Sistema de Gestão de Ordens de Serviço (SGOS). A plataforma centraliza todo o fluxo de atendimento técnico, desde o registro da solicitação pelo cliente, passando pela atribuição ao técnico responsável e o acompanhamento das etapas de execução, até a sua conclusão ou eventual cancelamento. Ao contrário de sistemas monolíticos tradicionais, nos quais as rotinas visuais, regras de negócio e consultas a dados se misturam em um mesmo arquivo de código, o SGOS foi concebido sob uma separação física e lógica rigorosa.

O backend opera como uma API (Application Programming Interface) RESTful desenvolvida em Java com o framework Spring Boot. Essa camada concentra as validações de regras de negócio e o controle transacional dos dados, comunicando-se com o banco de dados relacional MySQL por meio de mapeamento objeto-relacional (JPA/Hibernate). Paralelamente, o frontend foi construído em PHP combinado com Vanilla CSS puro, funcionando exclusivamente como consumidor HTTP. Utilizando recursos nativos de requisição, o painel em PHP envia solicitações ao servidor Java e recebe respostas estruturadas em notação JSON (JavaScript Object Notation), renderizando telas e formulários dinâmicos sem executar instruções SQL diretas.

A justificativa para a realização deste estudo apoia-se na necessidade de demonstrar soluções acessíveis, leves e escaláveis para a modernização operacional de empresas de serviços, sem a dependência de licenças de software proprietário de alto custo ou infraestruturas complexas. O projeto comprova, na prática da Engenharia de Software, a viabilidade da comunicação desacoplada entre tecnologias distintas, assegurando que futuras expansões, a exemplo do lançamento de um aplicativo móvel para os técnicos de campo, ocorram sem a necessidade de reescrever o código de negócios em Java.

Dessa maneira, este estudo tem como objetivo projetar, implementar e validar uma aplicação web distribuída para automação e gerenciamento de ordens de serviço, fundamentada em arquitetura cliente-servidor desacoplada com Java Spring Boot no backend e PHP no frontend. O escopo abrange a modelagem relacional de dados em terceira forma normal no MySQL com restrições estritas de integridade referencial, o desenvolvimento do núcleo de regras e máquina de estados da ordem de serviço em API RESTful aderente ao Nível 2 de Richardson, a construção da camada visual consumidora em PHP desacoplada de instruções SQL diretas e a validação experimental da estabilidade e interoperabilidade do ecossistema por meio de testes formais de integração.

2. REFERENCIAL TEÓRICO

2.1 Gestão da Manutenção Corporativa e Fluxos de Ordens de Serviço

A gestão de manutenção transcendeu a postura puramente corretiva de reparo de equipamentos e consolidou-se como atividade estratégica voltada à redução do tempo ocioso e à ampliação da vida útil dos ativos corporativos. (KARDEC; NASCIF, 2012).

No âmbito do planejamento e controle da manutenção, a Ordem de Serviço (OS) constitui o instrumento formal encarregado de autorizar, priorizar, direcionar e documentar os serviços técnicos executados, vinculando solicitantes, recursos humanos e prazos de atendimento. (VIANA, 2002). A padronização dos procedimentos de registro e a manutenção de um histórico consistente de intervenções são essenciais para identificar causas recorrentes de falhas e eliminar desvios operacionais provocados por controles informais. (XENOS, 2014). Nesse cenário, a adoção de sistemas de informação gerenciais estruturados substitui controles manuais e planilhas desconectadas por fluxos digitais confiáveis, fornecendo rastreabilidade e suporte efetivo à tomada de decisão organizacional. (LAUDON; LAUDON, 2014).

2.2 Arquitetura Orientada a Serviços e o Estilo RESTful

A arquitetura REST (Representational State Transfer) define um conjunto de restrições para sistemas distribuídos em hipermídia, com destaque para a ausência de estado (statelessness), segundo a qual cada requisição contém todos os elementos necessários ao seu processamento sem dependência de sessões residuais no servidor. (FIELDING, 2000).

Sob a perspectiva da arquitetura orientada a serviços, o desacoplamento entre provedores e consumidores reduz dependências rígidas e favorece a reutilização de capacidades de negócio por meio de contratos explícitos e bem definidos. (ERL, 2008). Essa segmentação de serviços distribuídos promove a evolução independente dos módulos e impede que falhas localizadas na camada de interface comprometam a estabilidade do núcleo transacional da aplicação. (NEWMAN, 2021). Ao contrastar arquiteturas monolíticas e distribuídas, destaca-se que a decomposição modular eleva a manutenibilidade e a capacidade de escala de sistemas sujeitos a constantes evoluções de requisitos. (RICHARDS; FORD, 2020). Complementarmente, a padronização de serviços web RESTful viabiliza a interoperabilidade entre plataformas heterogêneas e simplifica a verificação automatizada de contratos de comunicação em ambientes distribuídos. (EHSAN et al., 2022).

2.3 Semântica do Protocolo HTTP e o Modelo de Maturidade de Richardson

A construção de serviços orientados a recursos pressupõe o endereçamento inequívoco das entidades de negócio por meio de identificadores uniformes (URIs) operados sobre uma interface padronizada e previsível. (RICHARDSON; RUBY, 2007).

A aderência prática a esses princípios é sistematizada no Modelo de Maturidade de Richardson, cujo Nível 2 caracteriza-se pela combinação de múltiplos recursos endereçáveis com a utilização semântica dos verbos HTTP e dos códigos de resposta do protocolo. (WEBBER; PARASTATIDIS; ROBINSON, 2010). Na especificação do protocolo HTTP, métodos como GET, POST, PUT e DELETE expressam intenções distintas de consulta, criação, atualização e remoção, enquanto códigos padronizados como 200, 201, 400 e 404 comunicam com precisão o desfecho de cada transação entre cliente e servidor. (GOURLEY; TOTTY, 2002). Adicionalmente, boas práticas de design de APIs recomendam o uso de substantivos no plural para representar coleções de recursos e respostas estruturadas de erro, eliminando ambiguidades de integração para os clientes consumidores. (MASSÉ, 2011).

2.4 Frameworks Corporativos e Camada de Domínio em Java

No ecossistema corporativo Java, o framework Spring Boot acelera a entrega de serviços web ao adotar convenção sobre configuração, autoconfiguração de componentes e injeção de dependências, dispensando extensas declarações manuais em XML. (WALLS, 2022).

A modelagem orientada ao domínio recomenda concentrar as entidades, regras de negócio e invariantes operacionais em fronteiras bem delimitadas (bounded contexts), assegurando que o código reflita com fidelidade os conceitos do processo gerenciado. (EVANS, 2003). Para sustentar a persistência dessas entidades em bancos relacionais, o mapeamento objeto-relacional mediado por JPA e Hibernate abstrai consultas SQL repetitivas, gerencia o ciclo de vida dos objetos e preserva a integridade referencial das associações. (BAUER; KING; GREGORY, 2015). No plano de implementação em Java, o emprego rigoroso de encapsulamento, tipagem forte e enumerações seguras reduz erros em tempo de execução e fortalece a confiabilidade das transições de estado do domínio. (BLOCH, 2018). Por fim, a organização do backend em camadas distintas de controladores, serviços e repositórios isola as regras centrais de negócio de detalhes de transporte e persistência, facilitando a testabilidade e a manutenção evolutiva do software. (MARTIN, 2017).

2.5 Interoperabilidade Neutra de Dados com a Notação JSON

A notação JSON (JavaScript Object Notation) constitui o padrão normativo de intercâmbio textual agnóstico para comunicação em rede, formalizado pela especificação RFC 8259 da Internet Engineering Task Force. (BRAY, 2017).

Concebida como um subconjunto enxuto de estruturas de dados composto por objetos chave-valor e vetores ordenados, a sintaxe JSON dispensa marcações verbosas e facilita a leitura tanto por humanos quanto por interpretadores de múltiplas linguagens. (CROCKFORD, 2008). Estudos comparativos entre formatos de troca de dados demonstram que o JSON apresenta desempenho superior em velocidade de análise sintática e menor consumo de recursos computacionais e de largura de banda quando comparado ao XML. (NURSEITOV et al., 2009). Em sistemas distribuídos orientados a dados, a serialização textual padronizada simplifica a interoperabilidade entre serviços escritos em ecossistemas distintos e favorece a evolução compatível dos contratos de integração. (KLEPPMANN, 2017).

2.6 Camada de Apresentação Consumidora e Desacoplamento no Frontend

Na camada de apresentação web, a linguagem PHP viabiliza a renderização dinâmica de páginas no lado do servidor (Server-Side Rendering) com baixo custo operacional e ampla compatibilidade com servidores HTTP convencionais. (LERDORF; MACINTYRE; TATROE, 2020).

Quando empregado como cliente consumidor de serviços web, o PHP comunica-se com APIs externas por meio da biblioteca nativa cURL, realizando requisições HTTP padronizadas e decodificando cargas JSON sem estabelecer conexões diretas ao banco de dados. (MITCHELL, 2016). A adoção de práticas modernas de programação na linguagem, incluindo encapsulamento das rotinas de comunicação, validação rigorosa de entradas e tratamento defensivo de falhas de rede, eleva a segurança e a previsibilidade da interface web. (LOCKHART, 2015). Sob a ótica da Engenharia de Software, o isolamento entre a camada de apresentação e a lógica de negócio reduz o impacto de modificações visuais sobre o núcleo do sistema e favorece a manutenibilidade contínua. (SOMMERVILLE, 2019). Essa separação arquitetural também permite que diferentes interfaces clientes evoluam de maneira independente, assegurando maior clareza operacional, usabilidade e resiliência na interação com o usuário final. (PRESSMAN; MAXIM, 2016).

3. METODOLOGIA

O presente estudo classifica-se como pesquisa aplicada quanto à sua natureza, voltada à solução de demandas operacionais em empresas de manutenção mediante a concepção de um artefato de software. Quanto aos objetivos, enquadra-se como pesquisa descritiva e exploratória, baseada no levantamento da literatura sobre arquitetura RESTful e na caracterização detalhada dos requisitos, fluxos e modelos concebidos. Quanto à abordagem, adotou-se o método misto (quali-quantitativo), conjugando a análise qualitativa do desacoplamento de camadas à mensuração estatística dos tempos de resposta e taxas de assertividade dos testes.

Os procedimentos metodológicos foram executados de forma sequencial e iterativa, divididos em cinco etapas técnicas de desenvolvimento:

Na primeira etapa, realizou-se a modelagem conceitual e física dos dados em terceira forma normal no MySQL, definindo as tabelas de operadores, clientes e ordens de serviço sob o motor InnoDB com restrições de chave estrangeira ON DELETE RESTRICT e codificação UTF-8.

Na segunda etapa, implementou-se o núcleo da aplicação servidora em Java 17 com Spring Boot 3, configurando as camadas de entidades de domínio, repositórios com Spring Data JPA e o pool de conexões HikariCP conectado à base relacional.

Na terceira etapa, construíram-se os serviços de negócio e controladores RESTful aderentes ao Nível 2 de Richardson, codificando as regras da máquina de estados finitos das ordens, a validação de parâmetros com objetos de transferência de dados (DTOs), o tratamento centralizado de exceções com RestControllerAdvice e o cabeçalho de CORS.

Na quarta etapa, desenvolveu-se a interface web em PHP 8.2 estilizada com Vanilla CSS puro, estruturando as funções de consumo de rotas via cURL no arquivo api_client.php, o formulário de abertura de chamados com o padrão PRG (Post-Redirect-Get) e os módulos de tratamento de indisponibilidade da API.

Na quinta etapa, submeteu-se o ecossistema a uma matriz de 16 testes de integração executados com o software Postman, inspeção de logs e consultas no banco de dados, registrando as respostas HTTP, tempos de resposta em milissegundos e a conformidade dos contratos de dados.

4. RESULTADOS E DISCUSSÃO

4.1 Modelagem Estrutural e Arquitetura de Dados

A fase de engenharia de dados priorizou a normalização e a garantia das propriedades ACID (Atomicidade, Consistência, Isolamento e Durabilidade). O domínio operacional foi sintetizado em três tabelas centrais no Sistema Gerenciador de Banco de Dados MySQL: usuarios, clientes e ordens_servico, cuja estrutura relacional completa e os respectivos relacionamentos de cardinalidade encontram-se detalhados no Anexo A.

A tabela usuarios armazena os operadores do sistema, segregados pelo campo perfil (GESTOR e TECNICO), exigindo autenticidade por meio de restrição de unicidade no endereço de e-mail. A tabela clientes registra os demandantes dos atendimentos, contendo atributos de identificação e localização física. No núcleo do esquema, a tabela ordens_servico centraliza os atendimentos técnicos, contendo a descrição da demanda, carimbo de abertura e o campo de estado status.

Na camada de dados, configurou-se o motor de armazenamento InnoDB com restrições de integridade referencial ON DELETE RESTRICT ON UPDATE CASCADE nas chaves estrangeiras cliente_id e tecnico_id. Essa regra foi validada no caso de teste CT-02: ao submeter comandos SQL que tentavam registrar ordens com chaves inexistentes ou remover clientes vinculados a chamados ativos, o banco de dados bloqueou a operação com o erro MySQL 1452. Essa proteção física no banco impede a ocorrência de dados órfãos e assegura a consistência das tabelas mesmo em situações de exclusão indevida. Além disso, a codificação foi padronizada em utf8mb4_unicode_ci, garantindo a integridade ortográfica dos textos técnicos.

4.2 Desenvolvimento da API RESTful (Backend)

O backend do SGOS foi concebido em Java 17 sobre o Spring Boot 3, estruturado sob o padrão arquitetural em camadas lógicas: Controladores, Serviços e Repositórios. Para mitigar o consumo excessivo de recursos e a latência de rede decorrentes da abertura repetida de conexões, a integração com o banco de dados foi intermediada pelo pool de alto desempenho HikariCP (SgosHikariPool), configurado com pré-alocação e timeout de 30 segundos, validado no teste CT-06.

Na camada de domínio mapeada pelo Spring Data JPA, as entidades Usuario, Cliente e OrdemServico encapsulam os atributos persistidos e os relacionamentos de associação muitos-para-um (@ManyToOne com carregamento preguiçoso LAZY), integradas às enumerações PerfilUsuario (GESTOR e TECNICO) e StatusOrdem (ABERTA, EM_ANDAMENTO, CONCLUIDA e CANCELADA) e aos métodos de regra de negócio responsáveis pela atualização e validação das transições de estado, conforme detalhado no diagrama de classes constante no Anexo B.

A exposição das rotas obedece rigorosamente ao Nível 2 de Richardson, mapeando os recursos por meio de substantivos no plural (/api/ordens, /api/clientes, /api/usuarios) e utilizando verbos HTTP semânticos. O padrão de implementação das rotas e a injeção dos serviços de domínio são sintetizados no Código 4.1.

Código 4.1 – Mapeamento de rotas e processamento de status na API Java
Linha | Mapeamento de rotas e processamento de status na API Java (Linguagem: Java)
1 | @RestController
2 | @RequestMapping("/api/ordens")
3 | @CrossOrigin(origins = "http://localhost:8000")
4 | public class OrdemServicoController {
5 |     private final OrdemServicoService service;
6 | 
7 |     @PostMapping
8 |     public ResponseEntity<OrdemServicoResponseDTO> criar(@RequestBody @Valid OrdemServicoRequestDTO dto) {
9 |         return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(dto));
10 |     }
11 | 
12 |     @PutMapping("/{id}/status")
13 |     public ResponseEntity<OrdemServicoResponseDTO> atualizarStatus(@PathVariable Integer id, @RequestBody StatusUpdateDTO dto) {
14 |         return ResponseEntity.ok(service.atualizarStatus(id, dto.getStatus()));
15 |     }
16 | }
Fonte: Elaborado pelo autor (2026).

A camada de negócios implementada em OrdemServicoService governa a máquina de estados do sistema: novas ordens são criadas compulsoriamente com o estado ABERTA; a transição para EM_ANDAMENTO valida a disponibilidade do técnico; e chamados finalizados sob os estados CONCLUIDA ou CANCELADA tornam-se imutáveis contra edições arbitrárias, prevenindo alterações indevidas pós-atendimento.

Para proteger o modelo de domínio e evitar vulnerabilidades como a atribuição em massa de parâmetros (mass assignment), implementaram-se objetos de transferência de dados (DTOs), como OrdemServicoRequestDTO e StatusUpdateDTO. Paralelamente, a classe GlobalExceptionHandler, anotada com RestControllerAdvice, centraliza o tratamento de exceções (incluindo ResourceNotFoundException e BusinessException), devolvendo mensagens estruturadas no padrão RFC 8259 por meio do ErrorResponseDTO, sem expor rastros internos de erro (stack traces) ao cliente consumidor. A comunicação entre origens distintas foi viabilizada pela configuração de CORS (Cross-Origin Resource Sharing) no WebMvcConfigurer.

4.3 Camada de Apresentação e Interoperabilidade (Frontend)

O painel de controle do usuário foi desenvolvido na linguagem PHP 8.2 atuando estritamente como consumidor HTTP desacoplado, sem possuir credenciais de acesso ao MySQL ou bibliotecas de consulta a banco. Todas as requisições de consulta, abertura e transição de estado são despachadas por meio da biblioteca nativa cURL no arquivo api_client.php.

A interface visual adota um Design System em Vanilla CSS puro fundamentado na hierarquia visual e na clareza operacional, utilizando tipografia corporativa Inter, componentes visuais com efeitos de transparência e cartões de métricas em tempo real. A tela principal do painel consolida a contagem de ordens abertas, em andamento e finalizadas no topo da aplicação, integrando uma listagem central estruturada com sinalização visual por cores para cada estado operacional e atalhos rápidos para que o técnico ou gestor promova a transição do chamado sem necessidade de recarregar páginas intermediárias.

O fluxo de interação web implementa o padrão arquitetural PRG (Post-Redirect-Get). Quando o operador submete a abertura de uma nova ordem de serviço pelo formulário, o PHP despacha uma requisição POST com JSON para a API Java, recebe a confirmação 201 Created e redireciona a página para a listagem principal injetando um alerta de sucesso na sessão. Essa abordagem elimina o problema recorrente em aplicações tradicionais no qual a atualização da página (F5) provoca o reenvio acidental de dados e a duplicação de ordens.

Além disso, a camada em PHP foi testada para resiliência a falhas de rede (caso de teste CT-16): caso o backend esteja temporariamente desligado, o cliente cURL captura o código de erro sem disparar exceções fatais (Fatal Error 500) no servidor web, apresentando ao usuário uma notificação amigável de conexão e alterando o indicador da API para o status indisponível.

4.4 Avaliação do Desempenho Arquitetural e Validação Empírica

A validação da interoperabilidade e da estabilidade da comunicação distribuiu-se em uma matriz de 16 Casos de Teste (CT-01 a CT-16) homologados ao longo dos quatro ciclos de desenvolvimento. Na simulação de requisições HTTP com o software Postman sobre o endpoint de listagem de ordens de serviço (GET /api/ordens), constatou-se a plena conformidade estrutural dos contratos JSON retornados, com código de status 200 OK e tempo médio de resposta de 24 milissegundos, conforme evidenciado no registro de execução constante no Anexo C.

Para consolidar as evidências qualitativas e comprovar que o ecossistema operou sem regressões, o Quadro 4.1 sintetiza a bateria formal de 16 testes de integração executada no artefato, agrupada de acordo com as quatro camadas fundamentais da arquitetura.

Quadro 4.1 – Síntese da bateria de testes de integração por camada arquitetural
Camada Alvo | Bateria | Escopo e Objetivos da Validação | Resultados Obtidos e Evidências | Situação
Camada Relacional (MySQL) | CT-01 a CT-04 (4 testes) | DDL de integridade referencial, foreign keys estritas, carga inicial (DML) e acentuação gráfica UTF-8 | Bloqueio de orfandade com erro 1452, persistência de registros e collation utf8mb4 íntegro | Aprovado
Infraestrutura Backend (Spring Boot) | CT-05 a CT-07 (3 testes) | Bootstrapping do framework, inicialização do pool HikariCP e mapeamento relacional JPA/Hibernate | Inicialização em 4.2 segundos na porta 8080, pool SgosHikariPool ativo e navegação de chaves sem falhas | Aprovado
Regras de Negócio e API REST (Java) | CT-08 a CT-12 (5 testes) | Contratos JSON (GET, POST e PUT), máquina de transição de estados da OS, tratamento global RFC 8259 e CORS | Respostas 200 e 201, transições estritas respeitadas, captura de dados inválidos em 400 Bad Request e CORS ativo | Aprovado
Apresentação Web e Resiliência (PHP) | CT-13 a CT-16 (4 testes) | Consumo de rotas via cURL, abertura de chamado PRG, atualização dinâmica de status e tolerância a falha de rede | Renderização dos KPIs, prevenção de duplicidade por F5, atualização de badges e tolerância a backend offline | Aprovado
Fonte: Elaborado pelo autor (2026).

A análise estatística dos testes registrou taxa de assertividade de 100% (16 casos homologados com sucesso entre os 16 planejados, sem ocorrência de falhas ou regressões). A distribuição dos testes cobriu as quatro camadas da arquitetura: camada de dados relacionais (4 testes, representando 25,0%), infraestrutura Spring Boot (3 testes, 18,75%), regras de negócio e API REST (5 testes, 31,25%) e interface consumidora PHP (4 testes, 25,0%). Em relação ao tempo de resposta, a latência média de 24 milissegundos nas requisições da API comprova a agilidade do pool de conexões HikariCP e a eficiência da notação JSON, atestando que o desacoplamento físico entre o frontend PHP e o backend Java opera com alto rendimento sem gerar gargalos perceptíveis.

Os resultados confirmam que a adoção de uma arquitetura distribuída elimina os riscos inerentes aos sistemas legados. A interface consumidora desconhece a estrutura interna do banco relacional, e a API provedora opera com independência total, validando que o desacoplamento tecnológico atendeu aos objetivos de Engenharia de Software propostos.

5. CONCLUSÃO

O desenvolvimento do Sistema de Gestão de Ordens de Serviço (SGOS) demonstrou que a substituição de controles manuais e planilhas desconectadas por uma aplicação web desacoplada proporciona organização, agilidade e rastreabilidade ao ciclo de vida das ordens de serviço. O projeto cumpriu o objetivo geral proposto ao harmonizar o rigor transacional do backend Java Spring Boot com a facilidade e rapidez de renderização da interface visual em PHP.

A concretização do sistema comprovou a viabilidade técnica e a robustez da solução desenvolvida. A modelagem relacional no MySQL garantiu a integridade dos dados por meio de chaves estrangeiras físicas sob o motor InnoDB, prevenindo inconsistências operacionais e o surgimento de registros órfãos. No núcleo da aplicação, o backend em Java Spring Boot centralizou as regras de negócio, governando a máquina de estados finitos das ordens de serviço e disponibilizando rotas RESTful aderentes ao Nível 2 de Richardson sob a gestão de conexões do pool HikariCP. Paralelamente, a interface gráfica em PHP operou estritamente como cliente consumidor desacoplado via cURL nativo, aplicando o padrão PRG para evitar duplicações acidentais em requisições web. Por fim, a validação empírica homologou a totalidade dos 16 casos de teste formulados com tempo médio de resposta de 24 milissegundos, atestando a agilidade e a segurança da comunicação mediada por JSON.

Com base nos resultados alcançados, comprova-se que a arquitetura cliente-servidor fundamentada em serviços RESTful e notação JSON constitui uma alternativa prática, eficiente e acessível para a digitalização de processos operacionais em empresas de serviços técnicos.

5.1 Trabalhos Futuros

Para a continuidade desta pesquisa e expansão da plataforma, recomendam-se três frentes complementares de desenvolvimento:
a) Aplicativo móvel para técnicos de campo: desenvolvimento de um aplicativo integrado à API RESTful existente, com suporte a cache local para permitir a execução e o apontamento de serviços em áreas sem cobertura de internet, realizando sincronização automática assim que o sinal for restabelecido;
b) Arquitetura Multi-Tenant com controle de acesso baseado em papéis (RBAC): reestruturação da base de dados e dos serviços para atender múltiplas empresas em uma mesma infraestrutura de forma logicamente isolada, associada a uma hierarquia rigorosa de perfis e permissões por usuário e filial;
c) Motor de campos personalizados: implementação de estrutura dinâmica de metadados em formato JSON, permitindo que gestores de diferentes ramos operacionais (como suporte de TI, refrigeração comercial ou manutenção predial) definam atributos específicos para suas ordens de serviço diretamente pelo painel administrativo, sem alteração no código-fonte.


REFERÊNCIAS

BAUER, C.; KING, G.; GREGORY, G. Java Persistence with Hibernate. 2. ed. Shelter Island: Manning Publications, 2015.

BLOCH, J. Effective Java. 3. ed. Boston: Addison-Wesley, 2018.

BRAY, T. (Ed.). The JavaScript Object Notation (JSON) Data Interchange Format. RFC 8259, Internet Engineering Task Force (IETF), dez. 2017. Disponível em: https://datatracker.ietf.org/doc/html/rfc8259. Acesso em: 08 out. 2026.

CROCKFORD, D. JavaScript: The Good Parts. Sebastopol: O'Reilly Media, 2008.

EHSAN, A.; ABUHALIQA, M. A. M. E.; CATAL, C.; MISHRA, D. RESTful API Testing Methodologies: Rationale, Challenges, and Solution Directions. Applied Sciences, v. 12, n. 9, p. 1-16, 2022. DOI: https://doi.org/10.3390/app12094369.

ERL, T. SOA: Principles of Service Design. Upper Saddle River: Prentice Hall, 2008.

EVANS, E. Domain-Driven Design: Tackling Complexity in the Heart of Software. Boston: Addison-Wesley, 2003.

FIELDING, R. T. Architectural Styles and the Design of Network-based Software Architectures. 2000. 162 f. Tese (Doutorado em Ciência da Computação) – University of California, Irvine, 2000. Disponível em: https://www.ics.uci.edu/~fielding/pubs/dissertation/top.htm. Acesso em: 08 out. 2026.

GOURLEY, D.; TOTTY, B. HTTP: The Definitive Guide. Sebastopol: O'Reilly Media, 2002.

KARDEC, A.; NASCIF, J. Manutenção: Função Estratégica. 4. ed. Rio de Janeiro: Qualitymark Editora, 2012.

KLEPPMANN, M. Designing Data-Intensive Applications: The Big Ideas Behind Reliable, Scalable, and Maintainable Systems. Sebastopol: O'Reilly Media, 2017.

LAUDON, K. C.; LAUDON, J. P. Sistemas de Informação Gerenciais. 11. ed. São Paulo: Pearson Education do Brasil, 2014.

LERDORF, R.; MACINTYRE, P.; TATROE, K. Programming PHP: Creating Dynamic Web Pages. 4. ed. Sebastopol: O'Reilly Media, 2020.

LOCKHART, J. Modern PHP: New Features and Good Practices. Sebastopol: O'Reilly Media, 2015.

MARTIN, R. C. Clean Architecture: A Craftsman's Guide to Software Structure and Design. Boston: Prentice Hall, 2017.

MASSÉ, M. REST API Design Rulebook: Designing Consistent RESTful Web Service Interfaces. Sebastopol: O'Reilly Media, 2011.

MITCHELL, L. J. PHP Web Services: APIs for the Modern Web. 2. ed. Sebastopol: O'Reilly Media, 2016.

NEWMAN, S. Building Microservices: Designing Fine-Grained Systems. 2. ed. Sebastopol: O'Reilly Media, 2021.

NURSEITOV, N.; PAULSON, M.; REYNOLDS, R.; IZURIETA, C. Comparison of JSON and XML Data Interchange Formats: A Case Study. In: INTERNATIONAL CONFERENCE ON COMPUTER APPLICATIONS IN INDUSTRY AND ENGINEERING (CAINE), 22., 2009, San Francisco. Proceedings [...]. Cary: ISCA, 2009. p. 157-162.

PRESSMAN, R. S.; MAXIM, B. R. Engenharia de Software: Uma Abordagem Profissional. 8. ed. Porto Alegre: AMGH, 2016.

RICHARDS, M.; FORD, N. Fundamentals of Software Architecture: An Engineering Approach. Sebastopol: O'Reilly Media, 2020.

RICHARDSON, L.; RUBY, S. RESTful Web Services. Sebastopol: O'Reilly Media, 2007.

SOMMERVILLE, I. Engenharia de Software. 10. ed. São Paulo: Pearson Universidades, 2019.

VIANA, H. R. G. PCM: Planejamento e Controle da Manutenção. Rio de Janeiro: Qualitymark Editora, 2002.

WALLS, C. Spring in Action. 6. ed. Shelter Island: Manning Publications, 2022.

WEBBER, J.; PARASTATIDIS, S.; ROBINSON, I. REST in Practice: Hypermedia and Systems Architecture. Sebastopol: O'Reilly Media, 2010.

XENOS, H. G. d'P. Gerenciando a Manutenção Produtiva. 2. ed. Nova Lima: Editora Falconi, 2014.


ANEXOS

ANEXO A – Diagrama estrutural de dados do sistema (DER)
[Inserir imagem: figura1_der.png]
Fonte: Elaborado pelo autor (2026).

ANEXO B – Diagrama de classes UML do modelo de domínio backend
[Inserir imagem: figura2_uml_classes.png]
Fonte: Elaborado pelo autor (2026).

ANEXO C – Teste de integração da API e medição de latência via Postman
[Inserir imagem: figura3_postman_crop.png]
Fonte: Elaborado pelo autor (2026).
