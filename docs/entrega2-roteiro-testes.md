# Entrega final — roteiro de testes do Opportunity Radar

Use o [guia para novos usuários](entrega2-execucao-local.md) para iniciar o PostgreSQL 16 com seis vagas fictícias, compilar e executar a aplicação com Maven. Use contas de teste e não apague volumes com dados reais.

## Testes manuais de aceitação

| ID | Procedimento | Resultado esperado |
|---|---|---|
| T01 | docker compose up -d db; mvn -f web-mvc/pom.xml clean verify; mvn -f web-mvc/pom.xml spring-boot:run | Site em localhost:8080, sem falha de esquema |
| T02 | Acessar /opportunities | Seis vagas em banco novo; título, empresa e paginação |
| T03 | Pesquisar um texto de uma vaga fictícia | Itens filtrados |
| T04 | Alterar curso, modalidade ou fonte | Filtro aplicado |
| T05 | Abrir detalhes de uma vaga | Descrição, origem, afinidade e link seguro |
| T06 | Acessar /favorites sem autenticação | Redirecionamento ao login |
| T07 | Cadastrar duas contas válidas (ex.: alice_demo e bob_demo) | Contas criadas |
| T08 | Repetir usuário ou senha inválida | Erro de validação, sem duplicação |
| T09 | Entrar com senha errada | Acesso negado |
| T10 | Entrar e adicionar/remover favorito | Lista pessoal atualizada |
| T11 | Salvar candidatura com status e nota | Registro em /applications |
| T12 | Editar status e nota | Alterações persistidas |
| T13 | Excluir candidatura | Registro pessoal removido; vaga preservada |
| T14 | Logout e acesso protegido | Autenticação novamente exigida |
| T15 | Reiniciar a aplicação preservando o volume PostgreSQL | Conta, favoritos e candidaturas preservados |
| T16 | Abrir o site em outra sessão e entrar com a mesma conta | Dados pessoais sincronizados |
| T17 | Entrar com outra conta | Dados pessoais isolados |
| T18 | Alternar EN e PT e navegar entre telas | Interface traduzida, idioma mantido entre páginas |
| T19 | Em detalhes, denunciar uma vaga com a primeira conta | Uma denúncia registrada; vaga permanece na busca padrão |
| T20 | Repetir denúncia pela mesma conta | Não duplica; botão indisponível após denúncia |
| T21 | Denunciar a mesma vaga pela segunda conta | Vaga some da busca padrão; dados pessoais e histórico preservados |
| T22 | Selecionar “Mostrar todas” no filtro de verificação | Vaga denunciada volta a ser acessível, com indicação comunitária |
| T23 | Tentar denunciar sem login/CSRF | Operação não autorizada |

**Observação:** as vagas de demonstração são fictícias. Seus links não devem ser usados para candidaturas reais. A denúncia comunitária não é confirmação de encerramento na fonte.

## Testes automatizados

~~~sh
mvn -f web-mvc/pom.xml test
~~~

A suíte Java usa Spring MVC, JPA, MockMvc e Testcontainers PostgreSQL, com banco descartável. Verifica autenticação/BCrypt, CSRF, filtros, favoritos e CRUD, isolamento entre contas, idioma e denúncias. A CI do GitHub executa a suíte Java e os testes do coletor Python separadamente.

~~~sh
python -m pip install -r requirements.txt
python -m pytest -q
python check_project.py
~~~

O pipeline Python continua independente, com persistência SQLite. Consulte os checks do commit entregue no GitHub Actions.

## Evidências para o vídeo

Mostrar execução Maven, catálogo e filtros, arquitetura MVC/JPA, cadastro/login, favoritos, CRUD de candidaturas, troca de idioma, denúncias com duas contas e persistência. Cada integrante explica sua contribuição real e a respectiva funcionalidade; a divisão do tempo de apresentação não precisa reproduzir a quantidade de commits.
