UNIVERSIDADE ESTADUAL DO PIAUÍ
CENTRO DE TECNOLOGIA E URBANISMO
 
 
Aluno: Márcio Robert Sousa Fernandes
Orientador: Prof Sérgio Barros
 
   
 
DESENVOLVIMENTO DE UM SISTEMA WEB PARA AUTOMAÇÃO E GERENCIAMENTO DE ORDENS DE SERVIÇO BASEADO EM ARQUITETURA RESTFUL
 
 
  
 
 


Teresina/PI
2026
UNIVERSIDADE ESTADUAL DO PIAUÍ
CENTRO DE TECNOLOGIA E URBANISMO
 
 
 
 
 
 
 
 
 
DESENVOLVIMENTO DE UM SISTEMA WEB PARA AUTOMAÇÃO E GERENCIAMENTO DE ORDENS DE SERVIÇO BASEADO EM ARQUITETURA RESTFUL

 
 
Projeto de pesquisa submetido ao curso de Tecnólogo em Sistemas para a Internet, como requisito para aprovação na disciplina Trabalho de Conclusão de Curso I.
Aluno: Márcio Robert Sousa Fernandes
 
 
 
 
 
 
Teresina/PI
2026
SUMÁRIO

1 INTRODUÇÃO	3
1.1 FUNDAMENTAÇÃO E JUSTIFICATIVA	3
1.2 OBJETIVOS	4
1.2.1 Objetivo geral	4
1.2.2 Objetivos específicos	4
1.3 IMPACTOS ESPERADOS	4
2 FUNDAMENTAÇÃO TEÓRICA	5
2.1 GESTÃO OPERACIONAL DE SERVIÇOS	5
2.2 USO DE TECNOLOGIAS EM GESTÃO ORGANIZACIONAL	5
2.3 SOFTWARES DE GESTÃO E CONTROLE DE OS	6
2.4 TECNOLOGIAS DE DESENVOLVIMENTO WEB	7
3 MATERIAIS E MÉTODOS	9
3.1 DELINEAMENTO METODOLÓGICO	9
3.2 PROCEDIMENTOS DE PESQUISA E DESENVOLVIMENTO	9
4 RESULTADOS ESPERADOS	11
4.1 CRONOGRAMA DE EXECUÇÃO	11
REFERÊNCIAS	13
ANEXOS	14


 1 INTRODUÇÃO
No cenário corporativo contemporâneo, a gestão eficiente de manutenções e atendimentos técnicos é um fator crítico para a sustentabilidade operacional de empresas de serviços. A desorganização no controle das etapas de atendimento, frequentemente gerida por meio de registros manuais ou planilhas isoladas, acarreta a perda de informações, eleva o tempo de resposta e compromete a rastreabilidade das demandas. Este paradigma tradicional de controle dificulta a visão holística do fluxo de trabalho e atrasa a tomada de decisão.
Diante desta problemática, o objeto de estudo do presente projeto delineia-se na concepção, modelagem e implementação de um Sistema de Gestão de Ordens de Serviço (SGOS). Para superar as limitações de sistemas monolíticos tradicionais, a solução proposta fundamenta-se em uma arquitetura de software desacoplada, operando através de uma API (Application Programming Interface) RESTful desenvolvida em Java, responsável pelo processamento de regras de negócio e persistência de dados, consumida por uma interface de usuário responsiva desenvolvida em PHP.

1.1 FUNDAMENTAÇÃO E JUSTIFICATIVA
A adoção de uma arquitetura segregada entre backend (Java) e frontend (PHP) justifica-se pela necessidade de escalabilidade e manutenibilidade em sistemas de gestão. A centralização das regras de negócio em uma API RESTful garante que múltiplos clientes possam consumir os mesmos dados de forma padronizada e segura, sem a necessidade de reescrever a lógica interna.
O projeto tem como finalidade centralizar o ciclo de vida das ordens de serviço, desde a abertura da requisição até a sua conclusão. A justificativa técnica para a resolução do problema reside na demonstração prática da interoperabilidade entre linguagens heterogêneas através do protocolo HTTP e do formato JSON (JavaScript Object Notation). Esta abordagem mitiga o forte acoplamento arquitetural, facilitando futuras manutenções e otimizando o fluxo de trabalho das equipes de suporte tecnológico, refletindo práticas modernas exigidas na engenharia de software.
1.2 OBJETIVOS
1.2.1 Objetivo geral 
Desenvolver e validar uma plataforma web estruturada em microsserviços lógicos para o controle integral do ciclo de vida de ordens de serviço, aplicando a linguagem Java para a orquestração da camada de serviços (backend) e PHP para a interface de interação com o usuário (frontend).
1.2.2 Objetivos específicos
•	Projetar a arquitetura de dados e instanciar um banco de dados relacional para o armazenamento íntegro das entidades (clientes, técnicos e ordens de serviço).
•	Construir uma API RESTful em Java utilizando frameworks de mercado para o gerenciamento das operações CRUD (Create, Read, Update, Delete) e validação de transições de estado.
•	Desenvolver um painel de controle dinâmico em PHP que atue como cliente consumidor da API, provendo autenticação e painéis de indicadores gerenciais.
•	Homologar a solução por meio de testes de integração, validando o tráfego de dados estruturados e os tempos de resposta entre os diferentes nós da aplicação.

