# Loan Management System API (Spring Boot)

A REST API for managing borrowers, loans and payments, built with Spring Boot and backed by a MySQL database. It validates requests, calculates interest and balances, and returns JSON.

## Project Series

1. [Java Swing with file storage](https://github.com/m-zethy/JavaSwingProjectOOP)
2. [Java Swing with MySQL](https://github.com/m-zethy/LoanManagementSystem-IntegratedSQL)
3. [API in pure Java](https://github.com/m-zethy/LoanManagementSystemAPI-PureJava) (unfinished)
4. [**REST API with Spring Boot**](https://github.com/m-zethy/LoanManagementSystemAPI-SpringBoot) (you are here)
5. [Java Swing client application](https://github.com/m-zethy/LoanManagementSystemAPI-ClientSide)

In version 3, I tried to build an API by hand to understand how one works. This version uses the same database structure, but Spring Boot handles the server, routing and JSON, so the API is usable. The Swing client in version 5 uses it as its backend, and I have also run the two together over an [ngrok](https://ngrok.com/) connection.

## Features

- Create, read, update and delete borrowers, loans and payments
- View the loans of a borrower and the payments of a loan
- Calculate simple interest or quarterly compound interest, future value and outstanding balance
- Block payments on loans that aren't **ACTIVE**, and payments larger than the outstanding balance
- Mark a loan **FULLY PAID** when a payment clears its balance
- Set a borrower to **ACTIVE** when a loan is created, and **INACTIVE** when a payment clears their last unpaid loan
- Return validation and error messages as JSON

## Technologies Used

- Java 25
- Spring Boot 4.2 (Web MVC, JDBC, Validation)
- MySQL 8.4 with MySQL Connector/J
- Maven
- Postman for testing requests

## Project Architecture

| Package | Responsibility |
|---|---|
| `controller` | Endpoints and HTTP status codes |
| `service` | Business rules and transactions |
| `repository` | SQL queries through `JdbcTemplate` |
| `dto` | Request bodies with validation rules, and response objects |
| `management` | Loan calculations |
| `exception` | Turning errors into JSON responses |

Client → `controller` → `service` → `repository` → MySQL

**Design decisions**

- **Separate request classes for `POST`, `PUT` and `PATCH`**, because each method has different required fields.
- **Balances are calculated, not stored**, as the loan's future value minus the sum of its payments.
- **Creating a loan or payment runs in a transaction**, so the record and its status changes are saved together or not at all.
- **SQL is written by hand with `JdbcTemplate`**, with values passed as parameters.
- **The database password comes from an environment variable**, not the source code.

## API Endpoints

Base URL: `http://localhost:8080`

These work the same way for `/api/borrowers`, `/api/loans` and `/api/payments`:

| Method | Path | Action | Success |
|---|---|---|---|
| `GET` | `/api/borrowers` | List all | 200 |
| `GET` | `/api/borrowers/{id}` | Get one | 200 |
| `POST` | `/api/borrowers` | Create | 201 |
| `PUT` | `/api/borrowers/{id}` | Replace the details | 200 |
| `PATCH` | `/api/borrowers/{id}` | Update only the fields sent | 200 |
| `DELETE` | `/api/borrowers/{id}` | Delete | 204 |

Related records:

| Method | Path | Returns |
|---|---|---|
| `GET` | `/api/borrowers/{borrowerId}/loans` | A borrower's loans |
| `GET` | `/api/borrowers/{borrowerId}/loans/{loanId}` | One of those loans |
| `GET` | `/api/borrowers/{borrowerId}/payments` | A borrower's payments (see [Known Limitations](#known-limitations)) |
| `GET` | `/api/borrowers/{borrowerId}/payments/{paymentId}` | One of those payments (see [Known Limitations](#known-limitations)) |
| `GET` | `/api/loans/{loanId}/payments` | A loan's payments |
| `GET` | `/api/loans/{loanId}/payments/{paymentId}` | One of those payments |

### Main request rules

| Field | Rule |
|---|---|
| `borrowerName`, `borrowerBirthday`, `borrowerPhoneNo` | Required; phone number and email must be unique |
| `borrowerGender` | `M` or `F` |
| `loanPrincipalAmount` | Up to 100,000.00 |
| `loanInterestType` | `SIMPLE` or `COMPOUND` |
| `loanInterestRate` | Yearly percentage, at least 5.00 |
| `loanNumberInYears` | Up to 20 |
| `paymentAmount` | At least 1,000.00 |
| `paymentMethod` | `CASH`, `BANK TRANSFER` or `CHECK` |

### Error responses

| Status | When |
|---|---|
| 400 | A field is missing or invalid |
| 404 | The record doesn't exist |
| 409 | The request breaks a payment rule or conflicts with existing data, such as deleting a borrower who has loans |

## Screenshots

*Requests sent from Postman. All borrower data shown is sample data.*

### Borrowers
![List of borrowers](screenshots/get-borrowers.png)
![Creating a borrower](screenshots/create-borrower.png)

### Loans
The interest, future value and outstanding balance are calculated by the API.

![Creating a loan](screenshots/create-loan.png)

### Payments
![Recording a payment](screenshots/create-payment.png)

### Error Handling
**400:** a required field is missing

![Validation error](screenshots/error-validation.png)

**404:** the loan doesn't exist

![Loan not found error](screenshots/error-not-found.png)

**409:** the payment is larger than the balance

![Payment exceeds balance error](screenshots/error-exceeds-balance.png)

## Database Structure

`borrowers` → `loans` → `payments`

A borrower can have many loans, and a loan can have many payments. Records that others depend on can't be deleted.

Each table also has a change-set table and an audit-log table for recording edits. The API doesn't write to them yet. The full structure is in [`database.sql`](database.sql).

## Prerequisites

- JDK 25 or later
- MySQL Server 8.4
- IntelliJ IDEA (optional)

Maven doesn't need to be installed, because the project includes the Maven Wrapper.

## Installation and Setup

```bash
git clone https://github.com/m-zethy/LoanManagementSystemAPI-SpringBoot.git
cd LoanManagementSystemAPI-SpringBoot
```

Create the database. From Command Prompt (add MySQL's `bin` folder to your PATH if `mysql` isn't recognized):

```bash
mysql -u root -p -e "source database.sql"
```

This creates the `loan_management_system_api` database and its tables. Run it once. If you already created this database for version 3, skip this step.

## Configuration

| Variable | Required | Value |
|---|---|---|
| `DB_PASSWORD` | Yes | Your MySQL password |
| `DB_USERNAME` | No | Your MySQL username (`root` if not set) |

The database address is `localhost:3306`. To change it, edit `src/main/resources/application.properties`.

## How to Run

**IntelliJ IDEA:** open the project folder and wait for Maven to load the dependencies. In the run configuration for `LoanManagementApiApplication`, add `DB_PASSWORD=your_password` under **Environment variables**, then click **Run**.

**PowerShell:**

```powershell
$env:DB_USERNAME="your_username"
$env:DB_PASSWORD="your_password"
.\mvnw.cmd spring-boot:run
```

The console prints `DATABASE CONNECTION SUCCESSFUL!` when the API is connected. Open `http://localhost:8080/api/borrowers` to check it. A new database returns an empty list, `[]`.

## What I Learned

The hardest part for me was Maven itself. Through this project I learned why it matters: an API like this depends on many external libraries, and Maven downloads and connects them for me instead of my having to add each one manually.

Beyond that, building the controllers, services and repositories was much easier than in my pure Java version.

What this version puts into practice:

- Designing REST endpoints with fitting HTTP methods and status codes
- Separating controllers, services and repositories
- Validating request bodies with annotations
- Handling exceptions in one place
- Using transactions for actions that change several records

## Known Limitations

**Borrowers**

- `/api/borrowers/{borrowerId}/payments` always returns an empty list, and `/payments/{paymentId}` under it returns 204, because the IDs in the path aren't read. Use the `/api/loans/{loanId}/payments` endpoints instead.
- `borrowerGender` is not marked as required, but leaving it out when creating a borrower saves the record and returns a 500 error. Listing borrowers then fails too.
- Loans listed under a borrower show `null` for interest, future value and outstanding balance. The `/api/loans` endpoints show the calculated values.

**Loans and payments**

- A loan with less than 1,000.00 left can't be fully paid, because of the minimum payment.
- Editing or deleting a payment doesn't check the balance again or update the loan and borrower statuses.

**General**

- There is no authentication, so anyone who can reach the API can read and change its data. Use only sample data if you expose it through a tunnel such as ngrok.
- Unknown URLs and invalid JSON return 500 instead of 404 or 400.
- Automated testing only checks that the application starts.

## Future Improvements

- Fix the limitations above
- Improve validation and security, and add authentication
- Make the API ready for other programs to use, not only my own client
- Improve the business logic and add new loan features
