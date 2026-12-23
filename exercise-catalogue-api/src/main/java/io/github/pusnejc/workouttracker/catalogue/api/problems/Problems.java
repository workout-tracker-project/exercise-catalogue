package io.github.pusnejc.workouttracker.catalogue.api.problems;

import java.util.List;

import io.github.pusnejc.workouttracker.catalogue.api.model.Problem;
import io.github.pusnejc.workouttracker.catalogue.api.model.ProblemErrorsInner;
import jakarta.ws.rs.core.Response;

public final class Problems {
    private Problems() {
    }

    public static Response problem(int status, String title, String code, String detail) {
        return problem(status, title, code, detail, null);
    }

    public static Response problem(int status, String title, String code, String detail,
            List<ProblemErrorsInner> errors) {
        return Response.status(status)
                .type(ProblemMediaType.APPLICATION_PROBLEM_JSON)
                .entity(new Problem()
                        .type(Problem.TypeEnum.ABOUT_BLANK)
                        .title(title)
                        .status(status)
                        .detail(detail)
                        .code(code)
                        .errors(errors))
                .build();
    }

    public static Response invalidQueryParameters(String detail, List<ProblemErrorsInner> errors) {
        return problem(400, "Bad Request", "INVALID_QUERY_PARAMETERS", detail, errors);
    }

    public static Response resourceNotFound(String detail) {
        return problem(404, "Not Found", "RESOURCE_NOT_FOUND", detail);
    }
}