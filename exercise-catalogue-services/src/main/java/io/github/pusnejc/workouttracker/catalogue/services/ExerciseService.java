package io.github.pusnejc.workouttracker.catalogue.services;

import java.util.UUID;

import io.github.pusnejc.workouttracker.catalogue.services.model.Exercise;
import io.github.pusnejc.workouttracker.catalogue.services.model.ExercisePage;

public interface ExerciseService {
    Exercise getExerciseById(UUID id);
    ExercisePage getExercises(String nameFilter, int limit, int offset);
}
