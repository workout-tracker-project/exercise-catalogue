package io.github.pusnejc.workouttracker.catalogue.api.problems;

import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class WebApplicationExceptionMapper implements ExceptionMapper<WebApplicationException> {
    @Override
    public Response toResponse(WebApplicationException exception) {
        int statusCode = exception.getResponse().getStatus();
        Response.Status known = Response.Status.fromStatusCode(statusCode);
        String code = known != null ? known.name() : "REQUEST_FAILED";

        return Problems.problem(statusCode, exception.getResponse().getStatusInfo().getReasonPhrase(), code,
                "The request could not be processed.");
    }

}