1.3 IMPACTOS ESPERADOS
No âmbito operacional, projeta-se que a implementação do sistema promova a redução tangível no tempo de triagem de chamados, a eliminação de redundâncias no registro de informações e a padronização das rotinas de manutenção. Do ponto de vista acadêmico e tecnológico, o impacto concentra-se na prova empírica de viabilidade da integração assíncrona entre plataformas distintas, validando como o modelo RESTful pode elevar a maturidade da infraestrutura de TI em operações de micro e pequenas empresas.

2 FUNDAMENTAÇÃO TEÓRICA
2.1 GESTÃO OPERACIONAL DE SERVIÇOS
A eficiência na administração de fluxos de trabalho e no controle de demandas técnicas é severamente comprometida pela persistência de rotinas desintegradas. Conforme apontam Souza, Wendler e Lopes (2025), a utilização de métodos manuais e sistemas informais mostra-se insuficiente para dar suporte ao alcance das metas organizacionais. Os referidos autores enfatizam que essas abordagens tradicionais de operação "dificultam o controle, comprometem a melhoria contínua e podem gerar informações pouco confiáveis" (SOUZA; WENDLER; LOPES, 2025, p. 16). Sob essa perspectiva, a dependência de registros analógicos ou planilhas isoladas atua como um entrave crônico ao desenvolvimento da firma, inviabilizando a fiscalização rigorosa das atividades e afetando a integridade das bases de dados gerenciais.
Em contrapartida, a transição para plataformas estruturadas de informação mitiga esses gargalos operacionais ao otimizar o ciclo de atendimento técnico. Bazzoti e Garcia (2018 apud SOUZA; WENDLER; LOPES, 2025) esclarecem que a informatização dos processos assegura vantagens substanciais para a dinâmica das organizações. Isso ocorre devido à capacidade tecnológica de "coletar grandes volumes de informações e transformá-las rapidamente em dados confiáveis, permitindo decisões mais eficazes, aumentando a produtividade e reduzindo prejuízos relacionados a custos" (BAZZOTI; GARCIA, 2018, p. 12 apud SOUZA; WENDLER; LOPES, 2025, p. 12). Desse modo, o processamento automatizado de fluxos informacionais converte requisições operacionais brutas em indicadores gerenciais seguros, impulsionando o rendimento das equipes de suporte e promovendo a contenção de perdas financeiras.

2.2 USO DE TECNOLOGIAS EM GESTÃO ORGANIZACIONAL
A inserção de recursos tecnológicos no ambiente corporativo viabiliza a transição de um modelo de gestão empírico para uma administração rigorosamente fundamentada em dados. Segundo Porfirio (2025), a adoção de sistemas de análise e processamento estruturado possibilita resoluções dinâmicas e o monitoramento contínuo do ecossistema de negócios. O autor destaca que, na área de tomada de decisão, essa infraestrutura "facilita decisões inteligentes e em tempo real, promovendo um ambiente de evidence-based decision-making e permitindo projeções mais precisas sobre condições futuras de negócio" (PORFIRIO, 2025, p. 20). Consequentemente, a centralização da informação atua como o alicerce para a rastreabilidade integral das rotinas, substituindo a intuição por métricas operacionais consolidadas que guiam o planejamento estratégico.
Contudo, a efetiva modernização dos processos de gestão esbarra, frequentemente, em obstáculos infraestruturais herdados de operações defasadas. Chowdhury, Budhwar e Wood (2024 apud HALLES; WITTMANN; BOTH, 2026) advertem que a transição digital enfrenta severos desafios de compatibilidade quando sobreposta a arquiteturas arcaicas (sistemas legados). A literatura aponta que a superação desse cenário exige uma reestruturação profunda, impondo "investimentos consideráveis na modernização da infraestrutura tecnológica e na garantia de que as diferentes plataformas e tecnologias possam operar em conjunto de forma harmoniosa" (CHOWDHURY; BUDHWAR; WOOD, 2024 apud HALLES; WITTMANN; BOTH, 2026). Por conseguinte, torna-se imperativa a adoção de ecossistemas modulares e interoperáveis, evitando o engessamento tecnológico e garantindo que novas aplicações se integrem fluidamente ao ambiente da organização.

