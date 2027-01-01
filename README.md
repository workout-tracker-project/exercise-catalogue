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

## Ownership

Maintained by [pusnejc](https://github.com/pusnejc).

## Related links

- [Project documentation](docs/)
- [Workout Sessions repository](https://github.com/workout-tracker-project/workout-sessions)
