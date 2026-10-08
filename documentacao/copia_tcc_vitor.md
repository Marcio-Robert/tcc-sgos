Desenvolvimento de uma aplicação móvel para consulta de informações do 
Restaurante Universitário da UESPI 
Vitor Lucas Cunha Lopes 
lucasyj64@gmail.com 
1. Introdução 
Com a implementação do Restaurante Universitário (RU) na Universidade 
Estadual do Piauí (UESPI), se estabelece um serviço especializado para garantia da 
permanência do estudante e o fortalecimento das políticas de assistência estudantil. 
Contudo, a efetividade desse serviço depende da disponibilização clara e ágil de 
informações essenciais ao corpo acadêmico, como o cardápio semanal, horário de 
funcionamento e localização exata da unidade. A ausência de um canal oficial e 
centralizado de comunicação dificulta o planejamento diário dos discentes, 
provocando desinformação e potenciais atrasos no atendimento. Diante dessa 
problemática, surge a seguinte questão desta pesquisa: como um aplicativo móvel 
pode contribuir para facilitar o acesso dos estudantes a essas informações do 
Restaurante Universitário da UESPI? 
O objeto de pesquisa deste trabalho consiste no projeto, modelagem e 
desenvolvimento de uma aplicação móvel voltada para o ecossistema do RU da 
UESPI. A ferramenta tem como foco a disponibilização centralizada de informações 
do RU, permitindo aos estudantes consultar o cardápio semanal atualizado, verificar 
os horários de funcionamento e visualizar a localização do restaurante. 
Analisando o estado da arte no contexto local, foi constatado que a 
comunicação de serviços essenciais nas universidades da região ainda é altamente 
dependente de canais descentralizados como redes sociais, murais físicos ou páginas 
web de difícil navegação via dispositivos móveis. Com a tecnologia cada vez mais 
presente na rotina acadêmica, foi observado uma lacuna com a implementação de 
um restaurante universitário, a falta de uma ferramenta focada na experiência do 
usuário faz com que o discente dependa de repasse de informações, aumentando a 
incerteza dos horários e o prato dia. O cenário atual da UESPI apresenta uma 
oportunidade de desenvolver uma solução tecnológica de forma preventiva, para 
garantir o acesso às informações do RU com o início da sua implementação. 
A realização dessa pesquisa justifica-se pela importância de proporcionar 
comodidade e transparência e inclusão digital no cotidiano universitário. O 
desenvolvimento de uma solução tecnológica voltada para dispositivos móveis 
permite transformar dados dispersos em um fluxo de informações acessível e 
estruturado, otimizando o tempo do estudante e modernizado o processo de 
comunicação da instituição. 
Nesse contexto, o estudo tem como objetivo geral desenvolver um aplicativo 
móvel para disponibilizar, de forma organizada, acessível e intuitiva, as informações 
relacionadas ao Restaurante universitário da UESPI, com ênfase na consulta do 
cardápio, horários de funcionamento e localização do restaurante. Para alcançar essa 
finalidade, a metodologia envolveu o levantamento bibliográfico, o mapeamento de 
requisitos lógicos, modelagem de um diagrama de atores para representar o'que o 
usuário irá fazer na aplicação, a modelagem relacional do diagrama de entidade e 
relacionamento (DER) e a construção de um protótipo de interfaces de usuário 
(UI/UX). 
Para a implementação do artefato tecnológico, foi utilizado o framework Flutter 
com linguagem Dart, viabilizando o desenvolvimento multiplataforma e garantindo o 
alto desempenho das interfaces. O design de experiência de usuário (UX) e interfaces 
gráficas (UI) foram estruturados na ferramenta Figma, priorizando a usabilidade e o 
acesso intuitivo das funcionalidades, a documentação e modelagem do sistema se 
fundamentaram em diagramas da Linguagem de Modelagem Unificada (UML), 
garantido a consistência da regra de negócio e a organização dos dados 
apresentados. 
Os resultados e impactos alcançados demonstram que a centralização de 
informações em uma plataforma móvel reduz a incerteza dos estudantes quanto ao 
funcionamento do RU, além de simplificar a navegação e a tomada de decisões no 
ambiente acadêmico. Conclui-se que a disponibilização de uma aplicação móvel 
específica atua de forma preventiva e eficaz na acessibilidade de informações do 
Restaurante Universitário da UESPI, consolidando-se como uma ferramenta viável 
para o aprimoramento contínuo da assistência estudantil. 
2. Referencial Teórico 
2.1 Organização Sistêmica e Contexto dos Restaurantes Universitários 
Nascimento (2014) argumenta que a discussão acerca da democratização da 
educação superior e profissional no Brasil perpassa, obrigatoriamente, pelo embate 
entre as políticas de acesso e as condições efetivas de permanência dos estudantes 
nas instituições de ensino. No contexto da expansão da Rede Federal de Educação 
Profissional, Científica e Tecnológica, o autor ilustra essa realidade ao analisar o 
Instituto Federal de Sergipe (IFS), demonstrando que o aumento expressivo na oferta 
de vagas e a garantia da gratuidade, embora fundamentais, não se mostraram 
suficientes para consolidar a inclusão social. 
Cardoso et al. (2018) demonstram que o impacto das políticas de expansão 
sobre as estruturas das instituições de ensino gerou desafios complexos de gestão. 
Desde a implantação do REUNI, instituído pelo Governo Federal em 2007 por meio 
do Decreto nº 6.096, o número de alunos e servidores nas universidades federais 
aumentou gradualmente, sobrecarregando, consequentemente, a demanda dos 
restaurantes universitários. 
2.2 Softwares de Gestão em Restaurantes Universitários 
Furtado (2021) explica que, ao tratar da tomada de decisão de uma 
organização, vale ressaltar que elas apresentam diferentes condições, tais como 
certezas, incertezas e riscos. As decisões tomadas de forma programada apresentam 
risco inferior às decisões não programadas. Uma decisão de certeza ocorre quando 
o gestor conhece, em sua totalidade, as consequências das alternativas disponíveis. 
Essa é considerada a situação ideal, pois permite ao decisor realizar escolhas mais 
precisas. 
Fuga et al. (2018) destacam que a crescente utilização das tecnologias da 
informação tem promovido mudanças significativas na forma como organizações 
públicas e privadas realizam seus processos administrativos e operacionais. Nas 
instituições de ensino superior, esse cenário tem impulsionado a adoção de sistemas 
informatizados capazes de integrar informações, automatizar atividades e ampliar a 
eficiência dos serviços oferecidos à comunidade acadêmica. A necessidade de 
gerenciar grandes volumes de informações tem levado as instituições de ensino a 
investir cada vez mais em sistemas de informação que apoiem os processos 
administrativos e educacionais. 
Belisário et al. (2024) ressaltam que, com o aumento da demanda por serviços 
digitais e pela facilidade de acesso à informação, torna-se necessária a utilização de 
soluções tecnológicas que auxiliem na gestão dessas unidades e melhorem a 
experiência dos usuários. Sistemas e aplicativos voltados para Restaurantes 
Universitários podem oferecer funcionalidades como consulta de cardápios, compra 
online de refeições, acompanhamento do histórico de consumo e acesso a 
informações institucionais, contribuindo para a modernização dos serviços oferecidos. 
2.3 Visualização de Dados e Arquitetura da Informação em Menus Digitais 
Conforme Regly e Souza (2022), o fluxo e o processamento da informação 
desempenham um papel essencial no acesso a serviços de caráter público e 
institucional. Nesse sentido, ao desenvolver plataformas de consulta digitais, torna-se 
indispensável integrar princípios de Arquitetura da Informação, Usabilidade e 
Visualização de Dados para garantir que os usuários compreendam e consumam as 
informações disponibilizadas com facilidade. 
Veloso e Silva (2024) afirmam que "o desenvolvimento de artefatos digitais 
voltados para a melhoria de serviços públicos universitários demanda a compreensão 
contínua das necessidades dos usuários no cotidiano acadêmico". 
2.4 Arquitetura e Engenharia de Software Mobile 
Conforme apontado por Fontes et al. (2016), a aplicação consciente de 
conceitos de projeto de software no desenvolvimento mobile — tais como refatoração, 
encapsulamento e modularidade — proporciona a construção de aplicações mais 
concisas, facilita a manutenção contínua e garante um padrão superior de qualidade 
ao produto final. 
No contexto da estruturação do código mobile, Silva e Santos (2024) explicam 
que o padrão de projeto Model-View-ViewModel (MVVM) promove o desacoplamento 
das camadas da aplicação, no qual a View possui acesso à ViewModel, mas o Model 
permanece isolado, favorecendo a manutenibilidade e o desempenho do sistema. 
2.5 Segurança e LGPD 
Segundo Amaral et al. (2024), A importância de estar atualizado sobre as 
tendências e as ameaças emergentes em segurança cibernética para dispositivos 
móveis, bem como a necessidade de uma abordagem proativa para mitigar riscos e 
proteger os dados sensíveis. 
De acordo com Chaves (2023), com base na análise do desenvolvimento e uso 
atual dos aplicativos móveis, bem como na compreensão dos padrões de Segurança 
da Informação e sua aplicação nas Políticas de Privacidade, ficou claro que há uma 
necessidade contínua de aprimorar essas políticas e sua eficácia. Isso foi 
especialmente evidenciado pelos estudos sobre a segurança e privacidade dos dados 
dos usuários em certos aplicativos. 
A segurança em dispositivos móveis é um tema de extrema relevância no 
contexto atual, considerando o crescente uso desses dispositivos para atividades 
pessoais e profissionais. Com o aumento das transações financeiras, comunicação e 
armazenamento de dados sensíveis via smartphones, a proteção contra ameaças 
cibernéticas torna-se uma prioridade. Este cenário ressalta a importância de estudar 
e desenvolver soluções que mitiguem os riscos associados a essas vulnerabilidades 
(OLIVEIRA, 2023).  
Em conformidade com os princípios da prevenção e da segurança da LGPD 
(Art. 6º, incisos VII e VIII), o desenvolvimento de aplicativos móveis deve priorizar a 
mitigação de riscos e o uso de soluções capazes de evitar incidentes de segurança 
antes que eles ocorram (BRASIL, 2018).  
Conforme estabelece o Artigo 48 da LGPD (BRASIL, 2018), o controlador 
deverá comunicar à autoridade nacional e ao titular a ocorrência de incidente de 
segurança que possa acarretar risco ou dano relevante aos titulares. 
O Artigo 47 da LGPD (BRASIL, 2018), os agentes de tratamento ou qualquer 
outra pessoa que intervenha em uma das fases do tratamento obriga-se a garantir a 
segurança da informação prevista nesta Lei em relação aos dados pessoais, mesmo 
após o seu término. 
2.6 Marketing Digital em Aplicações Móveis 
Conforme apontado por Ribeiro (2016), o aparecimento dos smartphones no 
mercado trouxe consigo a oportunidade dos profissionais de marketing 
desenvolverem e implementarem novas estratégias de marketing no mundo digital 
anteriormente impossíveis de realizar. Os smartphones permitem melhorar a 
experiência dos consumidores com determinadas marcas comerciais através de uma 
maior conveniência, flexibilidade, eficiência e personalização de serviços fornecidos. 
Permitem também, a essas mesmas marcas, aumentarem a sua notoriedade, criarem 
utilidade e envolverem os seus consumidores. 
Conforme aponta Oliveira (2023), é identificado que as mídias sociais têm um 
grande impacto na exposição do estabelecimento e têm papel fundamental na 
influência do consumidor, em diferentes etapas do consumo, mas é preciso ser 
trabalhado o alinhamento das lacunas de qualidade que ela atinge. 
2.7 Tecnologias Usadas 
Segundo Bassett (2019), O JSON é um formato para intercâmbio de dados 
com o qual muitos sistemas concordaram em usar na comunicação de dados. Você 
pode ter ouvido falar do JSON como um “formato para intercâmbio de dados” ou 
simplesmente como um “formato de dados”. 
Conforme apontado por Araújo (2021), a criação de interfaces no Flutter 
fundamenta-se na composição e estruturação de widgets, permitindo a construção de 
componentes visuais reutilizáveis e customizados. 
De acordo com Souza (2024), o foco na aplicação das melhores práticas em 
UX permitirá que o aplicativo seja desenvolvido com uma interface atraente, intuitiva 
e amigável, o que pode aumentar a satisfação do usuário. 
Segundo Gerade (2021), ainda que existam diversas organizações que criam 
e atualizam novas diretrizes e padrões para a criação de novas aplicações, como a 
W3C e WCAG, existe muito espaço para novas ideias e a criação de boas práticas 
para desenvolvedores. Essas organizações desempenham um papel fundamental ao 
estabelecerem a bases para a responsividade na web, fornecendo diretrizes e 
padrões reconhecidos internacionalmente. 
Devido à portabilidade dos dispositivos móveis e à sua evolução, bem como à 
proliferação de infra-estruturas de redes sem fios e à grande quantidade de 
informação disponível, existe hoje um aumento significativo na investigação e 
desenvolvimento de sistemas de visualização de informação geográfica para este tipo 
de dispositivos (Matos, 2008). 
3. Delineamento Metodológico 
O presente trabalho caracterizou-se como uma pesquisa aplicada, pois buscou 
propor uma solução tecnológica para otimizar o acesso às informações do 
Restaurante Universitário da Universidade Estadual do Piauí (UESPI). Os objetivos 
da pesquisa possuíram caráter exploratório e descritivo: foi exploratório ao levantar 
os fundamentos teóricos de arquitetura de software móvel e usabilidade, e descritiva 
ao mapear os requisitos do sistema e as necessidades de informação da comunidade 
acadêmica. 
Sob a perspectiva da abordagem do problema, adotou-se uma análise 
qualitativa voltada para a compreensão dos fluxos de informação e para a 
estruturação arquitetural da aplicação móvel utilizando o padrão MVVM (Model-View
ViewModel). 
Em relação aos procedimentos técnicos, o estudo dividiu-se em três etapas. 
Inicialmente, foi realizada uma pesquisa bibliográfica para obter o suporte teórico 
necessário em artigos, dissertações e publicações acadêmicas sobre engenharia de 
software e gestão de restaurantes universitários. Em seguida, estruturou-se como um 
estudo de caso delimitado ao contexto da UESPI, o que permitiu analisar as possíveis 
demandas e dúvidas sobre as informações do futuro restaurante universitário. Por 
fim, foi feita uma pesquisa tecnológica, na qual foram aplicadas técnicas de 
modelagem de software, prototipação de interfaces e a implementação da aplicação 
seguindo os padrões da engenharia de software. 
4. Resultados e Discussões 
4.1 Apresentação do Artefato Desenvolvido 
Neste trabalho, foi desenvolvido o aplicativo móvel RU UESPI, projetado para 
centralizar e otimizar o acesso das informações institucionais do Restaurante 
Universitário pela comunidade acadêmica. A concepção do artefato busca responder 
diretamente aos desafios decorrentes da expansão universitária descrita por 
Nascimento (2014) e Cardoso et al. (2018), nos quais o crescimento expressivo do 
fluxo de discentes e servidores sobrecarrega a infraestrutura dos restaurantes 
universitários, tornando indispensável a adoção de canais de comunicação eficientes. 
Figura 1 - Tela de Carregamento, Fonte: Elaborado 
pelo Autor (2026). 
Figura 2 - Tela Principal, Fonte: Elaborado pelo Autor 
(2026). 
4.2 Gestão e Tomada de Decisão e Serviços Digitais  
O aplicativo disponibiliza funcionalidades de consulta ao cardápio diário e 
semanal, além de informações institucionais como horário de funcionamento, valores 
da refeição e localização geográfica por meio de mapa interativo. Ao centralizar dados 
essenciais em uma única interface móvel, a solução converge com os achados de 
Fuga et al. (2018) e Belisário et al. (2024), que destacam a relevância da tecnologia 
da informação no apoio dos processos operacionais e na modernização da 
experiência do usuário em instituições de ensino superior. 
A disponibilização antecipada e precisa dos cardápios reduz a incerteza dos 
discentes e favorece a previsibilidade no fluxo de acesso ao restaurante. Sob a 
perspectiva teórica de Furtado (2021), a substituição do fluxo de desinformação por 
dados estruturados transforma escolhas não programadas do público em decisões 
rotineiras e previsíveis mitigando riscos operacionais e filas em horários de pico. 
4.3 Arquitetura da Informação, Usabilidade e Interfaces 
A interface da aplicação foi projetada para simplificar o fluxo de navegação 
garantindo que o usuário visualize o cardápio e informações operacionais em poucos 
toques. A disposição dos elementos visuais seguiu rigorosamente os princípios de 
arquitetura da informação e usabilidade destacados por Regly e Souza (2022). 
Alinhado com Veloso e Silva (2024), o mapeamento prévio das necessidades do 
cotidiano acadêmico guiou a hierarquia visual das telas reduzindo a carga cognitiva 
dos estudantes durante a consulta diária. 
A incorporação das diretrizes de UI/UX Design defendidas por Souza (2024) 
permitiu construir uma interface atraente, intuitiva e funcional. A conformidade com 
padrões de responsividade e boas práticas de desenvolvimento móvel ressaltadas 
por Gerade (2024) assegurou a correta adaptação dos componentes visuais a 
diferentes resoluções de tela e dispositivos Android e iOS. 
4.4 Segurança da Informação e Privacidade (LGPD) 
Considerando os cenários de vulnerabilidade cibernética em ambientes móveis 
discutidos por Amaral et al. (2024) e Oliveira (2023), o desenvolvimento da aplicação 
priorizou a mitigação de riscos por meio da arquitetura de dados. O aplicativo foi 
projetado sem a exigência de cadastro, login ou coleta de qualquer dado pessoal para 
consulta de informações do RU. 
Essa decisão alinha-se ao princípio da minimização de dados e ao conceito de 
privacidade desde a concepção (Privacy by Design), amparados pela Lei Geral de 
Proteção de Dados (Brasil, 2018). Ao abdicar da retenção de dados pessoais, a 
aplicação cumpre os princípios da prevenção e da segurança (Art.6°, incisos VII e VIII 
da LGPD), eliminando o risco de vazamentos de informações acessos indevidos 
(Chaves, 2023). 
Sob a visão arquitetural, a opção de armazenamento local de dados estáticos 
em formato JSON elimina a dependência de chamadas de APIs externas e 
requisições continuadas via rede. Essa abordagem reduz a superfície de ataque do 
sistema ao impedir a interceptação de dados por terceiros, cumprindo o preceito legal 
de garantia da segurança e integridade da informação em todas as fases do 
tratamento (Art.48 da LGPD; Brasil, 2018). 
4.5 Arquitetura do Sistema e Tecnologias 
A implementação técnica da aplicação utilizou o framework flutter para a 
construção de componentes visuais customizáveis e reutilizáveis (Widgets), 
fundamentando-se na abordagem de Araujo (2021) a estrutura e intercâmbio dos 
dados locais ocorreram via formato JSON, garantido uma representação leve e 
organizada e padronizada das informações seguindo Bassett (2019). 
Do ponto de vista estrutural, adotou-se o padrão de arquitetura Model-View
ViewModel (MVVM). Essa escolha promoveu o desacoplamento entre as regras de 
negócio e a camada visual (View), possibilitando a maior facilidade de manutenção, 
testabilidade e modularidade ao código-fonte, seguindo os conceitos teóricos de 
Fontes et al. (2016) e aos estudos comparativos de desempenho mobile por Correia 
(2025). 
Figura 3 - Representação da Arquitetura MVVM, Fonte: Elaborado pelo Autor (2026). 
Figura 4 - Estrutura do JSON, Fonte: Elaborado pelo Autor (2026). 
4.6 Engajamento e Comunicação com a Comunidade 
Por fim, o aplicativo conta com um módulo voltado à divulgação de 
comunicados institucionais e avisos de horários especiais. A consolidação da 
tecnologia móvel como canal direto de comunicação atua como vetor de aproximação 
entre a gestão do RU e o corpo discente. Esse resultado reforça as premissas de 
Ribeiro (2016) e Oliveira (2023) quanto ao impacto de soluções digitais na promoção 
da transparência, na utilidade percebida e no engajamento contínuo dos usuários no 
contexto de serviços. 
Com isso a facilidade de uso proporcionada pela navegação intuitiva e pelo 
acesso simplificado às informações sem a necessidade de cadastros complexos atua 
como elemento chave para uma alta taxa de adesão dos estudantes. A eliminação de 
barreiras de navegação e a rapidez no consumo dos dados diários do restaurante 
reduzem o atrito no uso da aplicação, tornando o aplicativo uma ferramenta 
indispensável no cotidiano acadêmico. Com essa perspectiva, a usabilidade aliada ao 
valor utilitário do serviço estimula a adoção espontânea e o engajamento recorrente 
do corpo discente, consolidando o aplicativo como o principal canal de comunicação 
do Restaurante Universitário. 
5. Conclusões  
O presente trabalho cumpriu o objetivo geral de projetar, modelar e 
desenvolver a aplicação móvel RU UESPI, oferecendo um canal oficial de 
informações, centralizado e intuitivo para a consulta de informações essenciais do 
Restaurante Universitário da Universidade Estadual do Piauí. A solução desenvolvida 
responde de forma preventiva e eficaz ao problema de comunicação identificado no 
ambiente acadêmico, otimizando o planejamento diário dos discentes e contribuindo 
para a consolidação das políticas de assistências e permanência estudantil. 
A partir da abordagem metodológica adotada o artefato tecnológico 
demonstrou a viabilidade de unir diversos conceitos de Engenharia de Software, 
UI/UX e programação móvel para resolver um problema real de um serviço público 
universitário. A utilização do padrão de arquitetura MVVM com a tecnologia Flutter 
permitiu a construção de um sistema modular, de fácil manutenção e alto 
desempenho de interface. Além disso, a escolha de dados locais com JSON e 
dispensa de cadastro garantem a segurança e alinhamento total com os princípios da 
Lei Geral de Proteção de Dados (LGPD) e com a abordagem de privacidade desde a 
concepção (Privacy by Design), garantindo a proteção e usabilidade do aplicativo. 
Os resultados alcançados com o trabalho evidenciam que a centralização do 
cardápio, horários, localização reduz a incertezas operacionais e transforma escolhas 
imprevisíveis em decisões rotineiras no cotidiano do discente. A facilidade de uso e 
acesso rápido às informações atuam diretamente como fatores impulsionadores do 
engajamento e da adesão espontânea dos estudantes, tornando o aplicativo um 
importante fator de transparência e aproximação entre o RU e a comunidade 
acadêmica. 
Como perspectivas para a continuidade e expansão do projeto, sugerem-se as 
seguintes implementações e evoluções tecnológicas: 
● Integração com APIs Backend: Transacionar a estrutura atual de dados 
locais estáticos para uma arquitetura com serviços web e banco de dados 
centralizado, viabilizando a gestão e atualização dos cardápios e comunicados 
em tempo real pela equipe administrativa do restaurante. 
● Avaliação da Qualidade do Serviço: Desenvolver um módulo interativo de 
feedback e avaliação das refeições, permitindo que os discentes opinem sobre 
o cardápio e auxiliem na melhoria contínua dos serviços prestados pelo RU. 
● Módulo de Pagamento via PIX: Incorporar um fluxo financeiro digital que 
viabilize a compra e o carregamento antecipado de fichas/créditos de refeição 
via PIX, reduzindo filas em guichês físicos e otimizando o tempo de 
atendimento. 
● Sistema de Autenticação e Perfil de Usuário: Implementar um módulo 
opcional de cadastro e login com controle de acesso, permitindo a 
personalização de preferências alimentares (como restrições ou dietas 
específicas) e o histórico individual de consumo. 
● Mapeamento e Inclusão de Novos Campi: Expandir a arquitetura da 
aplicação para suportar múltiplos restaurantes universitários da instituição, 
permitindo que estudantes de diferentes campus da UESPI consultem as 
informações de suas respectivas unidades em um único aplicativo. 
REFERÊNCIAS 
BELISÁRIO, Luiz Fernando Barboza; SILVA, Luan Carlos Santos. Desdobramento de 
requisitos do usuário para proposição de um sistema web mobile em um restaurante 
universitário. Concilium, [S. l.], v. 24, n. 4, p. 388–401, 2024. Disponível em: 
https://clium.org.uk/index.php/editions/article/view/2963. Acesso em: 14 set. 2026.  
FUGA, Marcos Alberto et al. Análise da utilização de sistemas de informação 
Enterprise Resource Planning (ERPs) em instituições de ensino. XVII Mostra de 
Iniciação Científica, Pós-Graduação, Pesquisa e Extensão-Programa de Pós
Graduação em Administração, Caxias do Sul–RS: UCS, 2017. Disponível em: 
https://www.researchgate.net/profile/Pelayo
Olea/publication/326613182_Analise_da_Utilizacao_de_Sistemas_de_Informacao_
Enterprise_Resource_Planning_ERPs_em_Instituicoes_de_Ensino/links/5bd309444
585150b2b87e280/Analise-da-Utilizacao-de-Sistemas-de-Informacao-Enterprise
Resource-Planning-ERPs-em-Instituicoes-de-Ensino.pdf. Acesso em: 14 set. 2026. 
FURTADO, Samille Moreira Gomes Nogueira. Análise dos possíveis efeitos da 
implantação de um sistema de informação gerencial para os restaurantes 
universitários da Universidade Federal do Piauí. 2021. Dissertação (Mestrado em 
Administração) – Universidade Federal do Piauí, Teresina, 2021. Disponível em: 
https://repositorio.ufpi.br/handle/123456789/3407. Acesso em: 14 set. 2026.  
CARDOSO, Carla Ionara Xavier da Silveira et al. Restaurante universitário da UFPE: 
uma abordagem sistêmica. Revista Gestão Universitária na América Latina - 
GUAL, Florianópolis, v. 11, n. 3, p. 211-234, 2018. DOI: https://doi.org/10.5007/1983
4535.2018v11n3p211. Acesso em: 14 set. 2026. 
NASCIMENTO, Ana Paula Leite. Uma análise das ações de assistência estudantil 
no contexto do Instituto Federal de Educação, Ciência e Tecnologia de Sergipe. 
2014. Dissertação (Mestrado em Serviço Social) – Universidade Federal de Sergipe, 
São Cristóvão, 2014. Disponível em: https://ri.ufs.br/handle/riufs/6189. Acesso em: 14 
set. 2026.  
REGLY, Tainá; SOUZA, Rosali Fernandez de. Aportes para análise de plataformas 
de dados abertos dotadas de recursos visuais: requisitos fundamentados nos 
campos da Visualização, Arquitetura da Informação e Usabilidade. Em Questão, 
Porto Alegre, v. 29, e-121110, p. 1-31, 2022. DOI: https://doi.org/10.19132/1808
5245.29.121110. Acesso em: 14 set. 2026  
FONTES, Jonas Henrique Muniz; JUNIOR, Gilberto Ferreira de Sousa; LUCAS, Luiz 
Claudio Dias; NOGUTI, Ricardo Akio; REIS, José Cláudio de Sousa. Conceitos de 
projeto no desenvolvimento mobile. Revista Eletrônica Três de Maio, v. 4, n. 7, p. 
166-176, 
2016. 
Disponível 
em: 
https://revistas.unifenas.br/index.php/RE3C/article/view/84. Acesso em: 14 set. 2026.  
CORREIA, Adson Bruno de Souza. Análise comparativa das arquiteturas de 
software MVC e MVVM no desenvolvimento mobile: desempenho de 
renderização de tela, consumo de CPU e memória Ram. 2025. 38 f. Trabalho de 
Conclusão de Curso (Bacharelado em Ciência da Computação) – Unidade 
Educacional Arapiraca, Universidade Federal de Alagoas, Arapiraca, 2025. 
Disponível em: https://ud10.arapiraca.ufal.br/repositorio/publicacoes/5957. Acesso 
em: 14 set. 2026.  
VELOSO, Luciane Sanches Dias; SILVA, Rebeka Meirellys da. Proposta de artefato 
digital para o Restaurante Universitário do Campus A.C. Simões da UFAL. 2024. 
182 f. Trabalho de Conclusão de Curso (Bacharelado em Design) – Universidade 
Federal 
de 
Alagoas, 
Maceió, 
2024. 
em: 
https://www.repositorio.ufal.br/handle/123456789/13574. Acesso em: 14 set. 2026.  
Disponível 
AMARAL, Iago; SILVA, Jeferson Alves; MOTA, Filipe Nogueira; SILVA, Cosmo 
Pereira da. Segurança cibernética para dispositivos móveis. Revista Multidisciplinar 
do 
Nordeste 
Mineiro, 
v. 
1, 
n. 
1, 
2024. 
Disponível 
em: 
https://remunom.ojsbr.com/multidisciplinar/pt_BR/article/view/1910. Acesso em: 27 
set. 2026.  
CHAVES, Francisco Lucas da Silva. Segurança de aplicativos mobile: segurança 
da informação e a privacidade em aplicativos mobile. 2023. Trabalho de Conclusão 
de Curso (Graduação em Análise e Desenvolvimento de Sistemas) – Instituto Federal 
de Educação, Ciência e Tecnologia da Paraíba, Monteiro, 2023. Disponível em: 
https://repositorio.ifpb.edu.br/handle/177683/4370. Acesso em: 27 set. 2026.  
OLIVEIRA, Francisco Gabriel. Ameaças à segurança em dispositivos móveis: 
análise de vulnerabilidades e estratégias de proteção de dados. 2023. Trabalho de 
Conclusão de Curso (Graduação em Análise e Desenvolvimento de Sistemas) – 
Instituto Federal de Educação, Ciência e Tecnologia da Paraíba, Monteiro, 2023. 
Disponível em: https://repositorio.ifpb.edu.br/handle/177683/4197. Acesso em: 27 set. 
2026.  
BRASIL. Lei nº 13.709, de 14 de agosto de 2018. Lei Geral de Proteção de Dados 
Pessoais (LGPD). Brasília, DF: Presidência da República, [2018]. Disponível em: 
https://www.planalto.gov.br/ccivil_03/_ato2015-2018/2018/lei/l13709.htm. 
Acesso 
em: 27 set. 2026.  
RIBEIRO, Diogo Miguel Botelho. A influência do marketing através de aplicações 
móveis na intenção de compra e na lealdade à marca. 2016. Dissertação 
(Mestrado em Gestão) – ISCTE - Instituto Universitário de Lisboa, Lisboa, 2016. 
Disponível em: https://comum.rcaap.pt/entities/publication/088e6534-55e2-47ea
a73a-0e3fdfc6e936. Acesso em: 27 set. 2026.  
OLIVEIRA, Marcos Paulo Borges de. Influência do Marketing digital na experiência 
do cliente no mercado de restaurante. 2023. Trabalho de Conclusão de Curso 
(Graduação em Administração de Empresas) – Centro de Ciências Sociais, 
Departamento de Administração, Pontifícia Universidade Católica do Rio de Janeiro, 
Rio 
de Janeiro, 2023. Disponível em: https://www.maxwell.vrac.puc
rio.br/65590/65590.PDF. Acesso em: 27 set. 2026.  
BASSETT, Lindsay. Introdução ao JSON: um guia para JSON que vai direto ao 
ponto. Tradução de Lúcia A. Kinoshita. São Paulo: Novatec Editora, 2019. ISBN 978
85-7522-745-9.  
ARAÚJO, Everton Coimbra de. Aprofundando em Flutter: Desenvolva aplicações 
Dart com Widgets. São Paulo: Casa do Código, 2021.  ISBN 978-85-5519-315-6. 
SOUZA, Renato Peres de. Boas práticas de UX e UI Design na adoção de Pets: 
um estudo de caso para reconstrução de interfaces em aplicativos mobile. 2024. 68 f. 
Monografia (Graduação em Bacharelado em Sistemas de Informação) – Instituto 
Federal do Espírito Santo, Campus Serra, Serra, 2024. Disponível em: 
https://repositorio.ifes.edu.br/items/b9ab8b93-62d5-47de-83b6-f3f90a3bbd89. 
Acesso em 27 set. 2026. 
GERADE, Nicholas. Responsividade em aplicações web e mobile, 2024. Trabalho 
de conclusão de curso (Curso Superior de Tecnologia em Análise e Desenvolvimento 
de Sistemas) – Faculdade de Tecnologia de São Paulo, São Paulo, 2024. Disponível 
em: https://ric.cps.sp.gov.br/handle/123456789/33455. Acesso em 29 set. 2026. 
MATOS, Paulo Miguel Ciríaco Pinheiro Pombinho de. Visualização de informação 
geo-referenciada em dispositivos móveis. 2008. Dissertação (Mestrado em 
Informática) – Departamento de Informática, Faculdade de Ciências, Universidade de 
Lisboa, 
Lisboa, 
2008. 
Disponível 
https://repositorio.ulisboa.pt/entities/publication/7fb943eb-2555-4cc5-91a4
81083e17927e. Acesso em 04 out. 2026. 
em: 