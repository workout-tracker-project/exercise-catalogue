package io.github.pusnejc.workouttracker.catalogue.api.problems;

import io.github.pusnejc.workouttracker.catalogue.api.model.Problem;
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

        return Response.status(statusCode)
                .type(ProblemMediaType.APPLICATION_PROBLEM_JSON)
                .entity(new Problem()
                        .type(Problem.TypeEnum.ABOUT_BLANK)
                        .title(exception.getResponse().getStatusInfo().getReasonPhrase())
                        .status(statusCode)
                        .detail("The request could not be processed.")
                        .code(code))
                .build();
    }

}
