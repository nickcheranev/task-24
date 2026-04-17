package ru.diasoft.ncheranev.otus.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.test.annotation.Commit;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.transaction.TestTransaction;
import org.springframework.transaction.annotation.Transactional;
import ru.diasoft.ncheranev.otus.domain.Book;
import ru.diasoft.ncheranev.otus.domain.Comment;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest(showSql = false, includeFilters = @ComponentScan.Filter(
        type = FilterType.ASSIGNABLE_TYPE,
        classes = CommentRepository.class))
@Sql(statements = {
        "insert into genres (id, name) values (10, 'genre')",
        "insert into authors (id, name) values (10, 'author')",
        "insert into books (id, title, genre_id) values (10, 'title', 10)",
        "insert into book_author (book_id, author_id) values (10, 10)",
        "insert into comments (id, text, book_id) values (10, 'comment10', 10)"
})
class CommentRepositoryTest {
    @Autowired
    private CommentRepository commentRepository;
    @Autowired
    private TestEntityManager tem;

    @Test
    @DisplayName("должен получить комментарий по идентификатору")
    void shouldGetCommentById() {
        // given
        var expected = tem.find(Comment.class, 10L);

        // when
        var actual = commentRepository.findById(10L).orElseThrow();

        // then
        assertThat(actual).isEqualTo(expected);
    }

    @Test
    @DisplayName("должен добавить комментарий к книге")
    void shouldSaveCommentToBook() {
        Comment comment = new Comment();
        comment.setText("text");
        comment.setBook(tem.find(Book.class, 10L));

        var actual = commentRepository.save(comment);

        // then
        assertThat(actual).isEqualTo(tem.find(Comment.class, actual.getId()));
    }

    @Test
    @DisplayName("должен обновить комментарий к книге")
    void shouldUpdateCommentOfBook() {
        Comment comment = new Comment();
        comment.setId(10L);
        comment.setText("text");
        comment.setBook(tem.find(Book.class, 10L));

        var actual = commentRepository.save(comment);

        // then
        assertThat(actual).isEqualTo(tem.find(Comment.class, actual.getId()));
    }

    @Test
    @DisplayName("должен найти все комментарии к книге")
    void shouldFindByBookId() {
        // given
        var expected = tem.find(Comment.class, 10L);

        // when
        var actual = commentRepository.findByBookId(10L);

        // then
        assertThat(actual).isEqualTo(List.of(expected));
    }

    @Test
    @DisplayName("должен удалить комментарий по идентификатору")
    @Transactional
    @Commit
    @Sql(statements = {
            "insert into genres (id, name) values (10, 'genre')",
            "insert into books (id, title, genre_id) values (10, 'title', 10)",
            "insert into comments (id, text, book_id) values (11, 'comment11', 10)"})
    void deleteById() {
        // given
        var comments = tem.find(Comment.class, 11L);
        assertThat(comments).isNotNull();

        // when
        commentRepository.deleteById(11L);

        TestTransaction.end();
        TestTransaction.start();

        // then
        assertThat(tem.find(Comment.class, 11L)).isNull();
    }
}