# DESENVOLVIMENTO DE UM SISTEMA WEB PARA AUTOMAÇÃO E GERENCIAMENTO DE ORDENS DE SERVIÇO BASEADO EM ARQUITETURA RESTFUL

## 1. INTRODUÇÃO

No cenário corporativo contemporâneo, a gestão eficiente de manutenções e atendimentos técnicos consolida-se como um fator crítico para a sustentabilidade e competitividade operacional de empresas de prestação de serviços. A desorganização no controle das etapas de atendimento, frequentemente gerida por meio de registros manuais, ferramentas analógicas ou planilhas isoladas, acarreta a perda crônica de informações, eleva o tempo de resposta e compromete severamente a rastreabilidade das demandas. Este paradigma tradicional de controle fragmentado dificulta a aquisição de uma visão holística do fluxo de trabalho, impactando negativamente a tomada de decisão gerencial e a qualidade do serviço prestado ao cliente final. Diante desta problemática estrutural, emerge o questionamento central desta pesquisa: de que maneira o desenvolvimento de uma aplicação web baseada em arquitetura distribuída pode otimizar o controle, a automação e o gerenciamento do ciclo de vida das ordens de serviço?

O objeto de pesquisa deste trabalho delineia-se na concepção, modelagem e implementação de um Sistema de Gestão de Ordens de Serviço (SGOS). A ferramenta tem como foco a automação e a centralização do ciclo de vida das requisições de serviço, operando desde a abertura do chamado até a sua conclusão. Diferenciando-se das abordagens tradicionais e dos sistemas monolíticos, a solução proposta fundamenta-se em uma arquitetura de software estritamente desacoplada. O sistema opera através de uma API (*Application Programming Interface*) RESTful desenvolvida na linguagem Java, responsável exclusiva pelo processamento das regras de negócio e persistência de dados. Esta API é consumida por uma interface de usuário responsiva e dinâmica, programada em PHP, estabelecendo um ecossistema tecnológico interoperável.

A realização desta pesquisa justifica-se pela imperativa necessidade de proporcionar escalabilidade, interoperabilidade e confiabilidade no armazenamento de dados no cotidiano da gestão organizacional, especialmente no âmbito de micro e pequenas empresas. O desenvolvimento de uma solução tecnológica com arquitetura segregada permite demonstrar, na prática, a comunicação desacoplada entre linguagens heterogêneas através do protocolo HTTP e da notação de transporte JSON (*JavaScript Object Notation*). Esta abordagem mitiga o forte acoplamento arquitetural comumente encontrado em softwares legados, facilitando a manutenibilidade contínua do código e modernizando os fluxos de trabalho das equipes de suporte técnico.

Nesse contexto, o estudo tem como objetivo geral desenvolver e validar uma plataforma web, pautada em modelo cliente-servidor, para o controle integral de ordens de serviço, aplicando a linguagem Java para a orquestração da camada lógica (backend) e PHP para a camada de interação (frontend). Para alcançar esta finalidade, a pesquisa caracterizou-se metodologicamente como aplicada e descritiva, envolvendo o mapeamento rigoroso de requisitos sistêmicos, a elaboração de diagramas da Linguagem de Modelagem Unificada (UML), a modelagem relacional de banco de dados e a construção e teste do protótipo em ambiente de desenvolvimento.

Os impactos esperados com a implementação do artefato tecnológico concentram-se na redução do tempo de triagem de chamados, na mitigação de redundâncias e na padronização estrita dos processos operacionais. Consequentemente, projeta-se que a adoção do padrão arquitetural REST em aplicações de gerenciamento corporativo eleve a maturidade informacional das organizações, comprovando empiricamente que a separação de responsabilidades (backend e frontend) resulta em sistemas mais fluidos e responsivos para o acompanhamento estratégico da operação.

## 2. REFERENCIAL TEÓRICO

A Ordem de Serviço (OS) transcende o mero registro operacional de uma requisição técnica, atuando como o núcleo estratégico da gestão de manutenção corporativa. Segundo Kardec e Nascif (2012), a automação e o controle sistêmico desses fluxos permitem que as organizações convertam dados brutos das requisições em inteligência de negócio, minimizando o tempo ocioso e racionalizando a alocação de técnicos. A digitalização das rotinas substitui a dependência de métodos manuais analógicos, centralizando os fluxos de informação e facilitando a comunicação assíncrona entre departamentos. Essa centralização atua diretamente na redução de retrabalho e na mitigação de falhas de comunicação, elementos vitais para a escalabilidade do atendimento institucional.

