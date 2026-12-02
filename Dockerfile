# syntax=docker/dockerfile:1

FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /workspace
COPY gradlew settings.gradle build.gradle ./
COPY gradle ./gradle
RUN --mount=type=cache,target=/root/.gradle ./gradlew --no-daemon dependencies > /dev/null
COPY src ./src
# Tests are run by the CI pipeline, not at image build time
RUN --mount=type=cache,target=/root/.gradle ./gradlew --no-daemon bootWar -x test

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
RUN addgroup -S app && adduser -S -G app app
COPY --from=build /workspace/build/libs/*.war app.war
USER app
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.war"]
