# CoffeeCatalog API

API REST simples para gerenciar o catálogo de cafés especiais de uma cafeteria. O projeto foi criado como ponto de partida para uma aula introdutória de JPA, Hibernate e Spring Data JPA.

A implementação é propositalmente simplificada para fins educacionais e, nesta etapa, não utiliza banco de dados nem qualquer tecnologia de persistência.

## Tecnologias

- Java 25
- Spring Boot 4.2.0
- Spring Web MVC
- Lombok
- Maven

## Como executar

É necessário ter o Java 25 configurado. Na raiz do projeto, execute:

```bash
./mvnw spring-boot:run
```

A API ficará disponível em `http://localhost:8080`.

Para compilar e executar os testes:

```bash
./mvnw clean test
```

## Estrutura de packages

```text
br.com.infnet.coffeecatalog
├── CoffeeCatalogApplication.java
├── controller
│   └── CafeController.java
├── model
│   └── Cafe.java
└── service
    └── CafeService.java
```

## Endpoints

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/cafes` | Cadastra um café |
| GET | `/cafes` | Lista todos os cafés |
| GET | `/cafes/{id}` | Consulta um café pelo ID |
| PUT | `/cafes/{id}` | Atualiza um café |
| DELETE | `/cafes/{id}` | Exclui um café |
| GET | `/cafes/busca?nome=valor` | Pesquisa cafés parcialmente pelo nome |

## Exemplos

Listar os cafés:

```http
GET http://localhost:8080/cafes
```

Cadastrar um café:

```http
POST http://localhost:8080/cafes
Content-Type: application/json

{
  "nome": "Geisha da Mantiqueira",
  "produtor": "Fazenda Primavera",
  "origem": "Mantiqueira de Minas",
  "torra": "Clara",
  "notasSensoriais": "Jasmim, pêssego e mel",
  "pontuacao": 90.0,
  "preco": 68.90,
  "disponivel": true
}
```

Pesquisar parte do nome, ignorando maiúsculas e minúsculas:

```http
GET http://localhost:8080/cafes/busca?nome=bourbon
```

O arquivo `requests.http` contém exemplos de todos os cenários solicitados e pode ser executado pelo HTTP Client do IntelliJ IDEA.

## Armazenamento em memória

Os cafés são mantidos em um `ArrayList` dentro do service. A aplicação começa com cinco registros fictícios e gera os identificadores automaticamente.

Os dados cadastrados, alterados ou excluídos durante a execução **não são preservados após o reinício da aplicação**. Essa limitação é intencional: o código será posteriormente refatorado em aula para utilizar persistência com JPA.
