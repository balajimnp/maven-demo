# CLAUDE.md

Guidance for Claude when working in this repository.

## Project

- Maven project, Java 21, JUnit 5.
- groupId `com.balaji`, artifactId `maven-demo`.
- Source: `src/main/java/com/balaji`, tests: `src/test/java/com/balaji`.

## Commands

- Build: `mvn clean package`
- Test: `mvn test`
- Run: `java -jar target/maven-demo-1.0.0-SNAPSHOT.jar`

## Conventions

- Add a JUnit test for every new public method.
- Keep packages under `com.balaji`.
- Remote: https://github.com/balajimnp/maven-demo (branch `main`).
