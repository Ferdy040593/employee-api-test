### Prerequisites

- Java 23 or higher
- Maven 3.6 or higher
- TestNG
- Restassured

### Installation

1. Run `mvn clean install`

### Configuration

Edit the `src/main/resources/config.properties` file to configure:

- Base URL for API requests
- Logging preferences

## Running Tests

- Run all tests : mvn clean test
- Run specific test classes : mvn clean test -Dtest=EmployeeApiTest
- Run specific test methods : mvn clean test -Dtest=EmployeeApiTest#testCreateEmployee