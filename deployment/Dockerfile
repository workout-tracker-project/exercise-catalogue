# Build from the project root:
#   docker build -f deployment/Dockerfile -t exercise-catalogue .

FROM maven:3.9-eclipse-temurin-25 AS build
WORKDIR /build

COPY pom.xml .
COPY exercise-catalogue-api/pom.xml exercise-catalogue-api/
COPY exercise-catalogue-services/pom.xml exercise-catalogue-services/
COPY exercise-catalogue-persistence/pom.xml exercise-catalogue-persistence/

COPY exercise-catalogue-api/src exercise-catalogue-api/src
COPY exercise-catalogue-services/src exercise-catalogue-services/src
COPY exercise-catalogue-persistence/src exercise-catalogue-persistence/src

RUN mvn -B package -DskipTests

FROM eclipse-temurin:25-jre
WORKDIR /app

COPY --from=build /build/exercise-catalogue-api/target/quarkus-app/lib/ lib/
COPY --from=build /build/exercise-catalogue-api/target/quarkus-app/*.jar ./
COPY --from=build /build/exercise-catalogue-api/target/quarkus-app/app/ app/
COPY --from=build /build/exercise-catalogue-api/target/quarkus-app/quarkus/ quarkus/

USER 1000

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "quarkus-run.jar"]
