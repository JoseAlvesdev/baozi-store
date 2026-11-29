# Baozi Store API

API REST desenvolvida com Java e Spring Boot para gerenciamento de clientes, produtos, pedidos e controle de estoque de uma loja fictícia especializada na venda de pão chinês (Baozi).

O projeto foi desenvolvido com o objetivo de aplicar conceitos de desenvolvimento Back-End, arquitetura em camadas, persistência de dados, validação de informações e implementação de operações REST.

---

## Sobre o projeto

A Baozi Store é uma pequena loja especializada na comercialização de Baozi, um pão chinês tradicional.

Para melhorar a organização do negócio, foi desenvolvida uma API REST responsável por gerenciar os clientes cadastrados, os produtos comercializados e os pedidos realizados.

A aplicação também possui regras de negócio para controlar a disponibilidade dos produtos e manter a consistência do estoque durante as operações com pedidos.

## Tecnologias utilizadas

- **Java 17** — linguagem de programação.
- **Spring Boot** — estrutura principal da aplicação.
- **Spring Web** — criação dos endpoints REST.
- **Spring Data JPA** — persistência e acesso aos dados.
- **Hibernate** — implementação da especificação JPA.
- **MySQL** — banco de dados relacional.
- **Jakarta Bean Validation** — validação dos dados de entrada.
- **Maven** — gerenciamento de dependências e build.
- **Swagger UI / OpenAPI** — Documentação interativa e visualização dos endpoints da API.
- **Postman** — Testes e validação das requisições HTTP.

## Funcionalidades

- Cadastro, consulta, atualização e exclusão de clientes.
- Cadastro, consulta, atualização e exclusão de produtos.
- Registro, consulta, atualização e exclusão de pedidos.
- Relacionamento entre clientes, produtos e pedidos.
- Controle automático de estoque durante as operações com pedidos.
- Validação dos dados recebidos pela API.
- Tratamento centralizado de exceções.
- Respostas HTTP adequadas para cada operação.

## Modelagem de dados

A aplicação possui três entidades principais:

### Customer

Representa os clientes cadastrados na loja.

| Campo | Tipo | Descrição |
|---|---|---|
| `id` | Long | Identificador único do cliente. |
| `name` | String | Nome do cliente. |
| `registeredAt` | LocalDate | Data de cadastro do cliente. |

### Product

Representa os produtos comercializados pela loja.

| Campo | Tipo | Descrição |
|---|---|---|
| `id` | Long | Identificador único do produto. |
| `name` | String | Nome do produto. |
| `price` | BigDecimal | Preço unitário do produto. |
| `inStock` | Boolean | Indica se existe estoque disponível. |
| `quantity` | Integer | Quantidade disponível em estoque. |
| `createdAt` | LocalDateTime | Data e horário de criação do produto. |

### Order

Representa os pedidos realizados pelos clientes.

| Campo | Tipo | Descrição |
|---|---|---|
| `id` | Long | Identificador único do pedido. |
| `customer` | Customer | Cliente associado ao pedido. |
| `product` | Product | Produto associado ao pedido. |
| `quantity` | Integer | Quantidade solicitada. |
| `createdAt` | LocalDateTime | Data e horário de criação do pedido. |

### Relacionamentos

- Um cliente pode possuir vários pedidos.
- Um produto pode estar associado a vários pedidos.
- Cada pedido está associado a um cliente e a um produto.

## Endpoints da API

Os endpoints estão organizados por recurso, seguindo a convenção REST.

### Customers — Clientes

| Método | Endpoint | Descrição |
|---|---|---|
| `POST` | `/customers` | Cadastra um cliente. |
| `GET` | `/customers` | Lista todos os clientes. |
| `GET` | `/customers/{id}` | Consulta um cliente pelo ID. |
| `PUT` | `/customers/{id}` | Atualiza um cliente. |
| `DELETE` | `/customers/{id}` | Exclui um cliente. |

### Products — Produtos

| Método | Endpoint | Descrição |
|---|---|---|
| `POST` | `/products` | Cadastra um produto. |
| `GET` | `/products` | Lista todos os produtos. |
| `GET` | `/products/{id}` | Consulta um produto pelo ID. |
| `PUT` | `/products/{id}` | Atualiza um produto. |
| `DELETE` | `/products/{id}` | Exclui um produto. |

### Orders — Pedidos

| Método | Endpoint | Descrição |
|---|---|---|
| `POST` | `/orders` | Registra um pedido. |
| `GET` | `/orders` | Lista todos os pedidos. |
| `GET` | `/orders/{id}` | Consulta um pedido pelo ID. |
| `PUT` | `/orders/{id}` | Atualiza um pedido. |
| `DELETE` | `/orders/{id}` | Exclui um pedido. |

## Documentação da API

A API possui documentação interativa gerada com OpenAPI e disponibilizada pelo Swagger UI.