2.3 SOFTWARES DE GESTÃO E CONTROLE DE OS
A adoção de sistemas padronizados para o gerenciamento corporativo apresenta expressivos índices de insatisfação, especialmente quando aplicados a nichos operacionais específicos. Um levantamento conduzido por Buzinaro (2023 apud SCHEFFER; TIBOLA, 2025) evidenciou essa lacuna de mercado, revelando que "62,5% dos entrevistados consideraram que os sistemas utilizados não atendem totalmente as suas necessidades, seja pela ausência total ou parcial de funcionalidades essenciais" (BUZINARO, 2023 apud SCHEFFER; TIBOLA, 2025, p. 5). No contexto das micro e pequenas empresas de tecnologia, essa defasagem é ainda mais latente. Scheffer e Tibola (2025) corroboram essa constatação ao afirmarem que os grandes softwares de mercado, "embora eficazes e com diversas funcionalidades, muitas vezes não solucionam as necessidades das assistências técnicas de pequeno e médio porte que frequentemente necessitam de soluções mais simples, com foco na praticidade, na documentação dos serviços e na comunicação clara com o cliente" (SCHEFFER; TIBOLA, 2025, p. 5). Observa-se, portanto, a urgência no desenvolvimento de aplicações sob medida, que dispensem o excesso de módulos genéricos (comuns em ERPs engessados) em favor de fluxos de trabalho objetivos.
Para suprir essa carência e estabelecer um controle efetivo, as plataformas de gerenciamento devem ser projetadas para operar como o núcleo estrutural da operação diária. Ilustrando a aplicação prática desse conceito, Farias, Oliveira e Megda (2025) descrevem a implementação de ferramentas tecnológicas no controle de manutenções, destacando que "[...] o sistema Fracttal foi utilizado como a plataforma central de gestão da manutenção, responsável por consolidar todas as ordens de serviço (O.S.). Por meio dele, foram registradas informações detalhadas sobre chamados, tarefas, recursos humanos e materiais utilizados, ativos envolvidos e datas relevantes" (FARIAS; OLIVEIRA; MEGDA, 2025, p. 3). Essa definição demarca os requisitos fundamentais para a modelagem de um software da categoria, evidenciando que a eficácia da ferramenta reside na sua capacidade de unificar os dados da requisição, os insumos físicos consumidos e o capital humano alocado em uma base centralizada e de alta disponibilidade.

2.4 TECNOLOGIAS DE DESENVOLVIMENTO WEB
A integração fluida entre sistemas heterogêneos exige a adoção de padrões arquiteturais que garantam uma comunicação eficiente e independente da plataforma de origem. Nesse cenário, o estilo arquitetural REST (Representational State Transfer) destaca-se como o modelo predominante para o desenvolvimento de aplicações distribuídas. Conforme explicam Ehsan et al. (2022), "o REST (transferência de estado representacional) é a arquitetura utilizada para projetar serviços consumidos em diferentes plataformas e ambientes para apoiar a interoperabilidade" (EHSAN et al., 2022, p. 1). Os autores detalham a mecânica desse modelo afirmando que "a ausência de estado e a prontidão para consumo entre plataformas são dois atributos principais desta arquitetura", cujas interfaces "são geralmente acessíveis via HTTP (protocolo de transferência de hipertexto) ao incluir verbos padrões definidos como GET, POST, PUT e DELETE". Além da padronização das requisições de rede, o intercâmbio de dados ocorre prioritariamente por meio de notações enxutas, em que "o formato [JSON] é texto puro e facilmente identificável e processável por máquinas em redes e plataformas" (EHSAN et al., 2022, p. 1).
Essa rigorosa separação de responsabilidades metodológicas confere às aplicações web um alto grau de robustez, essencial para o dimensionamento seguro da infraestrutura. Mabotha et al. (2025) corroboram a eficácia desse padrão ao evidenciarem que "as APIs RESTful têm sido amplamente adotadas devido à sua forma sem estado, o que simplifica a interação cliente-servidor e aumenta a escalabilidade da aplicação ao permitir que lidem com um grande número de consultas concorrentes". Adicionalmente, a otimização no tráfego de rede é impulsionada pela escolha do artefato de transporte de dados. A eficiência analítica e o baixo consumo de banda solidificaram a modernização das requisições web, justificando que, "como os objetos JSON são leves e simples de entender [...] o formato JSON é normalmente escolhido em detrimento do XML em requisições e respostas" (MABOTHA et al., 2025). A conjugação entre o protocolo de transporte assíncrono e a leveza estrutural do JSON compõe, assim, a base tecnológica essencial para assegurar o baixo acoplamento e o desempenho superior exigidos na arquitetura do sistema proposto.





