package io.github.pusnejc.workouttracker.catalogue.api.problems;

import java.util.List;

import io.github.pusnejc.workouttracker.catalogue.api.model.ProblemErrorsInner;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class ConstraintViolationMapper implements ExceptionMapper<ConstraintViolationException> {
    @Override
    public Response toResponse(ConstraintViolationException exception) {
        List<ProblemErrorsInner> errors = exception.getConstraintViolations().stream()
                .map(violation -> new ProblemErrorsInner()
                        .field(fieldName(violation))
                        .message(violation.getMessage()))
                .toList();

        return Problems.invalidQueryParameters("One or more query parameters are invalid.", errors);
    }

    private static String fieldName(ConstraintViolation<?> violation) {
        String path = violation.getPropertyPath().toString();
        int separator = path.lastIndexOf('.');
        return separator >= 0 ? path.substring(separator + 1) : path;
    }
}
