package ru.diasoft.ncheranev.otus.service;

import ru.diasoft.ncheranev.otus.rest.dto.CommentDto;

import java.util.List;

/**
 * Сервис для работы с комментариями к книгам
 */
public interface CommentService {
    /**
     * Сохранить комментарий к книге в базе данных
     *
     * @param comment комментарий к книге
     * @return добавленный комментарий к книге
     */
    CommentDto create(CommentDto comment);

    /**
     * Сохранить комментарий к книге в базе данных
     *
     * @param commentId идентификатор комментария
     * @param text  новое значение комментария к книге
     * @return обновленный комментарий к книге
     */
    CommentDto update(Long commentId, String text);

    /**
     * Получить комментарии к книге по названию книги
     *
     * @param title название книги
     * @return список комментариев
     */
    List<CommentDto> findByBookTitle(String title);

    /**
     * Удалить комментарий по id
     *
     * @param id id комментария
     */
    void deleteById(Long id);
}
