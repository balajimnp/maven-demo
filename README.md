# maven-demo

[![CI](https://github.com/balajimnp/maven-demo/actions/workflows/ci.yml/badge.svg)](https://github.com/balajimnp/maven-demo/actions/workflows/ci.yml)

Starter Maven project (Java 21, JUnit 5).

## Structure

```
maven-demo/
├── pom.xml
├── src/
│   ├── main/
│   │   ├── java/com/balaji/App.java
│   │   └── resources/application.properties
│   └── test/
│       └── java/com/balaji/AppTest.java
```

## Build and run

```
mvn clean package
java -jar target/maven-demo-1.0.0-SNAPSHOT.jar
```

Requires JDK 21+ and Maven 3.9+.

## Publishing (GitHub Packages)

Every push to `main` builds, tests and publishes the jar to
[GitHub Packages](https://github.com/balajimnp/maven-demo/packages) via GitHub Actions.

To publish from your own machine instead, `~/.m2/settings.xml` needs a server with id `github`
whose password is a personal access token with the `write:packages` scope. Then run:

```
$env:GITHUB_TOKEN = "<your token>"
mvn deploy
```
