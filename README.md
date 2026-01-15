# java-selenium-ui-tests

A showcase **Java Selenium** automation project using:
- Maven
- JUnit 5
- Selenium WebDriver
- WebDriverManager
- Page Object Model (POM)

The sample test automates login scenarios on a stable demo site:
- https://the-internet.herokuapp.com/login

## Prerequisites
- Java 17+
- Maven 3.8+

## Run tests (headless by default)
```bash
cd java-selenium-ui-tests
mvn test
```

## Run tests (headed)
```bash
mvn test -Dheadless=false
```

## Project structure
- `src/test/java/...` – tests + page objects
- `src/test/resources/` – config

## Notes
- This project is CI-friendly (Linux headless).
- You can expand it by adding: Allure reporting, parallel runs, Docker Selenium Grid, etc.
