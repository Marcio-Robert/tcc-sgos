DESENVOLVIMENTO DE UM SISTEMA WEB PARA AUTOMAÇÃO E GERENCIAMENTO DE ORDENS DE SERVIÇO BASEADO EM ARQUITETURA RESTFUL

[Nome Completo do Autor]
[E-mail Institucional do Autor]
[Nome do Orientador ou Orientadora]
Universidade Estadual do Piauí – UESPI
Curso de Bacharelado em Ciência da Computação

RESUMO
Em empresas de prestação de serviços e manutenção técnica, a dependência de formulários em papel, anotações descentralizadas e planilhas isoladas acarreta a perda frequente de informações, morosidade no tempo de resposta e ausência de rastreabilidade das demandas operacionais. Diante deste cenário, este trabalho apresenta o projeto, a modelagem e o desenvolvimento do Sistema de Gestão de Ordens de Serviço (SGOS), uma aplicação web estruturada sobre o paradigma de arquitetura cliente-servidor desacoplada. O backend foi desenvolvido na linguagem Java com o framework Spring Boot, concentrando as regras de domínio, persistência relacional em banco de dados MySQL (InnoDB com suporte a transações ACID) e a exposição de uma API RESTful conforme o Nível 2 do Modelo de Maturidade de Richardson. A camada de apresentação foi construída em PHP contemporâneo integrado a folhas de estilo em Vanilla CSS puro sob o conceito de Glassmorphism, atuando estritamente como cliente consumidor HTTP via biblioteca cURL, sem qualquer conexão direta com o banco de dados. Para garantir a confiabilidade da solução, estabeleceu-se uma bateria sistemática de 16 casos de teste de integração cobrindo integridade referencial, pool de conexões HikariCP, máquina de estados das ordens, tratamento centralizado de exceções e tolerância a falhas na camada web, obtendo-se cem por cento de aprovação. Os resultados comprovam que a segregação de responsabilidades mediada pelo intercâmbio de dados em notação JSON proporciona estabilidade operacional, manutenibilidade facilitada e baixo acoplamento entre linguagens heterogêneas.

Palavras-chave: Ordens de Serviço. Arquitetura RESTful. Java Spring Boot. PHP. Interoperabilidade JSON.

ABSTRACT
In service and technical maintenance companies, reliance on paper forms, decentralized notes, and standalone spreadsheets often causes data loss, sluggish response times, and poor traceability of operational demands. In this context, this work presents the design, modeling, and development of the Work Order Management System (SGOS), a web application built upon a decoupled client-server architecture. The backend was developed in Java utilizing the Spring Boot framework, centralizing business rules, relational persistence in a MySQL database (InnoDB engine with full ACID transaction support), and the exposure of a RESTful API compliant with Level 2 of the Richardson Maturity Model. The presentation layer was implemented in modern PHP paired with pure Vanilla CSS following a modern Glassmorphism theme, acting strictly as an HTTP consumer client through the cURL library, without any direct database connection. To ensure system reliability, a systematic suite of 16 integration test cases was executed, validating referential integrity, the HikariCP connection pool, work order state machines, centralized exception handling, and network fault tolerance, achieving a one hundred percent pass rate. The results demonstrate that strict separation of concerns mediated by JSON data interchange provides operational stability, simplified maintainability, and loose coupling between heterogeneous programming languages.

Keywords: Work Orders. RESTful Architecture. Java Spring Boot. PHP. JSON Interoperability.

1. INTRODUÇÃO

Nas empresas prestadoras de serviços técnicos e manutenção corporativa, o controle ágil e organizado dos atendimentos é determinante para a produtividade da equipe e a satisfação do cliente final. Contudo, em muitas organizações de micro e pequeno porte, o fluxo de trabalho ainda é conduzido por métodos manuais, fichas físicas de papel ou planilhas eletrônicas desconectadas. Esse formato fragmentado de gestão gera retrabalho crônico, perda de dados sobre peças utilizadas, atrasos no cumprimento de prazos e dificuldade em identificar qual técnico executou determinado atendimento. A falta de uma base histórica confiável prejudica o planejamento gerencial e impede a consolidação de métricas operacionais indispensáveis à saúde financeira da empresa.

