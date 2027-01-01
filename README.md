# Workout Tracker: Exercise Catalogue

Workout Tracker helps lifters log their strength training and review past workouts.

The Exercise Catalogue service provides the shared list of exercises. When logging a workout, a lifter can browse the catalogue or search by name to find an exercise such as bench press. The Workout Sessions service records the sets they perform.

## Planned MVP

- Browse a predefined exercise catalogue shared by all lifters.
- Search for exercises by name.
- View a selected exercise’s details.

## Build, run, and test

Requires Java 25. Maven is provided through the wrapper.

Build and run all tests:

```powershell
.\mvnw.cmd clean verify
```

Start the local PostgreSQL database (requires Docker):

```powershell
docker compose -f deployment/docker-compose.yaml up -d
```

When the service starts, Liquibase creates the schema and seeds the exercises if they don't exist yet. To stop the database, run `docker compose -f deployment/docker-compose.yaml down` (add `-v` to also delete its data).

Run in development mode (the API is served at `http://localhost:8080/v1`):

```powershell
.\mvnw.cmd quarkus:dev
```

Run the unit tests (they mock storage, so they don't need the database):

```powershell
.\mvnw.cmd test
```

GitHub Actions builds the project and runs the tests on every pull request. A pull request can only be merged into `main` when they pass.

## Run in Docker

The image can run without Java or Maven. Run the commands from the project root.

Start the database:

```powershell
docker compose -f deployment/docker-compose.yaml up -d --wait
```

Build the image (Maven runs inside the build stage, tests are skipped because CI runs them):

```powershell
docker build -f deployment/Dockerfile -t exercise-catalogue .
```

Or pull the published image instead:

```powershell
docker pull pusnejc/exercise-catalogue:latest
```

Run it in the database's network (use `pusnejc/exercise-catalogue:latest` as the last argument for the pulled image):

```powershell
docker run --rm --name exercise-catalogue -p 8080:8080 --network exercise-catalogue_default -e QUARKUS_DATASOURCE_JDBC_URL=jdbc:postgresql://postgres:5432/exercise_catalogue exercise-catalogue
```

The API is then served at `http://localhost:8080/v1`. `--network exercise-catalogue_default` joins the network Docker Compose created for the database, where the database is reachable as `postgres`; inside a container, `localhost` would be the container itself. Any setting from `application.properties` can be overridden the same way with an environment variable, for example `QUARKUS_DATASOURCE_PASSWORD`. Stop the container with `Ctrl+C`.

## Ownership

Maintained by [pusnejc](https://github.com/pusnejc).

## Related links

- [Project documentation](docs/)
- [Workout Sessions repository](https://github.com/workout-tracker-project/workout-sessions)
