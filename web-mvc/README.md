# Opportunity Radar — Web MVC (PostgreSQL)

Java 17, Spring Boot 3.4.3, Spring MVC, Thymeleaf, Spring Security/BCrypt, Spring Data JPA/Hibernate e PostgreSQL 16. Interface PT/EN e denúncias comunitárias de indisponibilidade.

## Executar com Maven

Na raiz do projeto, com Docker Desktop ativo:

~~~sh
docker compose up -d db
mvn -f web-mvc/pom.xml clean verify
mvn -f web-mvc/pom.xml spring-boot:run
~~~

Abra http://localhost:8080/opportunities. A primeira inicialização popula seis vagas fictícias. O JAR gerado pelo Maven também pode ser executado com java -jar web-mvc/target/opportunity-radar-web-0.1.0.jar.

**Guia para novos usuários:** [Execução local da entrega final](../docs/entrega2-execucao-local.md).
**Testes:** [Roteiro de testes](../docs/entrega2-roteiro-testes.md).

Alternativa: docker compose up --build (não execute junto com o servidor Maven). Não apague o volume do banco. O SQLite permanece no coletor Python e nos snapshots, não na aplicação web.
