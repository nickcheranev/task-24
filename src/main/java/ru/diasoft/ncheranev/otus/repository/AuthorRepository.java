package ru.diasoft.ncheranev.otus.repository;

import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;
import ru.diasoft.ncheranev.otus.domain.Author;

import java.util.Optional;

/**
 * Репозиторий авторов
 */
@RepositoryRestResource(path = "author")
public interface AuthorRepository extends ListCrudRepository<Author, Long> {
    /**
     * Получить автора по имени
     *
     * @param name имя автора
     * @return автор (Optional)
     */
    @RestResource(path = "byName", rel = "byName")
    Optional<Author> findByName(String name);
}
