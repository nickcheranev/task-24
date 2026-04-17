package ru.diasoft.ncheranev.otus.service;

import ru.diasoft.ncheranev.otus.rest.dto.AuthorDto;

import java.util.List;

/**
 * Сервис для работы с авторами
 */
public interface AuthorService {
    /**
     * Получить всех авторов
     *
     * @return список авторов
     */
    List<AuthorDto> getAll();

    /**
     * Добавить автора
     *
     * @param author данные автора
     * @return созданный автор
     */
    AuthorDto create(AuthorDto author);

    /**
     * Обновить данные автора
     *
     * @param id     идентификатор обновляемого автора
     * @param author данные автора
     * @return обновленный автор
     */
    AuthorDto update(Long id, AuthorDto author);

    /**
     * Удалить автора по идентификатору
     *
     * @param id идентификатор автора
     */
    void deleteById(Long id);
}