Diante dessa problemática, define-se a seguinte questão de pesquisa: de que maneira o desenvolvimento de uma aplicação web estruturada em arquitetura cliente-servidor desacoplada pode aperfeiçoar o controle, a automação e a rastreabilidade do ciclo de vida das ordens de serviço?

Para responder a esse questionamento, este trabalho tem como objeto o projeto, a modelagem e a construção do Sistema de Gestão de Ordens de Serviço (SGOS). A plataforma centraliza todo o fluxo de atendimento técnico, desde o registro da solicitação pelo cliente, passando pela atribuição ao técnico responsável e o acompanhamento das etapas de execução, até a sua conclusão ou eventual cancelamento. Ao contrário de sistemas monolíticos tradicionais, nos quais as regras de tela, negócios e acesso a dados se misturam em um único bloco de código, o SGOS foi concebido sob uma separação física e lógica rigorosa.

O backend opera como uma API (Application Programming Interface) RESTful desenvolvida em Java com o framework Spring Boot. Esta camada detém o monopólio das validações de negócio e da integridade dos dados, comunicando-se com o banco de dados relacional MySQL através de mapeamento objeto-relacional (JPA/Hibernate). Paralelamente, o frontend foi construído na linguagem PHP combinada com Vanilla CSS puro, funcionando exclusivamente como consumidor HTTP. Utilizando recursos nativos de requisição, o painel em PHP envia solicitações ao servidor Java e recebe respostas estruturadas em notação JSON (JavaScript Object Notation), renderizando dashboards e formulários dinâmicos sem executar nenhuma instrução SQL direta.

A justificativa para a realização deste estudo apoia-se na relevância de demonstrar soluções acessíveis, leves e escaláveis para a modernização operacional de empresas de serviços, sem a necessidade de investimentos vultosos em licenças de software proprietário ou infraestruturas complexas. O projeto comprova, na prática da Engenharia de Software, a viabilidade da comunicação desacoplada entre tecnologias heterogêneas, assegurando que futuras expansões — como o lançamento de um aplicativo móvel para técnicos de campo — ocorram sem que nenhuma linha de código da camada de negócios em Java precise ser reescrita.

Nesse sentido, o objetivo geral deste estudo é projetar, implementar e validar uma aplicação web distribuída para automação e gerenciamento de ordens de serviço, fundamentada em arquitetura cliente-servidor desacoplada com Java Spring Boot no backend e PHP no frontend. Para operacionalizar e delimitar esse propósito, estabeleceram-se quatro objetivos específicos:
a) Modelar a arquitetura relacional de dados em terceira forma normal no MySQL com motor InnoDB, estabelecendo restrições físicas de integridade referencial por chaves estrangeiras e suporte a transações ACID;
b) Desenvolver o núcleo do backend em Java Spring Boot estruturado em camadas de domínio, implementando máquina de estados finitos para as ordens de serviço, pool de conexões HikariCP e endpoints RESTful aderentes ao Nível 2 de Richardson;
c) Construir a camada de apresentação consumidora em PHP desacoplada de instruções SQL diretas, utilizando a biblioteca nativa cURL para despacho de dados em JSON e interface visual estilizada em Vanilla CSS com Design System moderno;
d) Avaliar experimentalmente a estabilidade, a segurança contra regressões e a interoperabilidade do ecossistema mediante a execução de uma bateria sistemática de 16 testes de integração cobrindo todas as camadas de software.

2. REFERENCIAL TEÓRICO

2.1 Gestão da Manutenção Corporativa e Fluxos de Ordens de Serviço

