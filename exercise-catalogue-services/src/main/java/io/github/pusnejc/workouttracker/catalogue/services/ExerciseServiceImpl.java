package io.github.pusnejc.workouttracker.catalogue.services;

import java.util.UUID;

import io.github.pusnejc.workouttracker.catalogue.services.exceptions.ExerciseNotFoundException;
import io.github.pusnejc.workouttracker.catalogue.services.model.Exercise;
import io.github.pusnejc.workouttracker.catalogue.services.model.ExercisePage;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
class ExerciseServiceImpl implements ExerciseService {

    private final ExerciseDao exerciseDao;

    @Inject
    public ExerciseServiceImpl(ExerciseDao exerciseDao) {
        this.exerciseDao = exerciseDao;
    }

    @Override
    public Exercise getExercise(UUID id) {
        return exerciseDao.findById(id)
                .orElseThrow(() -> new ExerciseNotFoundException(id));
    }

    @Override
    public ExercisePage getExercises(String nameFilter, int limit, int offset) {
        return exerciseDao.findPage(nameFilter, limit, offset);
    }
}
