package io.github.pusnejc.workouttracker.catalogue.persistence;

import java.util.Locale;
import java.util.UUID;

import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ExerciseEntityRepository implements PanacheRepositoryBase<ExerciseEntity, UUID> {
    public PanacheQuery<ExerciseEntity> findByNameContaining(String nameFilter) {
        if (nameFilter == null) {
            return find("order by lower(name), id");
        }
        return find("lower(name) like ?1 order by lower(name), id", "%" + nameFilter.toLowerCase(Locale.ROOT) + "%");
    }
}
