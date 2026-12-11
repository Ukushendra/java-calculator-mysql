# Java Calculator

A small calculator project with a browser-based interface, a Spring Boot backend, and MySQL persistence examples. The repository also contains a separate command-line calculator.

## Features

- Browser calculator for addition, subtraction, multiplication, and division.
- Decimal number input and a clear button.
- Division-by-zero handling in the calculator interface and backend service.
- Spring Boot MVC backend using Thymeleaf, Spring Data JPA, and MySQL.
- A calculation-history entity and repository, with a page that can display saved history.
- Separate console calculator source that accepts two numbers and an operator.

## Technology
- HTML, CSS, and JavaScript
- Java 17
- Spring Boot 3.2.5
- Maven
- Thymeleaf
- Spring Data JPA / Hibernate
- MySQL


## Requirements

- JDK 17 or newer
- Maven
- MySQL Server running locally

## Set Up MySQL

The Spring application connects to a database named `calculator_db` on `localhost:3306`. Create the database using the MySQL command-line client:

```sql
CREATE DATABASE IF NOT EXISTS calculator_db;
```

The application has `spring.jpa.hibernate.ddl-auto=update`, so Hibernate creates or updates the `history` table when the application starts. The optional `calculator_db.sql` script can also be used to create the table manually; run it from a MySQL client after selecting `calculator_db`.

### Configure the database login

Update `calculator-spring/src/main/resources/application.properties` so its username and password match your local MySQL account:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/calculator_db
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

Do not commit a real or reused password to source control. For a shared or deployed environment, use environment-based configuration or a secrets manager instead of storing credentials in this file.

## Run the Web Application

From the repository root, enter the Spring Boot module and start it with Maven:

```powershell
cd calculator-spring
mvn spring-boot:run
```

When startup completes, open [http://localhost:8080](http://localhost:8080).

Stop the server with `Ctrl+C` in the terminal where Maven is running.

## How It Works

The calculator buttons currently evaluate a single arithmetic expression in the browser using `static/js/app.js`. The Spring Boot backend also provides a `POST /calculate` route that calculates a result and stores it through JPA, while the home page loads history from MySQL.

**Current limitation:** the browser calculator does not yet submit its calculations to the Spring route. As a result, using the buttons performs calculations in the browser but does not add those calculations to the database history. Connecting the interface to the backend is the main recommended next improvement.

## Project Structure

```text
.
|-- calculator_db.sql
|-- DBConnection.java                 # JDBC helper for the console calculator
|-- Main.java                         # Separate console calculator
|-- README.md
`-- calculator-spring/
    |-- pom.xml
    `-- src/main/
        |-- java/com/example/calculator/
        |   |-- CalculatorApplication.java
        |   |-- CalculatorController.java
        |   |-- CalculatorService.java
        |   |-- HistoryEntry.java
        |   `-- HistoryRepository.java
        `-- resources/
            |-- application.properties
            |-- static/css/style.css
            |-- static/js/app.js
            `-- templates/index.html
```

## Console Calculator

`Main.java` is a separate command-line program. It reads input in this order: first number, second number, then operator. It prints the result and attempts to save it to MySQL through `DBConnection.java`.

The console source is not part of the Maven Spring Boot module. To run it, configure its database credentials and add the MySQL Connector/J driver to the Java classpath. The credentials in `DBConnection.java` are currently hard-coded and should be changed before use.

## Suggested Improvements

1. Connect the browser interface to `POST /calculate` so successful calculations are saved to MySQL.
2. Add automated tests for arithmetic, invalid operators, division by zero, controller requests, and history persistence.
3. Move database credentials out of source files and support environment-specific configuration.
4. Improve input validation and user-facing error messages for malformed or incomplete expressions.
5. Add keyboard support and clearer history controls, such as sorting or clearing entries.
6. Add setup automation, such as a Docker Compose configuration for the application and MySQL.

## Testing Checklist

- Start MySQL and confirm that `calculator_db` exists.
- Confirm the credentials in `application.properties` match the MySQL account.
- Run `mvn spring-boot:run` from `calculator-spring` and open the local page.
- Try addition, subtraction, multiplication, division, decimals, clear, and division by zero.
- Remember that calculations made through the current browser buttons are not persisted until the interface is connected to the backend.
