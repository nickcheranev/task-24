package ru.diasoft.ncheranev.otus.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.test.context.jdbc.Sql;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest(showSql = false, includeFilters = @ComponentScan.Filter(
        type = FilterType.ASSIGNABLE_TYPE,
        classes = BookRepository.class))
@Sql(statements = {
        "insert into genres (id, name) values (10, 'genre')",
        "insert into authors (id, name) values (10, 'author')",
        "insert into books (id, title, genre_id) values (10, 'title', 10)",
        "insert into book_author (book_id, author_id) values (10, 10)"
        })
class BookRepositoryTest {
    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private TestEntityManager tem;

    @Test
    @DisplayName("должен найти книгу по названию")
    void shouldFindBookByTitle() {
        // when
        var actual = bookRepository.findByTitle("title");

        // then
        assertThat(actual).isPresent();
    }

    @Test
    @DisplayName("должен найти все книги заданного автора")
    void shouldGetBooksByAuthorName() {
        // when
        var actual = bookRepository.findByAuthorsName("author");

        // then
        assertThat(actual).hasSize(1);
    }

    @Test
    @DisplayName("должен найти все книги заданного жанра")
    void shouldGetBooksByGenreName() {
        // when
        var actual = bookRepository.findByGenreName("genre");

        // then
        assertThat(actual).hasSize(1);
    }

    @Test
    @DisplayName("должен проверить существование книги по названию и автору")
    void existsByTitleAndAuthor() {
        // when
        var actual = bookRepository.existsByTitleAndAuthorsName("title", "author");

        // then
        assertThat(actual).isTrue();
    }

    private static Stream<Arguments> shouldCheckExistsBookByTitleAndAuthorMethodSource() {
        return Stream.of(
                Arguments.of("title", "author", true),
                Arguments.of("title1", "author1", false)
        );
    }

    @ParameterizedTest
    @DisplayName("должен проверить наличие книги по названию и автору")
    @MethodSource("shouldCheckExistsBookByTitleAndAuthorMethodSource")
    void shouldCheckExistsBookByTitleAndAuthor(String title, String author, boolean expected) {
        // when
        var actual = bookRepository.existsByTitleAndAuthorsName(title, author);

        // then
        assertThat(actual).isEqualTo(expected);
    }
}