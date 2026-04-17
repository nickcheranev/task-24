package ru.diasoft.ncheranev.otus.service;

import ru.diasoft.ncheranev.otus.rest.dto.BookDto;

import java.util.List;
import java.util.Optional;

/**
 * Сервис по работе с книгами
 */
public interface BookService {
    /**
     * Создать запись о книге
     *
     * @param bookDto данные книги, необходимые для создания
     * @return книга
     */
    BookDto create(BookDto bookDto);

    /**
     * Получить все книги
     *
     * @return список книг
     */
    List<BookDto> getAll();

    /**
     * Найти книгу по идентификатору
     *
     * @param id идентификатор книги
     * @return книга (Optional)
     */
    Optional<BookDto> findById(long id);

    /**
     * Найти книгу по наименованию
     *
     * @param title наименование книги
     * @return книга (Optional)
     */
    Optional<BookDto> findByTitle(String title);

    /**
     * Найти все книги автора
     *
     * @param authorName имя автора
     * @return список книг
     */
    List<BookDto> getByAuthorName(String authorName);

    /**
     * Найти все книги заданного жанра
     *
     * @param genreName название жанра
     * @return список книг
     */
    List<BookDto> getByGenreName(String genreName);

    /**
     * Удалить книгу по идентификатору
     *
     * @param id идентификатор книги
     */
    void deleteById(long id);

    /**
     * Обновить атрибуты книги
     *
     * @param id      идентификатор книги
     * @param bookDto данные обновляемой книги
     */
    BookDto update(Long id, BookDto bookDto);

    /**
     * Обновить наименование книги
     *
     * @param id   идентификатор книги
     * @param title наименование обновляемой книги
     */
    BookDto updateTitle(Long id, String title);
}