Para suportar essa centralização estrutural em nível de *software*, a escolha da arquitetura do sistema é determinante. O modelo arquitetural REST (*Representational State Transfer*), formalizado por Fielding (2000), revolucionou a estruturação de aplicações baseadas em rede ao instituir o princípio da ausência de estado (*statelessness*). Essa restrição arquitetural exige que cada requisição contenha todo o contexto necessário para o seu processamento, eliminando a retenção de sessões no servidor e permitindo que o sistema escale horizontalmente de forma linear. Para garantir o dimensionamento metodológico da Interface de Programação de Aplicações (API), a adoção do Modelo de Maturidade de Richardson mostra-se imperativa. Richardson e Ruby (2007) definem que uma API verdadeiramente estruturada deve manipular os recursos sistêmicos estritamente através da semântica dos verbos do protocolo HTTP, utilizando requisições do tipo GET para leitura, POST para criação, PUT para atualização e DELETE para a exclusão de entidades transacionais.

A fim de materializar essa arquitetura de forma robusta no servidor, o *framework* Spring Boot consolidou-se como a espinha dorsal no desenvolvimento de aplicações corporativas modernas na linguagem Java. Conforme elucida Walls (2022), a plataforma otimiza a produtividade arquitetural ao abstrair configurações repetitivas de infraestrutura e empregar a Injeção de Dependências. Essas características viabilizam um isolamento seguro entre as regras de domínio das ordens de serviço e a camada de persistência de dados. Adicionalmente, a divisão estrutural da aplicação segue as prerrogativas de serviços desacoplados propostas na literatura especializada. Newman (2021) afirma que a segregação estrita de responsabilidades entre as interfaces consumidoras e a API provedora mitiga o acoplamento forte, assegurando que instabilidades ou picos de carga na camada de apresentação não afetem a integridade do processamento central.

Por fim, para que esse ecossistema opere de maneira coesa, a interoperabilidade entre a lógica de negócios e a camada de apresentação web é garantida pelo uso padronizado da notação JSON (*JavaScript Object Notation*). De acordo com a especificação normativa da *Internet Engineering Task Force* na RFC 8259 (BRAY, 2017), o JSON fornece uma notação estruturada estritamente textual e agnóstica à linguagem de programação, posicionando-se como o artefato ideal para o tráfego veloz e seguro de cargas úteis (*payloads*) em requisições de rede. Ao atuar como um cliente consumidor HTTP, a linguagem PHP assume a orquestração da camada de apresentação, delegando todo o processamento de regras ao *backend*. Lerdorf, MacIntyre e Tatroe (2020) destacam que o PHP contemporâneo possui recursos nativos otimizados para decodificar respostas JSON de servidores remotos com elevada fluidez, permitindo a construção de painéis dinâmicos e responsivos sem sobrecarregar o tráfego com arquivos de notação pesada.

## 3. METODOLOGIA

O presente estudo classifica-se, do ponto de vista de sua natureza, como uma pesquisa aplicada, uma vez que objetiva desenvolver um artefato tecnológico corporativo (o Sistema de Gestão de Ordens de Serviço) destinado à resolução de um problema prático na área de manutenção e suporte. Em relação aos objetivos traçados, a pesquisa assume caráter predominantemente exploratório e descritivo. É exploratória ao investigar as diretrizes arquiteturais do padrão REST na literatura acadêmica, e descritiva ao mapear minuciosamente os requisitos, o fluxo de comunicação desacoplada e as etapas de modelagem necessárias para a construção do ecossistema de software proposto.

Sob a ótica da abordagem do problema, adotou-se uma metodologia de natureza qualitativa. O escopo não reside na análise estatística quantitativa de uma base de usuários, mas sim na validação da viabilidade técnica, da coesão arquitetural e da eficiência estrutural da comunicação entre as camadas de processamento e apresentação. O viés qualitativo permitiu avaliar atributos fundamentais da Engenharia de Software aplicados ao artefato, como o grau de acoplamento do código, a escalabilidade e a integridade referencial das transações no banco de dados.

