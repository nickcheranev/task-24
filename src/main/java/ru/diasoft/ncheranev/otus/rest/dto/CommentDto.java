package ru.diasoft.ncheranev.otus.rest.dto;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class CommentDto {
    /**
     * Идентификатор комментария
     */
    private Long id;
    /**
     * Название книги
     */
    private String bookTitle;
    /**
     * Текст комментария
     */
    private String text;
}
