package ru.diasoft.ncheranev.otus.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.test.context.jdbc.Sql;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest(showSql = false, includeFilters = @ComponentScan.Filter(
        type = FilterType.ASSIGNABLE_TYPE,
        classes = AuthorRepository.class))
@Sql(statements = {
        "insert into authors (id, name) values (10, 'author')"
})
class AuthorRepositoryTest {
    @Autowired
    private AuthorRepository authorRepository;
    @Autowired
    private TestEntityManager tem;

    @Test
    @DisplayName("должен найти автора по имени")
    void shouldFindAuthorByName() {
        // given
        var authorName = "author";

        // when
        var actual = authorRepository.findByName(authorName);

        // then
        assertThat(actual).isPresent();
    }
}