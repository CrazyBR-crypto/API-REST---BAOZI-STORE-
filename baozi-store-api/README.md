# Baozi Store - API REST

Projeto acadêmico de API REST para cadastro e consulta de clientes, produtos e pedidos, conforme o enunciado da atividade prática de Desenvolvimento Web Back-End.

## Tecnologias

- Java 17
- Spring Boot 3.4.0
- Spring Web
- Spring Data JPA / Hibernate
- H2 Database (banco relacional em arquivo)
- Bean Validation
- Postman (coleção em `postman/Baozi-Store.postman_collection.json`)

## Como executar

1. Instale o JDK 17 ou superior e o Maven 3.8 ou superior.
2. Abra um terminal na pasta do projeto.
3. Execute `mvn spring-boot:run`.
4. Aguarde a mensagem de inicialização do Spring Boot.
5. A API ficará disponível em `http://localhost:8080`.

O banco H2 será criado em `./data/baozi_store_db`. As tabelas são gerenciadas pelo Spring Data JPA/Hibernate.

## Entidades

### Cliente
- `id`: Long (gerado automaticamente)
- `nome`: String
- `clienteDesde`: LocalDate (`AAAA-MM-DD`)

### Produto
- `id`: Long (gerado automaticamente)
- `nome`: String
- `preco`: BigDecimal
- `estoque`: Boolean

### Pedido
- `id`: Long (gerado automaticamente)
- `clienteId`: Long
- `produtoId`: Long
- `quantidade`: Integer

O cadastro de pedido verifica se o cliente e o produto informados existem, se o produto está disponível e se a quantidade é positiva.

## Endpoints

| Método | Endpoint | Operação |
|---|---|---|
| POST | `/api/clientes` | Criar cliente |
| GET | `/api/clientes` | Listar clientes |
| GET | `/api/clientes/{id}` | Consultar cliente |
| PUT | `/api/clientes/{id}` | Atualizar cliente |
| DELETE | `/api/clientes/{id}` | Excluir cliente |
| POST | `/api/produtos` | Criar produto |
| GET | `/api/produtos` | Listar produtos |
| GET | `/api/produtos/{id}` | Consultar produto |
| PUT | `/api/produtos/{id}` | Atualizar produto |
| DELETE | `/api/produtos/{id}` | Excluir produto |
| POST | `/api/pedidos` | Criar pedido |
| GET | `/api/pedidos` | Listar pedidos |
| GET | `/api/pedidos/{id}` | Consultar pedido |
| PUT | `/api/pedidos/{id}` | Atualizar pedido |
| DELETE | `/api/pedidos/{id}` | Excluir pedido |

## Exemplos de JSON

### Cliente
```json
{
  "nome": "Luis Henrique Martins - SUBSTITUIR_PELO_RU",
  "clienteDesde": "2026-11-22"
}
```

Antes de executar o POST, substitua o texto `SUBSTITUIR_PELO_RU` pelo RU verdadeiro, mantendo o nome seguido do número do RU.

### Produto
```json
{
  "nome": "Baozi Tradicional",
  "preco": 12.50,
  "estoque": true
}
```

### Pedido
```json
{
  "clienteId": 1,
  "produtoId": 1,
  "quantidade": 3
}
```

Os IDs do pedido devem corresponder a registros existentes criados previamente.

## Testes no Postman

1. Inicie a API.
2. No Postman, importe o arquivo `postman/Baozi-Store.postman_collection.json`.
3. Abra as variáveis da coleção e substitua `PREENCHER_RU` em `nomeCliente` pelo RU correto, deixando o nome completo seguido do número.
4. Execute, nesta ordem, os pedidos `POST - Criar cliente`, `POST - Criar produto` e `POST - Criar pedido`. Os IDs são armazenados automaticamente nas variáveis da coleção.
5. Execute os GETs de listagem e de consulta por ID.
6. Execute os DELETEs ao final, pois eles removem os registros usados nos testes.
7. Faça capturas reais da tela do Postman, mostrando a requisição, o status HTTP e o JSON de resposta. Insira as capturas no relatório.

## Console do banco H2

Com a aplicação em execução, acesse `http://localhost:8080/h2-console` e use:

- JDBC URL: `jdbc:h2:file:./data/baozi_store_db`
- User Name: `sa`
- Password: (em branco)

## Estrutura de pacotes

```text
src/main/java/br/com/baozi/store/
├── BaoziStoreApplication.java
├── controller/
│   ├── ClienteController.java
│   ├── ProdutoController.java
│   └── PedidoController.java
├── model/
│   ├── Cliente.java
│   ├── Produto.java
│   └── Pedido.java
├── repository/
│   ├── ClienteRepository.java
│   ├── ProdutoRepository.java
│   └── PedidoRepository.java
└── service/
    └── PedidoService.java
```

## Observação acadêmica

O projeto contém a implementação-fonte e a coleção de requisições para execução local. As capturas de tela exigidas pela atividade precisam ser geradas no Postman após executar a aplicação; elas não são simuladas neste material.
