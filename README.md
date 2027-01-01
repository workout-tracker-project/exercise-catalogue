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

## Deployment on Azure

The service runs in Azure Container Instances from the published image `pusnejc/exercise-catalogue:1.0.0`, with its data in Azure Database for PostgreSQL. Both are in the resource group `workout-tracker` in the Denmark East region:

- PostgreSQL flexible server `exercise-catalogue-db-dk`: Burstable B1ms, 32 GiB, database `exercise_catalogue`, public access limited to Azure services
- Container instance `exercise-catalogue`: 1 vCPU, 1.5 GiB, port `8080`, restart policy *On failure*

The container gets the database settings as environment variables, the password as a secure one so it isn't shown in the portal or the CLI. Liquibase creates and seeds the tables when the container starts.

The resources are stopped when not in use. Start them (the database first, so the service can connect when it starts):

```powershell
az postgres flexible-server start --resource-group workout-tracker --name exercise-catalogue-db-dk
az container start --resource-group workout-tracker --name exercise-catalogue
```

The API is then served at `http://exercise-catalogue-pusnejc.gefbd5fgb5cjatgj.denmarkeast.azurecontainer.io:8080/v1`. If the container instance has been recreated, the hostname can change; look up the current one with:

```powershell
az container show --resource-group workout-tracker --name exercise-catalogue --query ipAddress.fqdn -o tsv
```

and use `http://<hostname>:8080/v1`.

Stop them again:

```powershell
az container stop --resource-group workout-tracker --name exercise-catalogue
az postgres flexible-server stop --resource-group workout-tracker --name exercise-catalogue-db-dk
```

A stopped database starts again automatically after 7 days. To remove everything, delete the resource group:

```powershell
az group delete --name workout-tracker
```

To recreate the container instance once the database exists:

```powershell
$pw = Read-Host "Database password"
az container create --resource-group workout-tracker --name exercise-catalogue --location denmarkeast --image docker.io/pusnejc/exercise-catalogue:1.0.0 --os-type Linux --cpu 1 --memory 1.5 --ip-address Public --dns-name-label exercise-catalogue-pusnejc --ports 8080 --restart-policy OnFailure --environment-variables QUARKUS_DATASOURCE_JDBC_URL="jdbc:postgresql://exercise-catalogue-db-dk.postgres.database.azure.com:5432/exercise_catalogue?sslmode=require" QUARKUS_DATASOURCE_USERNAME=catalogue_admin --secure-environment-variables QUARKUS_DATASOURCE_PASSWORD=$pw
```

## Ownership

Maintained by [pusnejc](https://github.com/pusnejc).

## Related links

- [Project documentation](docs/)
- [Workout Sessions repository](https://github.com/workout-tracker-project/workout-sessions)
