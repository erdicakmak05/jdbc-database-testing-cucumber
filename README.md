# JDBC Database Testing with Cucumber

Database test automation framework using JDBC with Cucumber BDD for SQL Server CRUD operations.

## Tech Stack

- **Java 17**
- **JDBC** - Database connectivity
- **MS SQL Server** - Target database (MSSQL JDBC 12.8)
- **Cucumber 7.20** - BDD framework
- **JUnit** - Test runner
- **Maven** - Build management
- **Log4j2** - Logging framework

## Project Structure

```
├── configuration.properties        # Database connection configuration
└── src/test/
    ├── java/
    │   ├── dbStepdefinitions/      # Step definitions + Hooks
    │   ├── runner/                 # Cucumber runner
    │   └── utilities/              # DBUtils, ConfigReader, Driver
    └── resources/
        └── features/               # Feature files (4 CRUD scenarios)
```

## Features

- **4 Test Scenarios** covering database Read, List, Update operations
- **DBUtils utility class** - comprehensive JDBC wrapper with:
  - Single cell value retrieval
  - Row as list or map
  - Full result set as list of lists or list of maps
  - Column data extraction
  - Column names retrieval
  - Row count
- **Configuration-driven** database credentials
- **Automatic connection cleanup** via Cucumber Hooks

## Prerequisites

- Java 17+
- Maven 3.8+
- Access to SQL Server database

## Running Tests

```bash
# Run all database tests
mvn clean test

# Run specific tag
mvn clean test -Dcucumber.filter.tags="@db-read"
```

## Configuration

Update `configuration.properties` with your database connection:

```properties
db.url=jdbc:sqlserver://host:port;databaseName=dbname
db.username=your_username
db.password=your_password
```
