package ru.diasoft.ncheranev.otus.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.diasoft.ncheranev.otus.domain.Author;
import ru.diasoft.ncheranev.otus.domain.Book;
import ru.diasoft.ncheranev.otus.domain.Genre;
import ru.diasoft.ncheranev.otus.exception.DuplicateException;
import ru.diasoft.ncheranev.otus.repository.AuthorRepository;
import ru.diasoft.ncheranev.otus.repository.BookRepository;
import ru.diasoft.ncheranev.otus.repository.GenreRepository;
import ru.diasoft.ncheranev.otus.rest.dto.BookDto;
import ru.diasoft.ncheranev.otus.util.MappingUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("Класс AuthorServiceImpl")
class BookServiceImplTest {
    @Mock
    private BookRepository bookRepository;
    @Mock
    private AuthorRepository authorRepository;
    @Mock
    private GenreRepository genreRepository;
    @Mock
    private MappingUtil mappingUtil;
    @InjectMocks
    private BookServiceImpl sut;

    @Test
    @DisplayName("должен получать все книги")
    void shouldGetAllBooks() {
        // given
        var foundBooks = new ArrayList<Book>();
        when(bookRepository.findAll()).thenReturn(foundBooks);

        // when
        var actual = sut.getAll();

        // then
        assertThat(actual).isEqualTo(foundBooks);
        verify(bookRepository).findAll();
    }

    @Test
    @DisplayName("должен создать книгу с автором и жанром")
    void shouldCreateBook() {
        // given
        var authorName = "author";
        var author = new Author().setName(authorName);
        var genreName = "genre";
        var genre = new Genre().setName(genreName);
        when(authorRepository.findByName("author")).thenReturn(Optional.of(author));
        when(genreRepository.findByName("genre")).thenReturn(Optional.of(genre));
        var captorBook = ArgumentCaptor.forClass(Book.class);
        var savedBook = new Book();
        when(bookRepository.save(captorBook.capture())).thenReturn(savedBook);
        var bookDto = new BookDto().setTitle("title").setAuthors(Set.of(authorName)).setGenre(genreName);
        when(mappingUtil.toDto(savedBook)).thenReturn(bookDto);

        // when
        var actual = sut.create(bookDto);

        // then
        assertThat(actual).isEqualTo(bookDto);
        var bookForSave = captorBook.getValue();
        assertThat(bookForSave.getTitle()).isEqualTo("title");
        assertThat(bookForSave.getGenre().getName()).isEqualTo("genre");
        assertThat(bookForSave.getAuthors().stream().findFirst().orElseThrow().getName()).isEqualTo("author");
    }

    @Test
    @DisplayName("должен обновить данные книги")
    void shouldUpdateBook() {
        // given
        var authorName = "author";
        var author = new Author().setName(authorName);
        var genreName = "genre";
        var genre = new Genre().setName(genreName);
        var foundBook = new Book()
                .setGenre(new Genre().setName("oldGenre"))
                .setAuthors(Set.of(new Author().setName("oldAuthor")))
                .setId(1L);
        when(bookRepository.findById(1L)).thenReturn(Optional.of(foundBook));
        when(authorRepository.findByName("author")).thenReturn(Optional.of(author));
        when(genreRepository.findByName("genre")).thenReturn(Optional.of(genre));
        var captorBook = ArgumentCaptor.forClass(Book.class);
        var savedBook = new Book();
        when(bookRepository.save(captorBook.capture())).thenReturn(savedBook);
        var bookDto = new BookDto();
        when(mappingUtil.toDto(savedBook)).thenReturn(bookDto);

        // when
        var actual = sut.update(1L, new BookDto().setTitle("title").setAuthors(Set.of(authorName)).setGenre(genreName));

        // then
        assertThat(actual).isEqualTo(bookDto);
        var bookForSave = captorBook.getValue();
        assertThat(bookForSave.getTitle()).isEqualTo("title");
        assertThat(bookForSave.getGenre().getName()).isEqualTo("genre");
        assertThat(bookForSave.getAuthors()).hasSize(1);
        assertThat(bookForSave.getAuthors().stream().findFirst().orElseThrow().getName()).isEqualTo("author");
    }

    @Test
    @DisplayName("должен выбросить исключение, если книга такого названия и автора уже присутствует")
    void shouldThrowExceptionWithExistsByTitleAndAuthorOnCreateBook() {
        // given
        var authorName = "author";
        var author = new Author().setName(authorName);
        var genreName = "genre";
        var genre = new Genre().setName(genreName);
        when(authorRepository.findByName("author")).thenReturn(Optional.of(author));
        when(genreRepository.findByName("genre")).thenReturn(Optional.of(genre));
        when(bookRepository.existsByTitleAndAuthorsName("title", authorName)).thenReturn(true);

        // when
        assertThatThrownBy(() -> sut.create(new BookDto().setTitle("title").setAuthors(Set.of(authorName)).setGenre(genreName)))
                .isInstanceOf(DuplicateException.class)
                .hasMessageStartingWith("Книга 'title' автора 'author' уже имеется");
    }

    @Test
    @DisplayName("должен найти книгу по идентификатору")
    void shouldFindBookById() {
        // given
        var id = 1L;
        var foundBook = new Book();
        var bookDto = new BookDto();
        when(bookRepository.findById(id)).thenReturn(Optional.of(foundBook));
        when(mappingUtil.toDto(foundBook)).thenReturn(bookDto);

        // when
        var actual = sut.findById(id);

        // then
        assertThat(actual).isEqualTo(Optional.of(bookDto));
        verify(bookRepository).findById(id);
    }

    @Test
    @DisplayName("должен найти книгу по наименованию")
    void shouldFindBookByTitle() {
        // given
        var title = "title";
        var foundBook = new Book();
        var bookDto = new BookDto();
        when(bookRepository.findByTitle(title)).thenReturn(Optional.of(foundBook));
        when(mappingUtil.toDto(foundBook)).thenReturn(bookDto);

        // when
        var actual = sut.findByTitle(title);

        // then
        assertThat(actual).isEqualTo(Optional.of(bookDto));
        verify(bookRepository).findByTitle(title);
    }

    @Test
    @DisplayName("должен найти книги заданного автора")
    void getByAuthorName() {
        // given
        var authorName = "author";
        var foundBook = new Book();
        var foundBooks = List.of(foundBook);
        var bookDto = new BookDto();
        when(bookRepository.findByAuthorsName(authorName)).thenReturn(foundBooks);
        when(mappingUtil.toDto(foundBook)).thenReturn(bookDto);

        // when
        var actual = sut.getByAuthorName(authorName);

        // then
        assertThat(actual).isEqualTo(List.of(bookDto));
        verify(bookRepository).findByAuthorsName(authorName);
    }

    @Test
    @DisplayName("должен найти книги заданного жанра")
    void getByGenreName() {
        // given
        var genreName = "genre";
        var foundBook = new Book();
        var foundBooks = List.of(foundBook);
        var bookDto = new BookDto();
        when(bookRepository.findByGenreName(genreName)).thenReturn(foundBooks);
        when(mappingUtil.toDto(foundBook)).thenReturn(bookDto);

        // when
        var actual = sut.getByGenreName(genreName);

        // then
        assertThat(actual).isEqualTo(List.of(bookDto));
        verify(bookRepository).findByGenreName(genreName);
    }

    @Test
    @DisplayName("должен удалить книгу по идентификатору")
    void deleteById() {
        // given
        var id = 1L;

        // when
        sut.deleteById(id);

        // then
        verify(bookRepository).deleteById(id);
    }
}