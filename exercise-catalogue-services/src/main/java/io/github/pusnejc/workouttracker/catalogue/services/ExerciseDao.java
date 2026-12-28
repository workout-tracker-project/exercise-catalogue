package io.github.pusnejc.workouttracker.catalogue.services;

import java.util.Optional;
import java.util.UUID;

import io.github.pusnejc.workouttracker.catalogue.services.model.Exercise;
import io.github.pusnejc.workouttracker.catalogue.services.model.ExercisePage;

public interface ExerciseDao {
    Optional<Exercise> findById(UUID id);
    ExercisePage findPage(String nameFilter, int limit, int offset);
}
