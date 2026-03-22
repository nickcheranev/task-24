package ru.diasoft.ncheranev.otus.rest.dto;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class AuthorDto {
    /**
     * Идентификатор автора
     */
    private Long id;
    /**
     * Имя автора
     */
    private String name;
}