No que tange aos procedimentos técnicos, o desenvolvimento estruturou-se em duas frentes complementares: a pesquisa bibliográfica e a pesquisa tecnológica. A frente bibliográfica forneceu o alicerce teórico do trabalho por meio da revisão rigorosa de livros consagrados, teses e especificações normativas sobre sistemas distribuídos. Em ato contínuo, a vertente tecnológica foi conduzida sob um modelo iterativo e incremental, contemplando as fases de concepção estrutural através de diagramas da Linguagem de Modelagem Unificada (UML), modelagem relacional de dados (MySQL), codificação da API RESTful na linguagem Java e estruturação da interface consumidora em PHP. O ciclo foi encerrado com a execução de testes de integração utilizando ferramentas de simulação de clientes HTTP (como o software Postman), avaliando o desempenho e a conformidade do tráfego de cargas úteis em formato JSON entre os nós da aplicação.

## 4. RESULTADOS E DISCUSSÃO

### 4.1 Modelagem Estrutural e Arquitetura de Dados

A fase inicial de desenvolvimento do Sistema de Gestão de Ordens de Serviço (SGOS) concentrou-se no mapeamento de requisitos e na modelagem estrutural. Através da Linguagem de Modelagem Unificada (UML), os diagramas de Casos de Uso e de Classes foram arquitetados para refletir as regras de negócio de manutenções corporativas. O domínio do problema foi encapsulado em três entidades primárias: *Usuário* (Técnicos e Gestores), *Cliente* e *Ordem de Serviço*. A persistência de dados foi implementada sob um Sistema Gerenciador de Banco de Dados (SGBD) relacional MySQL. O Diagrama Entidade-Relacionamento (ER) foi normalizado para garantir a integridade referencial e transacional (ACID), permitindo que o estado de uma ordem de serviço transite de maneira consistente entre "Aberta", "Em Andamento", "Concluída" e "Cancelada", conforme ilustra a Figura 1.

[INSERIR IMAGEM AQUI: Print do Diagrama Entidade-Relacionamento (DER) do MySQL ou Diagrama de Classes UML]
**Figura 1** - Diagrama estrutural de dados do sistema
Fonte: Elaborado pelo autor (2026).

### 4.2 Desenvolvimento da API RESTful (Backend)

A camada lógica (provedora de dados) foi materializada em uma API RESTful utilizando nativamente a linguagem Java. A adoção desta tecnologia permitiu o isolamento rigoroso da regra de negócio por meio do padrão arquitetural de camadas (*Controllers*, *Services* e *Repositories*). Os *endpoints* foram expostos mapeando operações CRUD (*Create, Read, Update, Delete*) para os verbos HTTP correspondentes. Dessa forma, as requisições de clientes externos não acessam diretamente o banco de dados; elas são validadas pela camada de *Service*, que processa a transição de estado da ordem de serviço e devolve a resposta encapsulada em um *payload* JSON estruturado, como pode ser observado na Figura 2.

[INSERIR IMAGEM AQUI: Print de um trecho de código da API Java (ex: arquivo Controller) mostrando o mapeamento de um Endpoint GET ou POST]
**Figura 2** - Mapeamento de rotas e processamento na API Java
Fonte: Elaborado pelo autor (2026). 

### 4.3 Camada de Apresentação e Interoperabilidade (Frontend)

Com a arquitetura do *backend* consolidada, a camada de apresentação foi desenvolvida na linguagem PHP integrada a marcações HTML5 e folhas de estilo CSS. A principal premissa funcional deste artefato é atuar estritamente como um cliente consumidor HTTP. Utilizando recursos nativos de requisição, o painel em PHP envia solicitações diretas para os *endpoints* da API Java e aguarda o retorno transacional. O tráfego de dados demonstrou alta coesão e leveza, visto que a interoperabilidade entre as plataformas distintas ocorre exclusivamente por meio do intercâmbio de dados textuais. O servidor PHP executa a decodificação (*parsing*) dos *payloads* JSON e injeta os dados de forma dinâmica na interface do usuário (UI), provendo *dashboards* atualizados e formulários interativos sem a necessidade de processamento lógico pesado no lado do cliente. A Figura 3 apresenta a interface final renderizada para a interação do usuário.

[INSERIR IMAGEM AQUI: Print da tela principal do sistema (Dashboard ou Painel de Ordens de Serviço rodando no navegador via PHP)]
**Figura 3** - Interface gráfica consumidora (Frontend PHP)
Fonte: Elaborado pelo autor (2026).

