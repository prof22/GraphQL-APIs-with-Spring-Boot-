# 🏦 Bank Account Management System -- GraphQL API

A simple **Bank Account Management Backend** built with **Spring Boot
3** and **GraphQL** using `spring-boot-starter-graphql`.

This project is perfect as: - 📘 A learning project - 🚀 A GraphQL
starter template - 💼 An interview/demo project

------------------------------------------------------------------------

## ✨ Features

-   ✅ Query all bank accounts\
-   ✅ Query a single account by ID\
-   ✅ Create a new account\
-   ✅ Update account (partial updates supported)\
-   ✅ Delete an account\
-   ✅ In-memory storage (easy to extend to JPA / PostgreSQL / H2)

------------------------------------------------------------------------

## 🛠 Tech Stack

-   **Java 17**
-   **Spring Boot 3.2+**
-   **Spring GraphQL**
-   **Maven**
-   **In-memory List storage**

------------------------------------------------------------------------

## 📁 Project Structure

    bank-account-graphql/
    ├── src/
    │   ├── main/
    │   │   ├── java/com/example/
    │   │   │   ├── BankAccountGraphqlApplication.java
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
    │   │           └── schema.graphqls
    │   └── test/
    └── pom.xml

------------------------------------------------------------------------

## 🚀 Getting Started

### 📌 Prerequisites

-   Java 17+
-   Maven 3.6+
-   Git

------------------------------------------------------------------------

### 🔄 Clone & Run

``` bash
git clone https://github.com/YOUR-USERNAME/bank-account-graphql.git
cd bank-account-graphql
mvn clean install
mvn spring-boot:run
```

Or run directly from your IDE:

    BankAccountGraphqlApplication.main()

------------------------------------------------------------------------

## 🌐 Application URLs

  Service                  URL
  ------------------------ --------------------------------
  Base URL                 http://localhost:8080
  GraphQL Endpoint         http://localhost:8080/graphql
  GraphiQL UI (optional)   http://localhost:8080/graphiql

------------------------------------------------------------------------

## 🧪 Enable GraphiQL (Optional)

Add this to:

    src/main/resources/application.properties

``` properties
spring.graphql.graphiql.enabled=true
```

Then open:

    http://localhost:8080/graphiql

------------------------------------------------------------------------

# 📬 API Examples (GraphQL)

All requests:

    POST http://localhost:8080/graphql
    Content-Type: application/json

------------------------------------------------------------------------

## 1️⃣ Create Account

``` json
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
```

------------------------------------------------------------------------

## 2️⃣ Get All Accounts

``` json
{
  "query": "query { accounts { id accountNumber balance ownerName } }"
}
```

------------------------------------------------------------------------

## 3️⃣ Get One Account

``` json
{
  "query": "query GetAccount($id: ID!) { account(id: $id) { id accountNumber balance ownerName } }",
  "variables": {
    "id": "550e8400-e29b-41d4-a716-446655440000"
  }
}
```

------------------------------------------------------------------------

## 4️⃣ Update Account (Partial Update)

``` json
{
  "query": "mutation UpdateAccount($id: ID!, $input: UpdateAccountInput!) { updateAccount(id: $id, input: $input) { id balance ownerName } }",
  "variables": {
    "id": "replace-with-real-uuid",
    "input": {
      "balance": 45000.00
    }
  }
}
```

------------------------------------------------------------------------

## 5️⃣ Delete Account

``` json
{
  "query": "mutation DeleteAccount($id: ID!) { deleteAccount(id: $id) }",
  "variables": {
    "id": "replace-with-real-uuid"
  }
}
```

------------------------------------------------------------------------

## 🤝 Contributing

``` bash
git checkout -b feature/amazing-feature
git commit -m "Add amazing feature"
git push origin feature/amazing-feature
```

------------------------------------------------------------------------

## 📄 License

This project is licensed under the **MIT License**.

------------------------------------------------------------------------

⭐ If you like this project, give it a star!