- **Swagger UI:** [Acessar documentação interativa](http://localhost:8080/swagger-ui/index.html)

  Para copiar o endereço:
  ```text
  http://localhost:8080/swagger-ui/index.html
  ```

- **OpenAPI (JSON):** [Visualizar especificação da API](http://localhost:8080/v3/api-docs)

  Para copiar o endereço:
  ```text
  http://localhost:8080/v3/api-docs
  ```

> **Nota:** Para acessar os links, é necessário executar a aplicação localmente.

## Regras de negócio

A aplicação implementa regras para preservar a integridade dos dados e o controle das operações comerciais.

**Controle de estoque**
- Um pedido somente pode ser registrado quando existe quantidade suficiente do produto em estoque.
- Ao registrar um pedido, a quantidade solicitada é descontada automaticamente do estoque.
- Ao excluir um pedido, a quantidade correspondente é devolvida ao estoque.
- A atualização de um pedido considera as diferenças entre a quantidade anterior e a nova quantidade, ajustando o estoque.

**Integridade dos relacionamentos**
- Clientes que possuem pedidos associados não podem ser excluídos.
- Produtos que possuem pedidos associados não podem ser excluídos.
- Os pedidos mantêm referências aos respectivos clientes e produtos.

**Validação**
- Os dados recebidos são validados antes de serem processados.
- Campos obrigatórios, formatos e limites de valores são verificados por meio do Jakarta Bean Validation.

## Tratamento de erros

A API utiliza exceções personalizadas e um mecanismo global de tratamento com `@RestControllerAdvice`.

As respostas de erro são retornadas em formato JSON, contendo informações como:

- `status`: código HTTP.
- `error`: descrição do status HTTP.
- `message`: mensagem explicativa.
- `timestamp`: data e horário da ocorrência.

Principais códigos HTTP utilizados:

| Código | Descrição |
|---|---|
| `200 OK` | Operação realizada com sucesso. |
| `201 Created` | Recurso criado com sucesso. |
| `204 No Content` | Recurso excluído com sucesso. |
| `400 Bad Request` | Dados enviados são inválidos. |
| `404 Not Found` | Recurso solicitado não foi encontrado. |
| `409 Conflict` | Operação não pode ser realizada devido a uma regra de negócio. |

## Estrutura do projeto

A aplicação segue uma arquitetura em camadas, separando as responsabilidades de cada componente.

```text
src/
└── main/
    ├── java/
    │   └── br/com/baozistore/
    │       ├── config/
    │       ├── constants/
    │       ├── controller/
    │       ├── dto/
    │       ├── model/
    │       ├── exception/
    │       ├── repository/
    │       └── service/
    │
    └── resources/
        └── application.properties
```

- **Controller:** recebe as requisições HTTP e retorna as respostas da API.
- **Service:** concentra as regras de negócio e coordena as operações da aplicação.
- **Repository:** realiza o acesso e a persistência dos dados.
- **Model:** representa as entidades persistidas no banco de dados.
- **DTO:** define estruturas específicas para entrada e saída de dados.
- **Exception:** contém exceções personalizadas e o tratamento global de erros.
- **Constants:** centraliza mensagens e constantes reutilizadas.
- **Config:** contém as configurações gerais da aplicação, como a documentação Swagger/OpenAPI.

## Como executar o projeto

### Pré-requisitos

Antes de executar o projeto, certifique-se de ter instalado:

- **Java 17 ou superior** — Ambiente de execução da aplicação.
- **Maven** — Gerenciamento de dependências e build do projeto.
- **MySQL 8.0 ou superior** — Sistema de gerenciamento do banco de dados.
- **Git** — Para clonar o repositório (opcional, caso o projeto seja baixado diretamente pelo GitHub).

### 1. Clonar o repositório

```bash
git clone https://github.com/JoseAlvesdev/baozi-store.git
```

### 2. Acessar a pasta do projeto

```bash
cd baozi-store
```

### 3. Configurar o banco de dados

Configure as propriedades de conexão com o MySQL no arquivo `src/main/resources/application-local.properties`, informando o nome do banco de dados, o usuário e a senha correspondentes ao seu ambiente.

1. Copie o arquivo `src/main/resources/application-local.example.properties`;
2. Renomeie a cópia para `application-local.properties`.

Exemplo de configuração:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/baozi_store?createDatabaseIfNotExist=true
spring.datasource.username=SEU_USUARIO
spring.datasource.password=SUA_SENHA
```

**Observações:**
- Substitua `SEU_USUARIO` e `SUA_SENHA` pelas credenciais do seu MySQL.
- Certifique-se de que o MySQL esteja instalado e em execução.
- O parâmetro `createDatabaseIfNotExist=true` permite que o banco de dados seja criado automaticamente caso ainda não exista.

### 4. Executar a aplicação

```bash
mvn spring-boot:run
```

Após a inicialização, a API estará disponível no endereço local configurado pela aplicação, normalmente:

```text
http://localhost:8080
```

## Testes da API

Os endpoints foram testados utilizando o Postman, verificando operações de cadastro, consulta, atualização e exclusão, além das regras de negócio e do tratamento de erros.

## Autor

**José Alves**

Projeto desenvolvido como atividade prática da disciplina de Desenvolvimento Web Back End do curso Engenharia de Software — UNINTER.

<p>© 2026 — Baozi Store API</p>