A gestão de manutenção transcendeu a antiga postura corretiva de apenas consertar equipamentos danificados, consolidando-se como uma atividade estratégica dentro das organizações. Conforme destacam Kardec e Nascif (2012), a eficiência operacional depende da capacidade de transformar os registros diários de manutenção em informações estruturadas de tomada de decisão, reduzindo o tempo ocioso das equipes e prolongando a vida útil dos ativos corporativos.

A Ordem de Serviço (OS) constitui o instrumento nuclear dessa engrenagem. Trata-se do documento formal que autoriza, direciona e documenta a execução de um trabalho técnico, registrando dados essenciais como cliente demandante, descrição detalhada da anomalia, técnico designado, materiais aplicados, horários de abertura e encerramento. Quando esse controle é realizado por vias analógicas ou planilhas sem validação de banco de dados, ocorrem distorções frequentes nos custos e extravio de registros históricos. A digitalização do ciclo de vida da OS, portanto, estabelece um fluxo contínuo de atendimento que confere transparência aos clientes e subsidia a apuração de índices de produtividade da equipe de campo.

2.2 Arquitetura Orientada a Serviços e o Estilo RESTful

A superação das limitações impostas pelos softwares monolíticos tradicionais — caracterizados pelo forte acoplamento entre interface, regras e tabelas — impulsionou a adoção de arquiteturas orientadas a serviços. Nesse paradigma, o estilo arquitetural REST (Representational State Transfer), formalizado por Fielding (2000), consolidou-se como o padrão dominante para a construção de sistemas distribuídos na web.

O alicerce do REST repousa sobre a restrição de ausência de estado (statelessness). Essa premissa determina que cada requisição enviada pelo cliente ao servidor deve conter em si mesma a totalidade das informações necessárias para o seu entendimento e processamento. O servidor não mantém variáveis de sessão atreladas ao cliente em memória entre requisições distintas. Essa característica assegura escalabilidade horizontal simplificada, pois qualquer nó da infraestrutura pode responder a uma solicitação sem depender de estados residuais armazenados previamente (FIELDING, 2000). Adicionalmente, o desacoplamento garante que falhas ocorridas na camada visual não comprometam a integridade dos dados no servidor de aplicação.

2.3 Semântica do Protocolo HTTP e o Modelo de Maturidade de Richardson

Para que uma API seja classificada como verdadeiramente alinhada aos preceitos REST, é indispensável a observância das boas práticas de engenharia de protocolos. Nesse contexto, Richardson e Ruby (2007) propuseram o Modelo de Maturidade de Richardson, dividindo a evolução das APIs web em quatro níveis progressivos (Níveis 0 a 3).

No Nível 0, o HTTP é utilizado apenas como túnel cego para chamadas de procedimentos remotos (RPC). No Nível 1, introduz-se o conceito de recursos individuais endereçáveis via identificadores universais (URIs), abandonando rotas genéricas. No Nível 2 — patamar adotado na arquitetura do SGOS —, a aplicação utiliza a semântica canônica dos métodos do protocolo HTTP: o método GET destina-se a consultas idempotentes e seguras de recursos; o método POST realiza a criação de novas entidades; o método PUT efetua atualizações completas de estado; e o método DELETE processa remoções. Complementarmente, a resposta do servidor transmite seu resultado por meio dos códigos de status formais do protocolo, tais como 200 (OK), 201 (Created), 400 (Bad Request) e 404 (Not Found), eliminando mensagens ambíguas de processamento (RICHARDSON; RUBY, 2007).

2.4 Frameworks Corporativos e Camada de Domínio em Java

Na materialização de serviços corporativos estáveis, a linguagem Java mantém ampla liderança na indústria de software devido à sua tipagem estática rigorosa e solidez de execução. Conforme analisa Walls (2022), o framework Spring Boot otimizou o desenvolvimento na plataforma Java ao introduzir o princípio da convenção sobre configuração (convention over configuration) e a injeção automática de dependências, dispensando arquivos extensos de configuração XML e permitindo que o desenvolvedor concentre seus esforços na lógica de domínio.

