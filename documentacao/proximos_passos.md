# Próximos Passos do TCC — SGOS

**Status atual:** 1ª etapa aprovada (Artigo científico revisado e validado em 23/11/2026).

---

## Roteiro das Próximas Etapas

1. **Banner para apresentação em evento**
   - Criação e diagramação do banner acadêmico baseado no artigo aprovado (`Artigo_tcc2_MarcioRobert_Atualizado`).
   - Síntese visual com introdução/problema, objetivos, metodologia, arquitetura desacoplada (DER/UML/API), resultados (Quadro 4.1 e latência de 24 ms) e conclusão.

2. **Melhoria da aplicação e auditoria de conformidade com o artigo**
   - Revisar `sgos-api`, `sgos-web` e `database/schema.sql` para garantir 100% de alinhamento com tudo o que foi descrito no artigo:
     - Restrições estritas de integridade referencial no MySQL (`InnoDB`, `ON DELETE RESTRICT ON UPDATE CASCADE`, `utf8mb4_unicode_ci`).
     - Endpoints RESTful (Nível 2 de Richardson), DTOs (`OrdemServicoRequestDTO`, `OrdemServicoResponseDTO`, `StatusUpdateDTO`, `ErrorResponseDTO`), máquina de estados finitos (`ABERTA`, `EM_ANDAMENTO`, `CONCLUIDA`, `CANCELADA`), `GlobalExceptionHandler` (RFC 8259), `HikariCP` (`SgosHikariPool`) e configuração de `CORS`.
     - Frontend em PHP (`api_client.php` via cURL sem acesso direto ao banco), padrão PRG (`Post-Redirect-Get`), interface Vanilla CSS e tratamento amigável de backend indisponível (CT-16).
   - Aplicar eventuais melhorias visuais/funcionais mantendo a aderência total à arquitetura documentada.

3. **Estudo e preparação para as apresentações**
   - Montagem do roteiro de fala para o evento e para a banca examinadora.
   - Revisão dos conceitos arquiteturais e teóricos (REST, Nível 2 de Richardson, ACID/InnoDB, Spring Boot/JPA/HikariCP, JSON RFC 8259, PHP/cURL/PRG).
   - Simulação de perguntas e respostas prováveis da banca.
