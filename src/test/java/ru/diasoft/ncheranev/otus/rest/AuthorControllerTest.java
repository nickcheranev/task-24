package ru.diasoft.ncheranev.otus.rest;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import ru.diasoft.ncheranev.otus.rest.dto.AuthorDto;
import ru.diasoft.ncheranev.otus.service.AuthorService;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.doNothing;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AuthorController.class)
@DisplayName("класс AuthorController")
class AuthorControllerTest {
    @Autowired
    private MockMvc mvc;
    @Autowired
    private ObjectMapper mapper;
    @MockitoBean
    private AuthorService authorService;

    @Test
    @DisplayName("должен вернуть всех авторов")
    void shouldReturnAllAuthors() throws Exception {
        List<AuthorDto> authors = List.of(new AuthorDto().setId(1L).setName("name1"), new AuthorDto().setId(1L).setName("name2"));
        given(authorService.getAll()).willReturn(authors);

        var expectedResult = new ArrayList<>(authors);

        mvc.perform(get("/author"))
                .andExpect(status().isOk())
                .andExpect(content().json(mapper.writeValueAsString(expectedResult)));
    }

    @Test
    @DisplayName("должен создать и вернуть автора")
    void shouldCreateAuthor() throws Exception {
        var authorDto = new AuthorDto().setName("name");
        var expectedAuthorDto = new AuthorDto().setId(1L).setName("name");
        given(authorService.create(authorDto)).willReturn(expectedAuthorDto);

        mvc.perform(post("/author")
                        .param("name", "name"))
                .andExpect(status().isOk())
                .andExpect(content().json(mapper.writeValueAsString(expectedAuthorDto)));
    }

    @Test
    @DisplayName("должен обновить и вернуть автора")
    void shouldUpdateAuthor() throws Exception {
        var authorDto = new AuthorDto().setName("name");
        var expectedAuthorDto = new AuthorDto().setId(1L).setName("name");
        given(authorService.update(1L, authorDto)).willReturn(expectedAuthorDto);

        mvc.perform(put("/author/1")
                        .param("name", "name"))
                .andExpect(status().isOk())
                .andExpect(content().json(mapper.writeValueAsString(expectedAuthorDto)));
    }

    @Test
    @DisplayName("должен удалить автора по идентификатору")
    void shouldDeleteAuthorById() throws Exception {
        doNothing().when(authorService).deleteById(1L);

        mvc.perform(delete("/author/1"))
                .andExpect(status().isOk());
    }
}