A organização interna do backend apoia-se na separação em camadas lógicas: a camada de Controladores (Controllers), responsável por mapear rotas e receber requisições externas; a camada de Serviços (Services), encarregada de executar as regras de negócio, consistências e transações; e a camada de Repositórios (Repositories), mediada pelo Spring Data JPA e Hibernate, que gerencia a persistência objeto-relacional no banco de dados. De acordo com Newman (2021), essa segregação estabelece fronteiras claras de domínio (bounded contexts), assegurando que o código permaneça modular, de fácil manutenção e pronto para ser testado de forma automatizada e isolada.

2.5 Interoperabilidade Neutra de Dados com a Notação JSON

A comunicação entre subsistemas desenvolvidos em linguagens heterogêneas requer um protocolo de transporte de dados agnóstico a plataformas. A especificação normativa da Internet Engineering Task Force na RFC 8259 (BRAY, 2017) consolidou o formato JSON (JavaScript Object Notation) como a notação de intercâmbio textual por excelência em ambientes de rede.

Ao contrário de formatos mais verbosos como o XML ou estruturas binárias proprietárias, o JSON opera exclusivamente com tipos primitivos universais (strings, números, booleanos, matrizes e dicionários chave-valor). Sua estrutura leve e de fácil leitura para humanos e computadores consome largura de banda reduzida e acelera o tempo de serialização e desserialização nas pontas da comunicação (BRAY, 2017). Dessa forma, servidores Java e clientes web operam em harmonia transacional mediante contratos de dados claros e imutáveis.

2.6 Camada de Apresentação Consumidora e Desacoplamento no Frontend

Com o backend operando como fornecedor de recursos, a camada de apresentação pode ser projetada com foco integral na usabilidade e na leveza de carregamento. O PHP contemporâneo, conforme documentam Lerdorf, MacIntyre e Tatroe (2020), possui funções de rede otimizadas e recursos nativos de decodificação JSON, destacando-se pela execução veloz na renderização de páginas do lado do servidor (Server-Side Rendering).

Ao utilizar a biblioteca nativa cURL para emitir chamadas HTTP contra a API remota, o servidor PHP assume o papel estrito de cliente consumidor. Essa estratégia assegura o isolamento de Newman (2021): o código visual não armazena senhas de banco de dados, não processa cálculos de transição de chamados e não mantém acoplamento físico com a base de dados. Caso o volume de usuários na interface aumente abruptamente, os recursos computacionais do banco permanecem protegidos atrás da barreira de validação da API.

3. METODOLOGIA

O presente estudo classifica-se, quanto à sua natureza, como uma pesquisa aplicada, voltada à solução de um problema concreto de gestão operacional enfrentado por empresas de suporte técnico por meio da criação de um produto tecnológico (o SGOS). Do ponto de vista dos objetivos, a pesquisa assume perfil descritivo e exploratório: exploratória ao analisar a fundamentação do padrão RESTful e da Engenharia de Software na literatura recente, e descritiva ao detalhar os requisitos sistêmicos, diagramas de projeto, regras de negócio e fluxos de dados concebidos para a solução.

Sob a perspectiva da abordagem do problema, adotou-se o método misto (quali-quantitativo). O viés qualitativo concentrou-se na avaliação da consistência arquitetural, na solidez do desacoplamento tecnológico e na integridade referencial das operações transacionais de negócio. Em contrapartida, o componente quantitativo fundamentou-se no tratamento estatístico dos resultados de validação, computando métricas de tempo de resposta da API (latência de tráfego HTTP em milissegundos) e taxas percentuais de assertividade obtidas na execução da matriz de testes de integração do sistema.

