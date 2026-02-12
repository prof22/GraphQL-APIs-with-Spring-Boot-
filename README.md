# Bank Account Management System – GraphQL API

A simple **Bank Account Management** backend built with **Spring Boot 3** + **GraphQL** (using `spring-boot-starter-graphql`).

Features:
- Query all bank accounts
- Query single account by ID
- Create new account
- Update balance and/or owner name (partial updates)
- Delete account
- In-memory storage (easy to extend to JPA/PostgreSQL/H2)

Perfect as a learning project, GraphQL starter template, or interview demo.

## Tech Stack

- Java 17
- Spring Boot 3.2+
- GraphQL (Spring GraphQL)
- Maven
- In-memory data (List) – no external database required

## Project Structure


bank-account-graphql/
├── src/
│   ├── main/
│   │   ├── java/com/example/
│   │   │   ├── BankAccountGraphqlApplication.java     ← Main class
│   │   │   ├── model/
│   │   │   │   ├── BankAccount.java
│   │   │   │   ├── CreateAccountInput.java
│   │   │   │   └── UpdateAccountInput.java
│   │   │   ├── service/
│   │   │   │   └── BankAccountService.java
│   │   │   └── resolver/
│   │   │       └── BankAccountResolver.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── graphql/
│   │           └── schema.graphqls                     ← GraphQL schema
│   └── test/
└── pom.xml



## Getting Started

### Prerequisites

- Java 17+
- Maven 3.6+
- Git
- (Optional) IntelliJ IDEA / VS Code / Eclipse

### Clone & Run

```bash
# Clone the repo
git clone https://github.com/YOUR-USERNAME/bank-account-graphql.git
cd bank-account-graphql

# Build & run
mvn clean install
mvn spring-boot:run

# Or directly from IDE: run BankAccountGraphqlApplication.main()


The server starts on: http://localhost:8080GraphQL endpoint: http://localhost:8080/graphql(Optional) Interactive GraphiQL UI:
Add to src/main/resources/application.properties:

properties

spring.graphql.graphiql.enabled=true

Then open: http://localhost:8080/graphiqlAPI Examples (GraphQL)All requests → POST http://localhost:8080/graphql1. Create Accountjson

{
  "query": "mutation CreateAccount($input: CreateAccountInput!) { createAccount(input: $input) { id accountNumber balance ownerName } }",
  "variables": {
    "input": {
      "accountNumber": "ACC-10001",
      "balance": 2500.75,
      "ownerName": "Chinedu Okeke"
    }
  }
}

2. Get All Accountsjson

{
  "query": "query { accounts { id accountNumber balance ownerName } }"
}

3. Get One Accountjson

{
  "query": "query GetAccount($id: ID!) { account(id: $id) { id accountNumber balance ownerName } }",
  "variables": { "id": "550e8400-e29b-41d4-a716-446655440000" }
}

4. Update Balance (partial)json

{
  "query": "mutation UpdateBalance($id: ID!, $input: UpdateAccountInput!) { updateAccount(id: $id, input: $input) { id balance ownerName } }",
  "variables": {
    "id": "replace-with-real-uuid",
    "input": { "balance": 45000.00 }
  }
}

5. Delete Accountjson

{
  "query": "mutation DeleteAccount($id: ID!) { deleteAccount(id: $id) }",
  "variables": { "id": "replace-with-real-uuid" }
}

Testing with Postman / Insomnia / AltairMethod: POST
URL: http://localhost:8080/graphql
Header: Content-Type: application/json
Body: paste any of the JSON examples above

Common mistake: typing /graphq instead of /graphql → results in 404Next Steps / Possible ImprovementsReplace in-memory List with JPA + H2/PostgreSQL/MySQL
Add input validation (@Valid, Bean Validation)
Add proper error handling (GraphQL GraphQLError, custom exceptions)
Add authentication (JWT / OAuth2 / Basic Auth)
Add pagination & filtering for accounts query
Add unit & integration tests (@SpringBootTest, GraphQlTester)
Add OpenAPI / GraphQL schema documentation export
Dockerize the app

ContributingFeel free to fork, open issues, or submit PRs!Fork the repo
Create feature branch (git checkout -b feature/amazing-feature)
Commit changes (git commit -m 'Add amazing feature')
Push (git push origin feature/amazing-feature)
Open Pull Request

LicenseMIT License – feel free to use for learning, personal projects, or interviews.Happy coding! 