### 4.4 Avaliação do Desempenho Arquitetural e Desacoplamento

A execução dos testes de integração em ambiente de desenvolvimento (utilizando simuladores como o Postman, conforme demonstrado na Figura 4) validou a premissa teórica da arquitetura orientada a serviços. Os resultados demonstraram a eliminação efetiva do forte acoplamento sistêmico típico de aplicações monolíticas. Caso haja a necessidade futura de substituir a interface web em PHP por um aplicativo móvel (Android/iOS), o *backend* em Java não sofrerá qualquer alteração estrutural, pois o contrato de comunicação via JSON permanece inalterado. Do ponto de vista da gestão, a implementação do SGOS sinaliza uma transição bem-sucedida de fluxos informacionais fragmentados para um modelo digitalizado e auditável, garantindo rastreabilidade integral sobre o tempo de resposta e a produtividade técnica da equipe operacional.

[INSERIR IMAGEM AQUI: Print do Postman mostrando uma requisição com Status 200 OK e o retorno de um JSON da sua API Java]
**Figura 4** - Teste de integração e resposta JSON via Postman
Fonte: Elaborado pelo autor (2026).

## 5. CONCLUSÃO

A presente pesquisa propôs-se a investigar e demonstrar, de maneira empírica, como a adoção de uma arquitetura distribuída (RESTful) otimiza o gerenciamento do ciclo de vida de ordens de serviço. A construção do artefato tecnológico (SGOS) comprovou que a desorganização informacional e a dependência de controles manuais, obstáculos comuns na gestão corporativa, podem ser superadas de forma definitiva por meio de uma plataforma centralizada e auditável.

A segregação estrita das camadas da aplicação demonstrou-se o fator crítico de sucesso do projeto. O isolamento das regras de domínio no *backend* processado em Java, aliado à delegação da interface de usuário para o *frontend* em PHP, validou a premissa teórica do baixo acoplamento. A adoção do formato JSON como contrato de intercâmbio de dados garantiu a interoperabilidade fluida entre as tecnologias heterogêneas, resultando em um sistema escalável, resiliente e de fácil manutenibilidade. Conclui-se que o rigor na aplicação das diretrizes de Engenharia de Software transcende a escrita de código, entregando um produto capaz de garantir integridade referencial e eficiência na rastreabilidade dos atendimentos institucionais.

Como perspectivas para trabalhos futuros e continuidade desta pesquisa, sugere-se a expansão do ecossistema do SGOS mediante duas vertentes principais: a primeira concentra-se no desenvolvimento de um aplicativo móvel (*mobile*) nativo voltado para o registro das manutenções por técnicos em trabalho de campo, o qual consumirá de forma transparente a API RESTful já estabilizada; a segunda propõe a integração de um módulo de painéis analíticos (*Business Intelligence*) para o mapeamento preditivo do tempo médio de resposta aos chamados, elevando a aplicação a um instrumento estratégico de apoio à tomada de decisão gerencial.

## REFERÊNCIAS

BRAY, T. (Ed.). **The JavaScript Object Notation (JSON) Data Interchange Format**. RFC 8259, Internet Engineering Task Force (IETF), dez. 2017. Disponível em: https://datatracker.ietf.org/doc/html/rfc8259. Acesso em: 08 out. 2026.

FIELDING, R. T. **Architectural Styles and the Design of Network-based Software Architectures**. 2000. 162 f. Tese (Doutorado em Ciência da Computação) – University of California, Irvine, 2000. Disponível em: https://www.ics.uci.edu/~fielding/pubs/dissertation/top.htm. Acesso em: 08 out. 2026.

KARDEC, A.; NASCIF, J. **Manutenção: Função Estratégica**. 4. ed. Rio de Janeiro: Qualitymark Editora, 2012.

LERDORF, R.; MACINTYRE, P.; TATROE, K. **Programming PHP: Creating Dynamic Web Pages**. 4. ed. Sebastopol: O'Reilly Media, 2020.

NEWMAN, S. **Building Microservices: Designing Fine-Grained Systems**. 2. ed. Sebastopol: O'Reilly Media, 2021.

RICHARDSON, L.; RUBY, S. **RESTful Web Services**. Sebastopol: O'Reilly Media, 2007.

WALLS, C. **Spring in Action**. 6. ed. Shelter Island: Manning Publications, 2022.