Quanto aos procedimentos técnicos, a execução dividiu-se em duas etapas integradas: a pesquisa bibliográfica e o desenvolvimento tecnológico orientado à metodologia ágil Scrum, em formato iterativo e incremental. O ciclo de vida do projeto foi organizado em quatro Sprints de desenvolvimento:
a) Sprint 1: Fundação de Dados e Modelagem Relacional (MySQL e integridade referencial);
b) Sprint 2: Backend Core (Estruturação Java 17, Spring Boot 3, mapeamento JPA e pool HikariCP);
c) Sprint 3: Lógica de Domínio e Endpoints RESTful (Services, máquina de estados, DTOs e CORS);
d) Sprint 4: Frontend Web Consumidor (PHP 8, cURL desacoplado, Vanilla CSS e validação ponta a ponta).

Ao término de cada ciclo, executou-se uma bateria formal de testes de integração, avaliando o comportamento da API e da interface por meio de simulação de requisições com o software Postman, inspeção de logs de banco de dados e navegadores web.

4. RESULTADOS E DISCUSSÃO

4.1 Modelagem Estrutural e Arquitetura de Dados

A fase de engenharia de dados priorizou a normalização e a garantia das propriedades ACID (Atomicidade, Consistência, Isolamento e Durabilidade). O domínio operacional foi sintetizado em três tabelas centrais no Sistema Gerenciador de Banco de Dados MySQL: usuarios, clientes e ordens_servico, conforme representado na Figura 4.1.

A tabela usuarios armazena os operadores do sistema, segregados pelo campo perfil (GESTOR e TECNICO), exigindo autenticidade por meio de restrição de unicidade no endereço de e-mail. A tabela clientes registra os demandantes dos atendimentos, contendo atributos de identificação e localização física. No núcleo do esquema, a tabela ordens_servico centraliza os atendimentos técnicos, contendo a descrição da demanda, carimbo de abertura e o campo de estado status.

Figura 4.1 – Diagrama estrutural de dados do sistema (DER)
[Inserir imagem: figura1_der.png]
Fonte: Elaborado pelo autor (2026).

Um dos aspectos centrais implementados na camada de dados foi o uso explícito do motor de armazenamento InnoDB com cláusulas de integridade referencial ON DELETE RESTRICT ON UPDATE CASCADE nas chaves estrangeiras cliente_id e tecnico_id. Essa restrição foi validada no caso de teste CT-02: ao submeter comandos SQL que tentavam registrar ordens com chaves inexistentes ou remover clientes com chamados ativos, o banco de dados rejeitou a transação imediatamente com o erro MySQL 1452. Essa proteção física no banco impede a ocorrência de dados órfãos, conferindo segurança que métodos manuais e planilhas não são capazes de assegurar. A codificação foi padronizada em utf8mb4_unicode_ci, garantindo a integridade ortográfica dos textos técnicos.

4.2 Desenvolvimento da API RESTful (Backend)

O backend do SGOS foi concebido em Java 17 sobre o Spring Boot 3, estruturado sob o padrão arquitetural em camadas lógicas: Controladores, Serviços e Repositórios. Para mitigar o consumo excessivo de recursos e a latência de rede decorrentes da abertura repetida de conexões, a integração com o banco de dados foi intermediada pelo pool de alto desempenho HikariCP (SgosHikariPool), configurado com pré-alocação e timeout de 30 segundos, validado no teste CT-06.

A exposição das rotas obedece rigorosamente ao Nível 2 de Richardson, mapeando os recursos por meio de substantivos no plural (/api/ordens, /api/clientes, /api/usuarios) e utilizando verbos HTTP semânticos, conforme demonstrado no trecho de código da Figura 4.2.

Figura 4.2 – Mapeamento de rotas e processamento na API Java
[Inserir imagem: figura2_controller.png]
Fonte: Elaborado pelo autor (2026).

A camada de negócios implementada em OrdemServicoService governa a máquina de estados do sistema: novas ordens são criadas compulsoriamente com o estado ABERTA; a transição para EM_ANDAMENTO valida a disponibilidade do técnico; e chamados finalizados sob os estados CONCLUIDA ou CANCELADA tornam-se imutáveis contra edições arbitrárias, prevenindo adulterações pós-atendimento.

