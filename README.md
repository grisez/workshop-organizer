# Workshop Organizer Web API

Welcome to the Workshop Organizer Web API! This application is designed to facilitate workshops open to the public. Whether you’re organizing coding bootcamps, art classes, or any other type of workshop, this API will help manage registrations, schedules, and resources.

## Table of Contents

1. Context
2. Technical Overview
3. Building and Running
4. Testing
5. Packaging
6. Publishing to GitLab Registry

## Context

Workshops play a crucial role in fostering learning and collaboration. Our application aims to streamline the workshop organization process, making it easier for organizers to manage participants, sessions, and materials. Whether you're a seasoned workshop host or just starting out, this API has got you covered!

## Technical Overview

- **Java Development Kit (JDK):** We use **JDK 21**, tested with **Adoptium**, to power our application.
- **Database:** Our backend relies on a **PostgreSQL 13** database for data storage.
- **Build Tool:** We leverage **Gradle 8.7** for managing dependencies and building the project.
- **Spring Boot:** Our application is based on **Spring Boot 3.2.4**, which provides a robust framework for creating RESTful APIs.
- **Application Server:** Our application can run on Tomcat server that require version 10.1.24.

## Building and Running

To compile and run the application locally, follow these steps:

1. Ensure you have JDK 21 installed.
2. Clone this repository.
3. Navigate to the project root directory.
4. Execute the following command to compile the Java code :
   ```bash
   ./gradlew clean compileJava
   ```
5. To run the application locally, either:
   Execute the main method in the Application class from your IDE.
   Use the Spring Boot Gradle Plugin :
   ```bash
   ./gradlew bootRun
   ```
   For production, package the application as WAR and use a tomcat server

### Run with Docker

Requires Docker with Compose v2. The command below builds the image, starts PostgreSQL, then starts the API once the database is healthy:

```bash
docker compose up -d --build
```

- API: `http://localhost:8080/api/workshops` and `http://localhost:8080/api/notions`
- Swagger UI: `http://localhost:8080`
- Data is kept in the `db-data` volume: `docker compose down -v` removes it.

The database credentials default to the values of `application.properties`. Override them with the `POSTGRES_DB`, `POSTGRES_USER` and `POSTGRES_PASSWORD` variables, in the shell or in a `.env` file next to `docker-compose.yml`.

## Configuration

You can configure the application with these environment variables

- SPRING_DATASOURCE_URL: JDBC URI for DB access (ex. jdbc:postgresql://db:5432/mydatabase)
- SPRING_DATASOURCE_USERNAME: Database user name used by the application
- SPRING_DATASOURCE_PASSWORD: Database user password used by the application

## Testing

We take testing seriously! To verify the correctness of our application, run the following command:

```bash
./gradlew clean test
```

During execution junit reports are generated in the `build/test-results/test` folder.

To run the tests and gather their JUnit reports in `test-results/` (used by the CI):

```bash
./scripts/run-tests.sh
```

## Packaging

When you’re ready to package the application for deployment, create a deployable WAR file:

```bash
./gradlew bootWar
```

The generated war file can be used with many application servers such as Tomcat, Wildfly...

## Publishing to GitLab Registry

To publish your application to a GitLab registry, follow these steps:

1. Set up your GitLab project.
2. Ensure you have the following environment variables configured:

   - GITLAB_PROJECT_ID: The ID of your GitLab project.
   - GITLAB_TOKEN_NAME: The name of the GitLab access token.
   - GITLAB_TOKEN: Your GitLab access token.

3. Execute the following command to publish your application:
   ```bash
   ./gradlew publish
   ```
   Remember to replace placeholders with actual values specific to your project.

Feel free to enhance this README with additional details, such as API endpoints, security considerations, and deployment instructions. Happy organizing! 🚀

## CI/CD

The GitHub Actions workflow `.github/workflows/ci.yml` is the same for the Angular and the Spring Boot applications: it detects the project type from the files of the repository.

| Job | Runs on | What it does |
| --- | --- | --- |
| `test` | every push and pull request | runs `scripts/run-tests.sh` and shows the JUnit report in the run |
| `build` | every push, once the tests pass | builds the Docker image and pushes it to `ghcr.io/<owner>/<repository>`, tagged `<branch>-<sha>`, `<branch>` and `sha-<sha>` |
| `release` | push on `main` | runs semantic-release, then tags the image already built with the version and `latest` |

Branches: work on `feature/*`, merged into `develop` by pull request; `develop` is merged into `main` to release.

Commit messages follow [Conventional Commits](https://www.conventionalcommits.org/): semantic-release reads them to compute the next version (`fix` → patch, `feat` → minor, `BREAKING CHANGE` → major), writes it in the project files and `CHANGELOG.md`, and creates the GitHub release. Its configuration is in `.releaserc.json`.
