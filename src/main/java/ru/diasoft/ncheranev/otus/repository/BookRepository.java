package ru.diasoft.ncheranev.otus.repository;

import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;
import ru.diasoft.ncheranev.otus.domain.Book;

import java.util.List;
import java.util.Optional;

/**
 * Репозиторий книг
 *
 * @see Book
 */
@RepositoryRestResource(path = "book")
public interface BookRepository extends ListCrudRepository<Book, Long>, CustomizedBookRepository {
    /**
     * Найти книгу по названию
     *
     * @param title название искомой книги
     * @return книга (Optional)
     */
    @RestResource(path = "byTitle", rel = "byTitle")
    Optional<Book> findByTitle(String title);

    /**
     * Получить список книг автора
     *
     * @param name ФИО автора
     * @return список книг
     */
    @RestResource(path = "byAuthor", rel = "byAuthor")
    List<Book> findByAuthorsName(String name);

    /**
     * Получить список книг заданного жанра
     *
     * @param genreName жанр
     * @return список книг
     */
    @RestResource(path = "byGenre", rel = "byGenre")
    List<Book> findByGenreName(String genreName);

    boolean existsByTitleAndAuthorsName(String title, String name);
}