Outro diferencial de engenharia reside no uso de DTOs (Data Transfer Objects), tais como OrdemServicoRequestDTO e StatusUpdateDTO, que isolam as entidades persistidas da rede e impedem ataques de atribuição indevida de parâmetros (mass assignment). Complementarmente, a classe GlobalExceptionHandler (anotada com RestControllerAdvice) intercepta exceções como ResourceNotFoundException (404) e BusinessException (400), devolvendo mensagens estruturadas no padrão RFC 8259 via ErrorResponseDTO, sem expor detalhes internos da arquitetura ao cliente consumidor. O suporte à interoperabilidade foi complementado com a liberação de CORS (Cross-Origin Resource Sharing) via WebMvcConfigurer.

4.3 Camada de Apresentação e Interoperabilidade (Frontend)

O painel de controle do usuário foi desenvolvido na linguagem PHP 8.2 atuando estritamente como consumidor HTTP desacoplado, sem possuir credenciais de acesso ao MySQL ou bibliotecas de consulta a banco. Todas as requisições de consulta, abertura e transição de estado são despachadas por meio da biblioteca nativa cURL no arquivo api_client.php.

A interface visual adota um Design System moderno em Vanilla CSS puro fundamentado nos preceitos de Glassmorphism e tema Dark Slate, utilizando transparências com filtro de desfoque (backdrop-filter: blur), tipografia corporativa Inter e cartões de indicadores em tempo real. A tela principal do sistema renderizada no navegador é apresentada na Figura 4.3.

Figura 4.3 – Interface gráfica consumidora (Dashboard Frontend PHP)
[Inserir imagem: figura3_dashboard.png]
Fonte: Elaborado pelo autor (2026).

O fluxo de interação web implementa o padrão arquitetural PRG (Post-Redirect-Get). Quando o operador submete a abertura de uma nova ordem de serviço pelo formulário, o PHP despacha uma requisição POST com JSON para a API Java, recebe a confirmação 201 Created e redireciona a página para a listagem principal injetando um alerta de sucesso na sessão. Essa abordagem elimina o problema recorrente em aplicações tradicionais no qual a atualização da página (F5) provoca o reenvio acidental de dados e a duplicação de ordens.

Além disso, a camada em PHP foi testada para resiliência a falhas de rede (caso de teste CT-16): caso o backend esteja temporariamente desligado, o cliente cURL captura o código de erro sem disparar exceções fatais (Fatal Error 500) no servidor web, apresentando ao usuário uma notificação amigável de conexão e alterando o indicador da API para o status indisponível.

4.4 Avaliação do Desempenho Arquitetural e Validação Empírica

A validação da interoperabilidade e da estabilidade da comunicação distribuiu-se em uma matriz de 16 Casos de Teste (CT-01 a CT-16) homologados ao longo dos quatro ciclos de desenvolvimento. Na simulação de clientes HTTP com o software Postman, constatou-se a conformidade dos contratos JSON e a prontidão das respostas, apresentando tempos médios de resposta de 24 milissegundos para requisições de listagem completa, com código de retorno 200 OK, conforme retrata a Figura 4.4.

Figura 4.4 – Teste de integração e resposta JSON via Postman
[Inserir imagem: figura4_postman.png]
Fonte: Elaborado pelo autor (2026).

Para consolidar as evidências qualitativas e comprovar que o ecossistema operou sem regressões, o Quadro 4.1 sintetiza a bateria formal de testes executada no artefato, demonstrando conformidade integral em todas as camadas tecnológicas.

