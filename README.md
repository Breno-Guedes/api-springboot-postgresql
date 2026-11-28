# API de Produtos

API REST desenvolvida com Java 21, Spring Boot, Spring Data JPA e PostgreSQL. O nicho escolhido para a prática é informática. Além de nome, preço e quantidade, cada produto possui marca e garantia em meses.

Alunos:
- Breno de Souza Guedes
- Marina Alves dos Santos
- Vinicius Vieira Romão

## Pré-requisitos

- JDK 21
- Maven (ou use o Maven Wrapper incluído)
- PostgreSQL em execução

## Configuração do PostgreSQL

Crie a base de dados no pgAdmin ou execute no Query Tool/psql:

```sql
CREATE DATABASE api_produtos;
```

A aplicação usa por padrão `jdbc:postgresql://localhost:5432/api_produtos`, utilizador `postgres` e senha `postgres`. Configure outros valores com `DB_URL`, `DB_USERNAME` e `DB_PASSWORD` no ambiente antes de iniciar. Por exemplo, no PowerShell:

```powershell
$env:DB_USERNAME = "postgres"
$env:DB_PASSWORD = "sua_senha"
```

O Hibernate cria/atualiza as tabelas com `spring.jpa.hibernate.ddl-auto=update`. O H2 foi removido. Os registos que existiam somente no H2 não são copiados automaticamente; cadastre os produtos novamente no PostgreSQL.

## Executar

```bash
./mvnw spring-boot:run
```

No Windows:

```powershell
\.\mvnw.cmd spring-boot:run
```

A API fica disponível em `http://localhost:8080`.

## Endpoints

| Método | Caminho | Resultado |
|---|---|---|
| `POST` | `/produtos` | Cria produto e retorna `201 Created` |
| `GET` | `/produtos` | Lista produtos |
| `GET` | `/produtos/busca?nome=teclado` | Busca parte do nome, sem diferenciar maiúsculas/minúsculas |
| `GET` | `/produtos/estoque-baixo` | Lista produtos com quantidade menor que 5 |
| `GET` | `/produtos/preco?max=200` | Lista produtos com preço menor ou igual ao máximo |
| `GET` | `/produtos/ordenados` | Lista produtos por preço crescente |
| `GET` | `/produtos/{id}` | Consulta produto; retorna `404` se não existir |
| `PUT` | `/produtos/{id}` | Atualiza produto existente; retorna `404` se não existir |
| `DELETE` | `/produtos/{id}` | Remove produto e retorna `204 No Content`; `404` se não existir |

Exemplo de corpo JSON para cadastro e atualização:

```json
{
  "nome": "Teclado mecânico",
  "preco": 249.90,
  "quantidade": 12,
  "marca": "KeyPro",
  "garantiaMeses": 12
}
```

O campo `id` é gerado pela base de dados. `nome` e `marca` são obrigatórios; preço e quantidade não podem ser negativos; garantia deve ser zero ou maior.

Exemplos dos filtros: `GET /produtos/busca?nome=teclado`, `GET /produtos/estoque-baixo`, `GET /produtos/preco?max=200` e `GET /produtos/ordenados`. Cada consulta devolve uma lista, que pode estar vazia.

## Roteiro de validação manual

1. Inicie o PostgreSQL e confirme que `api_produtos` existe.
2. Inicie a aplicação e cadastre um produto com o JSON de exemplo:

   ```bash
   curl -i -X POST http://localhost:8080/produtos -H "Content-Type: application/json" -d '{"nome":"Teclado mecânico","preco":249.90,"quantidade":12,"marca":"KeyPro","garantiaMeses":12}'
   ```

3. Use o `id` retornado para testar `GET /produtos/{id}`, `PUT /produtos/{id}` e `DELETE /produtos/{id}`. Confira `GET /produtos` para a listagem.
4. Consulte um ID inexistente com GET e PUT; ambos devem retornar `404`. A exclusão bem-sucedida deve retornar `204`.
5. Cadastre outro produto, reinicie a aplicação e consulte-o novamente para confirmar persistência no PostgreSQL.

## Persistência e esquema

O mapeamento JPA usa `ddl-auto=update`. A entidade `Produto` corresponde à tabela `produtos`; seus campos de personalização são `marca` e `garantia_meses`. Consulte os registos diretamente no pgAdmin para confirmar que estão no PostgreSQL.
