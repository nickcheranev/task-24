package ru.diasoft.ncheranev.otus.service;

import ru.diasoft.ncheranev.otus.rest.dto.GenreDto;

import java.util.List;

/**
 * Сервис для работы с жанрами
 */
public interface GenreService {
    /**
     * Получить список жанров
     *
     * @return список жанров
     */
    List<GenreDto> getAll();

    /**
     * Создать жанр
     *
     * @param genre данные жанра
     * @return созданный жанр
     */
    GenreDto create(GenreDto genre);

    /**
     * Обновить жанр
     *
     * @param id    идентификатор обновляемого жанра
     * @param genre данные жанра
     * @return обновленный жанр
     */
    GenreDto update(Long id, GenreDto genre);

    /**
     * Удалить жанр по идентификатору
     *
     * @param id идентификатор удаляемого жанра
     */
    void deleteById(Long id);
}
