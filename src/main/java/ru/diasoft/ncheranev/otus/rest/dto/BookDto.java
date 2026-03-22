package ru.diasoft.ncheranev.otus.rest.dto;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Set;

@Data
@Accessors(chain = true)
public class BookDto {
    /**
     * Идентификатор книги
     */
    private Long id;
    /**
     * Название книги
     */
    private String title;
    /**
     * Авторы
     */
    private Set<String> authors;
    /**
     * Жанр
     */
    private String genre;
}