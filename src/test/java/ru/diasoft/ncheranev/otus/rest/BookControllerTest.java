package ru.diasoft.ncheranev.otus.rest;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import ru.diasoft.ncheranev.otus.rest.dto.BookDto;
import ru.diasoft.ncheranev.otus.service.BookService;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static org.mockito.Mockito.doNothing;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BookController.class)
@DisplayName("класс BookController")
class BookControllerTest {
    @Autowired
    private MockMvc mvc;
    @Autowired
    private ObjectMapper mapper;
    @MockitoBean
    private BookService bookService;

    @Test
    @DisplayName("должен вернуть все книги")
    void shouldReturnAllBooks() throws Exception {
        List<BookDto> books = List.of(new BookDto().setId(1L).setTitle("title1"), new BookDto().setId(1L).setTitle("title2"));
        given(bookService.getAll()).willReturn(books);

        List<BookDto> expectedResult = new ArrayList<>(books);

        mvc.perform(get("/book"))
                .andExpect(status().isOk())
                .andExpect(content().json(mapper.writeValueAsString(expectedResult)));
    }

    @Test
    @DisplayName("должен вернуть все книги заданного автора")
    void shouldReturnAllBooksByAuthor() throws Exception {
        List<BookDto> books = List.of(new BookDto().setId(1L).setTitle("title1").setAuthors(Set.of("author1")));
        given(bookService.getByAuthorName("author1")).willReturn(books);

        List<BookDto> expectedResult = new ArrayList<>(books);

        mvc.perform(get("/book/byAuthor").param("name", "author1"))
                .andExpect(status().isOk())
                .andExpect(content().json(mapper.writeValueAsString(expectedResult)));
    }

    @Test
    @DisplayName("должен вернуть все книги заданного жанра")
    void shouldReturnAllBooksByGenre() throws Exception {
        List<BookDto> books = List.of(new BookDto().setId(1L).setTitle("title1").setGenre("genre1"));
        given(bookService.getByGenreName("genre1")).willReturn(books);

        List<BookDto> expectedResult = new ArrayList<>(books);

        mvc.perform(get("/book/byGenre").param("name", "genre1"))
                .andExpect(status().isOk())
                .andExpect(content().json(mapper.writeValueAsString(expectedResult)));
    }

    @Test
    @DisplayName("должен создать и вернуть книгу")
    void shouldCreateBook() throws Exception {
        var bookDto = new BookDto().setTitle("title").setAuthors(Set.of("author")).setGenre("genre");
        var expectedBookDto = new BookDto().setId(1L).setTitle("title").setAuthors(Set.of("author")).setGenre("genre");
        given(bookService.create(bookDto)).willReturn(expectedBookDto);

        mvc.perform(post("/book")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(bookDto)))
                .andExpect(status().isOk())
                .andExpect(content().json(mapper.writeValueAsString(expectedBookDto)));
    }

    @Test
    @DisplayName("должен обновить и вернуть книгу")
    void shouldUpdateBook() throws Exception {
        var bookDto = new BookDto().setTitle("title").setAuthors(Set.of("author")).setGenre("genre");
        var expectedBookDto = new BookDto().setId(1L).setTitle("title1").setAuthors(Set.of("author1")).setGenre("genre1");
        given(bookService.update(1L, bookDto)).willReturn(expectedBookDto);

        mvc.perform(put("/book/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(bookDto)))
                .andExpect(status().isOk())
                .andExpect(content().json(mapper.writeValueAsString(expectedBookDto)));
    }

    @Test
    @DisplayName("должен обновить название книги и вернуть книгу")
    void shouldUpdateTitleById() throws Exception {
        var bookDto = new BookDto().setTitle("title").setAuthors(Set.of("author")).setGenre("genre");
        var expectedBookDto = new BookDto().setId(1L).setTitle("title2").setAuthors(Set.of("author")).setGenre("genre");
        given(bookService.updateTitle(1L, "title2")).willReturn(expectedBookDto);

        mvc.perform(patch("/book/1/title")
                        .param("title", "title2")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(bookDto)))
                .andExpect(status().isOk())
                .andExpect(content().json(mapper.writeValueAsString(expectedBookDto)));
    }

    @Test
    @DisplayName("должен удалить книгу по идентификатору")
    void shouldDeleteBookById() throws Exception {
        doNothing().when(bookService).deleteById(1L);

        mvc.perform(delete("/book/1"))
                .andExpect(status().isOk());
    }
}