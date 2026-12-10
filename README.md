# Loja de Games

API REST da atividade de Java com Spring Boot, Spring Data JPA e MySQL. Cada jogo tem ID automático, título, gênero, plataforma, preço e quantidade em estoque.

## Executar

Use o Java 25. No MySQL, crie o banco:

```sql
CREATE DATABASE IF NOT EXISTS loja_jogos CHARACTER SET utf8mb4;
```

A conexão padrão usa `localhost:3306` e o usuário `root`. Se precisar usar outra senha, conta ou endereço, configure `SPRING_DATASOURCE_PASSWORD`, `SPRING_DATASOURCE_USERNAME` ou `SPRING_DATASOURCE_URL` no ambiente de execução. O Hibernate cria a tabela `jogos` na primeira execução.

```powershell
.\mvnw.cmd spring-boot:run
```

| Método | Rota | Resultado |
| --- | --- | --- |
| POST | `/jogos` | Cadastra um jogo com ID gerado pelo banco e retorna HTTP 200 |
| GET | `/jogos` | Lista os jogos cadastrados e retorna HTTP 200 |

## Testar no Postman

As requisições ficam na [coleção Loja de Games](<postman/collections/Loja de Games>). A variável `baseUrl` aponta para `http://localhost:8080`. Execute os cinco POSTs e depois o GET. Cada execução dos POSTs cadastra novos registros.

Confira os dados no MySQL Workbench:

```sql
SELECT id, titulo, genero, plataforma, preco, quantidade
FROM loja_jogos.jogos
ORDER BY id;
```

## Evidências da execução

Foram cadastrados cinco jogos com HTTP 200 e recuperados com HTTP 200. Os prints do Postman e as saídas do PowerShell e do MySQL estão na pasta [prints](prints/).

- [Cadastros](prints/post.png)
- [Listagem dos jogos](<prints/get (2).png>)
- [Consulta ao banco](prints/mysql.png)
