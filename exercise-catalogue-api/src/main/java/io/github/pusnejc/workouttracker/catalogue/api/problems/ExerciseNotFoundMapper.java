package io.github.pusnejc.workouttracker.catalogue.api.problems;

import io.github.pusnejc.workouttracker.catalogue.services.exceptions.ExerciseNotFoundException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class ExerciseNotFoundMapper implements ExceptionMapper<ExerciseNotFoundException> {

    @Override
    public Response toResponse(ExerciseNotFoundException exception) {
        return Problems.resourceNotFound(exception.getMessage());
    }
}
