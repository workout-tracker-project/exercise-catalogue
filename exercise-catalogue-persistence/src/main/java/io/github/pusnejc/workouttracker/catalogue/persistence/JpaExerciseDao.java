package io.github.pusnejc.workouttracker.catalogue.persistence;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import io.github.pusnejc.workouttracker.catalogue.services.ExerciseDao;
import io.github.pusnejc.workouttracker.catalogue.services.model.Exercise;
import io.github.pusnejc.workouttracker.catalogue.services.model.ExercisePage;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class JpaExerciseDao implements ExerciseDao {

    private final ExerciseEntityRepository exerciseEntityRepository;

    @Inject
    public JpaExerciseDao(ExerciseEntityRepository exerciseEntityRepository) {
        this.exerciseEntityRepository = exerciseEntityRepository;
    }

    @Override
    public Optional<Exercise> findById(UUID id) {
        return exerciseEntityRepository.findByIdOptional(id).map(this::toDomain);
    }

    @Override
    public ExercisePage findPage(String nameFilter, int limit, int offset) {
        PanacheQuery<ExerciseEntity> query = exerciseEntityRepository.findByNameContaining(nameFilter);
        int lastIndex = (int) Math.min((long) offset + limit - 1, Integer.MAX_VALUE);
        List<ExerciseEntity> items = query.range(offset, lastIndex).list();
        long total = query.count();
        return new ExercisePage(items.stream().map(this::toDomain).toList(), limit, offset, (int) total);
    }

    private Exercise toDomain(ExerciseEntity exerciseEntity) {
        return new Exercise(exerciseEntity.getId(), exerciseEntity.getName());
    }
}
