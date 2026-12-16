# JPA Article Persistence Lab

Academic lab: article persistence using Hibernate, JPA and MySQL.

## What this project demonstrates

ArticleDao manages Article entities and main.Main is the console entry point. META-INF/persistence.xml supplies the MySQL configuration. The compiler target is Java 21.

## Technology

- Java 21 and Maven
- `hibernate-core`
- `mysql-connector-j`

## Repository layout

| Path | Purpose |
| --- | --- |
| [pom.xml](pom.xml) | Build and dependency definitions |
| [src/main/java/](src/main/java/) | Application source |
| [src/main/resources/META-INF/persistence.xml](src/main/resources/META-INF/persistence.xml) | Runtime configuration |

## Local setup

Install a compatible JDK and Maven. Start any database or identity provider described above, then configure the connection locally. Spring Boot datasource values can be overridden with SPRING_DATASOURCE_URL, SPRING_DATASOURCE_USERNAME and SPRING_DATASOURCE_PASSWORD.

Commands below start at the repository root:

```bash
mvn clean package -DskipTests
mvn compile org.codehaus.mojo:exec-maven-plugin:3.5.0:java -Dexec.mainClass=main.Main
```

## Verification

Run `mvn test` from the repository root. This invokes the existing Maven test lifecycle; it does not imply that an automated test suite exists. Database-backed integration tests require their configured services. For Spring Boot modules, open http://localhost:8080 after startup and exercise the routes described above.

## Configuration and security

This is an academic learning project. Demonstration accounts, permissive local settings and sample secrets are unsuitable for public deployment. Keep credentials in environment variables or untracked local configuration, and review the dependency versions before deployment. Existing generated files remain tracked until a separate cleanup is approved.
