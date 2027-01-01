package io.github.pusnejc.workouttracker.catalogue.services.model;

import java.util.List;

public record ExercisePage(
    List<Exercise> exercises,
    int limit,
    int offset,
    int total
) {
}
