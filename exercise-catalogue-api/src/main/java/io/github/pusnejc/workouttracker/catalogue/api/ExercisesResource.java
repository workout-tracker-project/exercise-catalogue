package io.github.pusnejc.workouttracker.catalogue.api;

import java.util.List;
import java.util.UUID;

import io.github.pusnejc.workouttracker.catalogue.api.model.Exercise;
import io.github.pusnejc.workouttracker.catalogue.api.model.ExercisePage;
import io.github.pusnejc.workouttracker.catalogue.services.ExerciseService;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

@ApplicationScoped 
public class ExercisesResource implements ExercisesApi {

    private final ExerciseService exerciseService;

    @Inject 
    public ExercisesResource(ExerciseService exerciseService) {
        this.exerciseService = exerciseService;
    }

    @Override
    public Exercise getExercise(UUID catalogueExerciseId) {
        return toDto(exerciseService.getExerciseById(catalogueExerciseId));
    }

    @Override
    public ExercisePage getExercises(String name, Integer limit, Integer offset) {
        return toDto(exerciseService.getExercises(name, limit, offset));
    }

    private static Exercise toDto(io.github.pusnejc.workouttracker.catalogue.services.model.Exercise exercise) {
        return new Exercise()
            .id(exercise.id())
            .name(exercise.name());
    }

    private static ExercisePage toDto(io.github.pusnejc.workouttracker.catalogue.services.model.ExercisePage exercisePage) {
        List<Exercise> exercises = exercisePage.exercises().stream()
            .map(ExercisesResource::toDto)
            .toList();

        return new ExercisePage()
            .items(exercises)
            .limit(exercisePage.limit())
            .offset(exercisePage.offset())
            .total(exercisePage.total());
    }
}
