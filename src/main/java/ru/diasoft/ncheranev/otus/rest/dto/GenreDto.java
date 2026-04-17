package ru.diasoft.ncheranev.otus.rest.dto;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class GenreDto {
    /**
     * Идентификатор жанра
     */
    private Long id;
    /**
     * Название жанра
     */
    private String name;
}
