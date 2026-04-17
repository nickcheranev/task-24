package ru.diasoft.ncheranev.otus.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.diasoft.ncheranev.otus.domain.Book;
import ru.diasoft.ncheranev.otus.domain.Comment;
import ru.diasoft.ncheranev.otus.exception.NotFoundException;
import ru.diasoft.ncheranev.otus.repository.BookRepository;
import ru.diasoft.ncheranev.otus.repository.CommentRepository;
import ru.diasoft.ncheranev.otus.rest.dto.CommentDto;
import ru.diasoft.ncheranev.otus.util.MappingUtil;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("Класс CommentServiceImpl")
class CommentServiceImplTest {
    @Mock
    private CommentRepository commentRepository;
    @Mock
    private BookRepository bookRepository;
    @Mock
    private MappingUtil mappingUtil;
    @InjectMocks
    private CommentServiceImpl sut;

    @Test
    @DisplayName("должен создать комментарий к книге")
    void shouldCreateCommentForBook() {
        // given
        var foundBook = new Book().setTitle("title");
        var commentDto = new CommentDto().setText("text").setBookTitle("title");
        when(bookRepository.findByTitle("title")).thenReturn(Optional.of(foundBook));
        var captorComment = ArgumentCaptor.forClass(Comment.class);
        var savedComment = new Comment().setId(1L).setText("text");
        var expected = new CommentDto().setId(1L).setText("text");
        when(commentRepository.save(captorComment.capture())).thenReturn(savedComment);
        when(mappingUtil.toDto(savedComment)).thenReturn(expected);

        // when
        var actual = sut.create(commentDto);

        // then
        assertThat(actual).isEqualTo(expected);
        var captorCommentValue = captorComment.getValue();
        assertThat(captorCommentValue.getText()).isEqualTo("text");
    }

    @Test
    @DisplayName("должен выбросить исключение при попытке создать комментарий к отсутствующей книге")
    void shouldThrowExceptionWithCreateCommentForAbsentBook() {
        // when
        assertThatThrownBy(() -> sut.create(new CommentDto().setText("text").setBookTitle("title")))
                .isInstanceOf(NotFoundException.class)
                .hasMessage("Книга не найдена: title");
    }

    @Test
    @DisplayName("должен обновить имеющийся комментарий к книге")
    void shouldUpdateComment() {
        // given
        final var UPDATE_COMMENT_TEXT = "update comment";
        var foundComment = new Comment().setText("old comment");
        when(commentRepository.findById(1L)).thenReturn(Optional.of(foundComment));
        var captorComment = ArgumentCaptor.forClass(Comment.class);
        var updateComment = new Comment().setId(1L).setText(UPDATE_COMMENT_TEXT);
        when(commentRepository.save(captorComment.capture())).thenReturn(updateComment);
        var expected = new CommentDto();
        when(mappingUtil.toDto(updateComment)).thenReturn(expected);

        // when
        var actual = sut.update(1L, UPDATE_COMMENT_TEXT);

        // then
        assertThat(actual).isEqualTo(expected);
        var captorCommentValue = captorComment.getValue();
        assertThat(captorCommentValue.getText()).isEqualTo(UPDATE_COMMENT_TEXT);
    }

    @Test
    @DisplayName("должен вернуть имеющиеся комментарии к книге")
    void shouldFindCommentsByBookTitle() {
        // given
        var foundBook = new Book().setId((1L));
        when(bookRepository.findByTitle("title")).thenReturn(Optional.of(foundBook));
        var foundComment = new Comment().setId(1L).setText("comment1");
        var foundComments = List.of(foundComment);
        when(commentRepository.findByBookId(1L)).thenReturn(foundComments);
        var expected = new CommentDto().setText("comment1");
        when(mappingUtil.toDto(foundComment)).thenReturn(expected);

        // when
        var actual = sut.findByBookTitle("title");

        // then
        assertThat(actual)
                .hasSize(1)
                .first()
                .extracting(CommentDto::getText).isEqualTo("comment1");
    }

    @Test
    @DisplayName("должен выбросить исключение при попытке вернуть комментарии к отсутствующей книге")
    void shouldThrowExceptionWithFindCommentsByAbsentBook() {
        // when
        assertThatThrownBy(() -> sut.findByBookTitle("title"))
                .isInstanceOf(NotFoundException.class)
                .hasMessage("Книга не найдена: title");
    }

    @Test
    @DisplayName("должен удалить комментарий к книге по идентификатору комментария")
    void shouldDeleteCommentById() {
        // when
        sut.deleteById(1L);

        // then
        verify(commentRepository).deleteById(1L);
    }
}