# Entrega final — Guia para novos usuários (PostgreSQL, Spring MVC e Thymeleaf)

Este guia permite avaliar o protótipo sem baixar a base real, criar contas externas ou configurar credenciais pessoais.

## 1. Requisitos

- Git, JDK 17 ou superior e Maven 3.9+
- Docker Desktop em execução (PostgreSQL e Testcontainers)
- Portas locais 8080 e 5433 disponíveis

## 2. Clonar e executar com Maven (recomendado para avaliação)

Na raiz do repositório, em PowerShell, Bash ou terminal equivalente:

~~~sh
git clone https://github.com/KuririmFestozo/opportunity-radar.git
cd opportunity-radar
docker compose up -d db
docker compose ps
mvn -f web-mvc/pom.xml clean verify
mvn -f web-mvc/pom.xml spring-boot:run
~~~

Aguarde o serviço db ficar healthy antes do Maven. O build compila o Java, executa testes de integração em PostgreSQL descartável e gera o JAR executável. O último comando inicia a aplicação localmente. Abra http://localhost:8080/opportunities.

O PostgreSQL 16 inicializa o esquema e seis vagas fictícias na primeira criação do volume radar_pgdata. Crie suas próprias contas pela tela de cadastro. Não há contas ou senhas pessoais semeadas. Por padrão, a aplicação usa o banco local na porta 5433.

Para executar o JAR produzido pelo Maven (em vez de spring-boot:run):

~~~sh
java -jar web-mvc/target/opportunity-radar-web-0.1.0.jar
~~~

Execute apenas uma das duas opções para não ocupar a porta 8080 duas vezes. O goal Maven deploy publica artefatos em repositórios Maven remotos; não é necessário para disponibilizar este protótipo localmente.

## 3. Alternativa: Docker Compose completo

~~~sh
docker compose up --build
~~~

O Dockerfile também utiliza Maven para gerar o JAR. Não execute esta opção simultaneamente com o servidor Maven local.

## 4. Guia de uso

| Página | Funcionalidade |
|---|---|
| /opportunities | Catálogo, busca, filtros, afinidade e ordenação |
| /register | Cadastro de conta (senha de 10 a 64 caracteres) |
| /login | Autenticação |
| /favorites | Lista pessoal de favoritos |
| /applications | Cadastro, consulta, edição e exclusão de candidaturas |
| /profile | Conta e logout |

- Selecione PT ou EN na navegação para alternar entre português e inglês. O idioma fica salvo em cookie; títulos, descrições e anotações vindos do banco mantêm o idioma original.
- Abra os detalhes de uma vaga para consultar fontes e afinidade, favoritar, acompanhar a candidatura ou denunciar indisponibilidade.
- Cada conta autenticada pode denunciar uma vaga uma única vez. Duas denúncias de contas distintas ocultam a vaga das buscas padrão; a opção “Mostrar todas” mantém acesso ao histórico. A denúncia não prova encerramento na fonte. Favoritos e candidaturas existentes permanecem, sem exclusão física.
- Para reproduzir a denúncia, use duas contas de teste e uma vaga fictícia; veja o [roteiro de testes](entrega2-roteiro-testes.md).

## 5. Persistência e diagnóstico

~~~sh
docker compose exec db psql -U radar -d opportunity_radar -c "SELECT COUNT(*) FROM opportunities;"
docker compose exec db psql -U radar -d opportunity_radar -c "SELECT COUNT(*) FROM web_opportunity_reports;"
~~~

O primeiro comando retorna 6 em uma instalação nova. Não execute docker compose down -v: ele apaga o volume com contas, favoritos, candidaturas e denúncias. Para parar a aplicação Maven, pressione Ctrl+C. Use docker compose down para parar os containers preservando os dados.

## 6. Testes e documentação

~~~sh
mvn -f web-mvc/pom.xml test
~~~

Docker Desktop deve estar em execução para os testes de integração com Testcontainers. O banco de teste é isolado do banco local.

- [Roteiro de testes](entrega2-roteiro-testes.md)
- [Modelagem e arquitetura](entrega2-modelagem.md)
- [Detalhes de PostgreSQL e importação opcional do catálogo real](execucao-postgresql.md)

## 7. Segurança e solução de problemas

Credenciais do Compose são exclusivamente de desenvolvimento local. A aplicação usa BCrypt, CSRF e sessões no servidor. Não publique a demonstração diretamente na internet com essas credenciais. Não há recuperação de senha por e-mail. Em caso de conflito de portas, pare o serviço antigo; em caso de falha de banco, confira docker compose ps e docker compose logs db. Não reinicialize volumes sem backup.
