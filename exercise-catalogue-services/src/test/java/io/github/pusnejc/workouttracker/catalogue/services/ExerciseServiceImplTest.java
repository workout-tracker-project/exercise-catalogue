package io.github.pusnejc.workouttracker.catalogue.services;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import io.github.pusnejc.workouttracker.catalogue.services.exceptions.ExerciseNotFoundException;
import io.github.pusnejc.workouttracker.catalogue.services.model.Exercise;
import io.github.pusnejc.workouttracker.catalogue.services.model.ExercisePage;

@ExtendWith(MockitoExtension.class)
class ExerciseServiceImplTest {
    @Mock
    private ExerciseDao exerciseDao;
    @InjectMocks
    private ExerciseServiceImpl exerciseService;

    @Test
    void getExerciseReturnsTheExerciseFromStorage() {
        UUID id = UUID.randomUUID();
        Exercise exercise = new Exercise(id, "Barbell Row");

        when(exerciseDao.findById(id)).thenReturn(Optional.of(exercise));

        assertSame(exercise, exerciseService.getExercise(id));
    }

    @Test
    void getExerciseThrowsWhenTheExerciseDoesNotExist() {
        UUID id = UUID.randomUUID();

        when(exerciseDao.findById(id)).thenReturn(Optional.empty());

        assertThrows(ExerciseNotFoundException.class, () -> exerciseService.getExercise(id));
    }

    @Test
    void getExercisesReturnsThePageFromStorage() {
        ExercisePage page = new ExercisePage(List.of(
                new Exercise(UUID.randomUUID(), "Barbell Row"),
                new Exercise(UUID.randomUUID(), "Dumbbell Row")), 2, 1, 4);

        when(exerciseDao.findPage("row", 2, 1)).thenReturn(page);

        assertSame(page, exerciseService.getExercises("row", 2, 1));
    }
}