Quadro 4.1 – Matriz consolidada de testes de integração do SGOS
Caso de Teste | Camada Alvo | Ação Realizada | Resultado Obtido | Situação
CT-01 | MySQL DDL | Verificação de chaves primárias e auto-incremento | Estrutura relacional criada com tipos e índices válidos | Aprovado
CT-02 | MySQL DDL | Inserção de ordem com cliente inexistente | Rejeição imediata pelo motor InnoDB com erro 1452 | Aprovado
CT-03 | MySQL DML | Carga inicial e contagem de registros | Persistência de 3 usuários, 3 clientes e 5 ordens em 4 estados | Aprovado
CT-04 | MySQL Collation | Consulta a textos com acentuação gráfica | Retorno sem caracteres corrompidos em utf8mb4 | Aprovado
CT-05 | Spring Boot | Bootstrapping do contexto da aplicação | Inicialização em 4.2 segundos na porta 8080 | Aprovado
CT-06 | HikariCP | Conexão automática com o banco via JDBC | Pool SgosHikariPool ativo e conectado sem falhas | Aprovado
CT-07 | JPA/Hibernate | Consultas derivadas e navegação de chaves | Leitura de ordens e resolução de relacionamentos com sucesso | Aprovado
CT-08 | Controller REST | Disparo de GET em /api/ordens | Resposta 200 OK com array JSON de objetos aninhados | Aprovado
CT-09 | Controller REST | Disparo de POST em /api/ordens com JSON | Resposta 201 Created com chave gerada e persistida | Aprovado
CT-10 | Service REST | Disparo de PUT para alteração de status | Resposta 200 OK com respeito à máquina de estados | Aprovado
CT-11 | ExceptionHandler | Envio de status inexistente ou ID inválido | Resposta 400 Bad Request com payload padronizado RFC 8259 | Aprovado
CT-12 | WebConfig | Requisição com cabeçalho de origem externa | Retorno de Access-Control-Allow-Origin ativo para CORS | Aprovado
CT-13 | PHP Dashboard | Acesso à rota web index.php | Renderização de KPIs e tabela com dados consumidos via cURL | Aprovado
CT-14 | PHP Formulário | Abertura de chamado pela interface gráfica | Despacho via cURL POST, criação da OS e atualização de tela | Aprovado
CT-15 | PHP Interface | Acionamento de botão de avanço de status | Despacho via cURL PUT e atualização dinâmica do badge na UI | Aprovado
CT-16 | PHP Resiliência | Acesso web com a API Java desligada | Captura elegante de erro sem quebra do script PHP | Aprovado
Fonte: Elaborado pelo autor (2026).

A análise estatística dos dados experimentais revelou uma taxa de assertividade de cem por cento (16 casos homologados com sucesso entre 16 planejados), com zero por cento de regressão técnica ou comportamentos anômalos. A distribuição amostral cobriu equilibradamente as quatro camadas de software: camada de dados relacionais com 4 testes (25,0%), infraestrutura e contexto Spring Boot com 3 testes (18,75%), serviços de regras de negócio e API REST com 5 testes (31,25%) e camada cliente visual PHP com 4 testes (25,0%). No tocante ao desempenho temporal, a latência média aferida de 24 milissegundos por requisição comprova a eficácia da pré-alocação do pool HikariCP e a leveza da notação JSON, validando empiricamente que a separação física entre o cliente PHP e o servidor Java não impõe sobrecarga computacional que inviabilize o uso em ambientes de produção.

Os resultados confirmam que a adoção da arquitetura distribuída elimina os riscos inerentes aos sistemas legados. A interface consumidora desconhece a estrutura interna do banco relacional, e a API provedora opera com independência total, validando que o desacoplamento poliglota proposto atingiu plenamente seus objetivos de Engenharia de Software.

5. CONCLUSÃO

A investigação desenvolvida comprovou que a substituição de instrumentos analógicos e planilhas desconectadas por uma aplicação web estruturada sobre arquitetura desacoplada soluciona integralmente os gargalos de perda de dados, morosidade e ausência de rastreabilidade na gestão de ordens de serviço. O Sistema de Gestão de Ordens de Serviço (SGOS) atendeu plenamente ao seu objetivo geral, materializando um produto tecnológico funcional, seguro e de alto desempenho que alia o rigor transacional do ecossistema corporativo Java à simplicidade e agilidade de renderização do PHP contemporâneo.

