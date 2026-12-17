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
- Publish: CI (`.github/workflows/ci.yml`, job `publish`) runs `mvn deploy` to GitHub Packages on every push to `main`. Local `mvn deploy` needs `GITHUB_TOKEN` set (PAT with `write:packages`); `~/.m2/settings.xml` server id `github` reads it.

## Conventions

- Add a JUnit test for every new public method.
- Keep packages under `com.balaji`.
- Remote: https://github.com/balajimnp/maven-demo (branch `main`).
