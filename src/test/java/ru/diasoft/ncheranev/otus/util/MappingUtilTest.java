package ru.diasoft.ncheranev.otus.util;

import org.junit.jupiter.api.Test;
import ru.diasoft.ncheranev.otus.domain.Author;
import ru.diasoft.ncheranev.otus.domain.Book;
import ru.diasoft.ncheranev.otus.domain.Genre;
import ru.diasoft.ncheranev.otus.rest.dto.BookDto;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class MappingUtilTest {

    @Test
    void toDto() {
        // given
        var book = new Book()
                .setId(1L)
                .setTitle("title")
                .setGenre(new Genre().setName("genre"))
                .setAuthors(Set.of(new Author().setName("author")));
        var expected = new BookDto()
                .setId(1L)
                .setTitle("title")
                .setGenre("genre")
                .setAuthors(Set.of("author"))
                ;

        // when
        var actual = new MappingUtil().toDto(book);

        // then
        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void testToDto() {
    }

    @Test
    void testToDto1() {
    }

    @Test
    void testToDto2() {
    }
}