3 MATERIAIS E MÉTODOS
3.1 DELINEAMENTO METODOLÓGICO
O delineamento metodológico do projeto caracteriza-se estritamente como uma pesquisa empírica, orientada à resolução de problemas práticos por meio do desenvolvimento tecnológico. Adota-se o modelo de ciclo de vida de software iterativo e incremental, permitindo a codificação contínua e a validação progressiva dos requisitos.

3.2 PROCEDIMENTOS DE PESQUISA E DESENVOLVIMENTO
O desenvolvimento deste projeto será conduzido de maneira iterativa e incremental, organizado em quatro etapas progressivas. A Tabela 2 sintetiza as fases operacionais da pesquisa aplicadas à arquitetura do Sistema de Gestão de Ordens de Serviço (SGOS).
Tabela 2 – Síntese das Etapas de Pesquisa e Desenvolvimento
Etapa	Título	Descrição
1	Modelagem e Persistência	Elaboração de diagramas UML e estruturação do banco relacional MySQL.
2	Desenvolvimento do Backend	Codificação da API RESTful em Java utilizando o framework Spring Boot.
3	Desenvolvimento do Frontend	Programação da interface em PHP e consumo de dados via requisições HTTP.
4	Homologação e Testes	Validação de integração, tráfego estruturado JSON e latência de rede.
Fonte: Elaborado pelo autor (2026).

A modelagem arquitetural e a persistência de dados consistirão na elaboração do projeto estrutural do sistema por meio de diagramas UML, contemplando Casos de Uso, Entidade-Relacionamento e Classes. Paralelamente, ocorrerá a instanciação da camada física de persistência em um Sistema Gerenciador de Banco de Dados (SGBD) relacional MySQL, utilizando ferramentas adequadas para a criação do esquema de tabelas e garantia da integridade referencial (ACID) das entidades de domínio relativas a clientes, técnicos e ordens de serviço.
O desenvolvimento da camada lógica materializará as regras de negócio por meio da codificação de uma API RESTful em linguagem Java, empregando a divisão arquitetural do framework Spring Boot. O foco prático desta fase abrangerá a exposição dos endpoints necessários para o processamento das operações de criação, leitura, atualização e exclusão, além das transições de estado das ordens de serviço. Será utilizado o software Postman para a submissão isolada de requisições HTTP, garantindo a validação estrita das cargas úteis (payloads) no formato JSON antes da integração web.
A construção da camada de apresentação focará na interface do usuário e na orquestração dos dados expostos pela API. O painel interativo será programado em PHP, integrado a marcações HTML5 e folhas de estilo CSS, atuando estritamente como cliente consumidor. O fluxo contemplará a execução de requisições HTTP por meio de bibliotecas nativas para consumir os dados do servidor Java, efetuando a decodificação (parsing) das respostas para a renderização visual de formulários, controle de chamados e do painel de indicadores gerenciais (Dashboard).
A homologação e os testes de integração representarão a orquestração final dos nós da aplicação. Serão executados ensaios técnicos na plataforma unificada, englobando testes de usabilidade na interface web e a inspeção rigorosa do tráfego ponta a ponta. O escopo final visa atestar a robustez do desacoplamento arquitetural, monitorando a integridade das transações via ferramentas de inspeção (DevTools) e mensurando o tempo de resposta (latency) da rede entre o ambiente de apresentação e o servidor de processamento.


