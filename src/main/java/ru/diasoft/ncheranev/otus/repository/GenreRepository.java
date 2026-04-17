package ru.diasoft.ncheranev.otus.repository;

import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;
import ru.diasoft.ncheranev.otus.domain.Genre;

import java.util.Optional;

/**
 * Репозиторий жанров
 */
@RepositoryRestResource(path = "genre")
public interface GenreRepository extends ListCrudRepository<Genre, Long> {
    /**
     * Получить жанр по имени
     *
     * @param name наименование жанра
     * @return жанр (Optional)
     */
    @RestResource(path = "byName", rel = "byName")
    Optional<Genre> findByName(String name);
}