A consolidação do artefato representou o cumprimento pontual dos quatro objetivos específicos delineados nesta pesquisa:
a) A modelagem relacional normalizada com o motor InnoDB assegurou a eliminação física de registros órfãos por meio de restrições de chave estrangeira, blindando a integridade da base de dados corporativa;
b) O backend em Java Spring Boot centralizou com solidez a máquina de estados, o tratamento de exceções RFC 8259 e a governança de conexões via HikariCP, garantindo isolamento de regras e conformidade ao Nível 2 de Richardson;
c) A camada visual em PHP demonstrou a viabilidade de uma interface rica e reativa construída com Vanilla CSS e padrão PRG, atuando estritamente como consumidora cURL sem reter dependências com o banco de dados;
d) A validação empírica quantitativa homologou cem por cento dos 16 casos de teste em todas as camadas de software, registrando tempos médios de resposta de 24 milissegundos e atestando estabilidade arquitetural contínua.

Dessa forma, conclui-se que o desacoplamento poliglota mediado por contratos JSON bem definidos constitui um padrão arquitetural viável, acessível e sustentável para a modernização operacional de empresas de prestação de serviços.

5.1 Trabalhos Futuros

Para a continuidade desta linha de pesquisa e a evolução do SGOS visando à expansão comercial em larga escala, recomenda-se o desenvolvimento de três frentes tecnológicas prioritárias:
a) Aplicativo Móvel Nativo para Técnicos de Campo: Desenvolvimento de uma aplicação móvel multiplataforma integrada aos mesmos endpoints RESTful da API Java, equipada com capacidade de cache local para permitir a execução de ordens e apontamentos em áreas sem conectividade de rede, realizando sincronização automática assim que o sinal for restabelecido;
b) Arquitetura Multi-Tenant com Controle de Acesso Baseado em Papéis (RBAC): Adaptação da infraestrutura do banco de dados e dos serviços para comportar múltiplas empresas clientes compartilhando a mesma infraestrutura computacional de forma logicamente segregada, associada a uma hierarquia rigorosa de perfis e permissões de acesso por filial e departamento;
c) Motor Dinâmico de Campos Personalizados: Implementação de um módulo configurável de metadados em formato JSON, viabilizando que administradores de diversos segmentos operacionais (como suporte de informática, refrigeração comercial, manutenção mecânica ou predial) definam formulários e atributos customizados para suas ordens de serviço sem demandar nenhuma refatoração no código-fonte ou esquemas fixos do banco de dados.


REFERÊNCIAS

BRAY, T. (Ed.). The JavaScript Object Notation (JSON) Data Interchange Format. RFC 8259, Internet Engineering Task Force (IETF), dez. 2017. Disponível em: https://datatracker.ietf.org/doc/html/rfc8259. Acesso em: 08 out. 2026.

FIELDING, R. T. Architectural Styles and the Design of Network-based Software Architectures. 2000. 162 f. Tese (Doutorado em Ciência da Computação) – University of California, Irvine, 2000. Disponível em: https://www.ics.uci.edu/~fielding/pubs/dissertation/top.htm. Acesso em: 08 out. 2026.

KARDEC, A.; NASCIF, J. Manutenção: Função Estratégica. 4. ed. Rio de Janeiro: Qualitymark Editora, 2012.

LERDORF, R.; MACINTYRE, P.; TATROE, K. Programming PHP: Creating Dynamic Web Pages. 4. ed. Sebastopol: O'Reilly Media, 2020.

NEWMAN, S. Building Microservices: Designing Fine-Grained Systems. 2. ed. Sebastopol: O'Reilly Media, 2021.

RICHARDSON, L.; RUBY, S. RESTful Web Services. Sebastopol: O'Reilly Media, 2007.

WALLS, C. Spring in Action. 6. ed. Shelter Island: Manning Publications, 2022.