4 RESULTADOS ESPERADOS
A implementação do Sistema de Gestão de Ordens de Serviço (SGOS) projeta a entrega de um protótipo funcional de alta disponibilidade, validando a arquitetura distribuída proposta em ambiente de desenvolvimento. A expectativa técnica central reside na demonstração da interoperabilidade entre a API RESTful em Java e a interface de consumo em PHP, conferindo um ambiente de processamento performático e com baixo acoplamento para o gerenciamento de chamados técnicos.
No espectro operacional, o sistema entregará a automação do ciclo de vida das ordens de serviço, estabelecendo um pipeline digital rastreável para a substituição de processos manuais. Os resultados esperados compreendem a redução mensurável no tempo de triagem de chamados, a eliminação de redundâncias no registro de informações e a disponibilização de indicadores de desempenho consolidados por meio do painel gerencial (Dashboard).

4.1 CRONOGRAMA DE EXECUÇÃO
O cronograma de desenvolvimento, que compreende a modelagem estrutural, a codificação das camadas lógica e de apresentação, e a homologação final do projeto, está detalhado na Tabela 1.

Tabela 1 - Cronograma de execução das etapas do projeto
Atividade	Mês 1	Mês 2	Mês 3	Mês 4	Mês 5	Mês 6
Levantamento bibliográfico e de requisitos	X					
Modelagem da arquitetura e Banco de Dados	X	X				
Desenvolvimento da API REST (Backend)		X	X			
Desenvolvimento do Painel Web (Frontend)			X	X		
Testes de integração, debug e homologação				X	X	
Revisão final e defesa da documentação					X	X
Fonte: Elaborado pelo autor (2026). 









REFERÊNCIAS 
EHSAN, A.; ABUHALIQA, M. A. M. E.; CATAL, C.; MISHRA, D. RESTful API Testing Methodologies: Rationale, Challenges, and Solution Directions. Applied Sciences, [S. l.], v. 12, n. 4369, p. 1-16, 2022. DOI: https://doi.org/10.3390/app12094369.
FARIAS, G. dos S.; OLIVEIRA, L. L. de; MEGDA, H. de S. Gestão de manutenção: da ordem de serviço à análise de indicadores. In: Anais do Congresso Brasileiro de Iniciação Científica, v. 2, n. 3. [S. l.]: Ciências Sociais, 2025.
HALLES, C. N.; WITTMANN, M. L.; BOTH, B. Inteligência Artificial (IA): Estratégias, perspectivas, desafios e caminhos para a gestão organizacional. Peer Review, [S. l.], 2026. DOI: 10.53660/PRW-2785-5057.
MABOTHA, E.; MABUNDA, N. E.; ALI, A.; KHAN, B. Exploring dynamic RESTful API implementation in IoT environments using Docker. Scientific Reports, [S. l.], v. 15, n. 34267, 2025. DOI: https://doi.org/10.1038/s41598-025-16460-0.
PORFIRIO, B. C. Big Data Analytics e apoio à decisão na gestão organizacional: uma revisão sistemática da literatura. 2025. Trabalho de Conclusão de Curso (Bacharelado em Sistemas de Informação) - Centro de Ensino Superior do Seridó, Universidade Federal do Rio Grande do Norte, Caicó, 2025.
SCHEFFER, J. G.; TIBOLA, L. R. GestaoOS: Sistema de Gerenciamento de Serviços de TI. Frederico Westphalen: Instituto Federal de Educação, Ciência e Tecnologia Farroupilha, 2025.
SOUZA, S. G. de; WENDLER, R. H.; LOPES, I. F. Sistemas de informação gerencial e sua importância para as decisões nas empresas. Revista Gestão e Saberes, [S. l.], v. 1, 2025.




ANEXOS 
Figura 1 - Diagrama de Casos de Uso do SGOS
Fonte: Elaborado pelo autor (2026).







Figura 2 - Diagrama de Entidade e Relacionamento (ER)
Fonte: Elaborado pelo autor (2026).








Figura 3 - Diagrama de Classes da Camada Backend Java
Fonte: Elaborado pelo autor (2026).








Figura 4 - Diagrama de Transição de Estados (Ciclo de Vida da OS)
Fonte: Elaborado pelo autor (2026).

