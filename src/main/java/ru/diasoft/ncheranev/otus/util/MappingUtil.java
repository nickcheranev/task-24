package ru.diasoft.ncheranev.otus.util;

import org.springframework.stereotype.Component;
import ru.diasoft.ncheranev.otus.domain.Author;
import ru.diasoft.ncheranev.otus.domain.Book;
import ru.diasoft.ncheranev.otus.domain.Comment;
import ru.diasoft.ncheranev.otus.domain.Genre;
import ru.diasoft.ncheranev.otus.rest.dto.AuthorDto;
import ru.diasoft.ncheranev.otus.rest.dto.BookDto;
import ru.diasoft.ncheranev.otus.rest.dto.CommentDto;
import ru.diasoft.ncheranev.otus.rest.dto.GenreDto;

import java.util.stream.Collectors;

import static java.util.Objects.requireNonNullElse;

@Component
public class MappingUtil {
    public BookDto toDto(Book book) {
        return new BookDto()
                .setId(book.getId())
                .setTitle(book.getTitle())
                .setGenre(requireNonNullElse(book.getGenre(), new Genre()).getName())
                .setAuthors(book.getAuthors().stream().map(Author::getName).collect(Collectors.toSet()))
                ;
    }

    public AuthorDto toDto(Author author) {
        return new AuthorDto()
                .setId(author.getId())
                .setName(author.getName());
    }

    public GenreDto toDto(Genre genre) {
        return new GenreDto()
                .setId(genre.getId())
                .setName(genre.getName());
    }

    public CommentDto toDto(Comment comment) {
        return new CommentDto()
                .setId(comment.getId())
                .setText(comment.getText());
    }
}
