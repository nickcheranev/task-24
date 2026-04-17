package ru.diasoft.ncheranev.otus.rest;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import ru.diasoft.ncheranev.otus.rest.dto.GenreDto;
import ru.diasoft.ncheranev.otus.service.GenreService;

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

@WebMvcTest(GenreController.class)
@DisplayName("класс GenreController")
class GenreControllerTest {
    @Autowired
    private MockMvc mvc;
    @Autowired
    private ObjectMapper mapper;
    @MockitoBean
    private GenreService genreService;

    @Test
    @DisplayName("должен вернуть все жанры")
    void shouldReturnAllGenres() throws Exception {
        var genres = List.of(new GenreDto().setId(1L).setName("name1"), new GenreDto().setId(1L).setName("name2"));
        given(genreService.getAll()).willReturn(genres);

        var expectedResult = new ArrayList<>(genres);

        mvc.perform(get("/genre"))
                .andExpect(status().isOk())
                .andExpect(content().json(mapper.writeValueAsString(expectedResult)));
    }

    @Test
    @DisplayName("должен создать и вернуть жанр")
    void shouldCreateGenre() throws Exception {
        var genreDto = new GenreDto().setName("name");
        var expectedDto = new GenreDto().setId(1L).setName("name");
        given(genreService.create(genreDto)).willReturn(expectedDto);

        mvc.perform(post("/genre")
                        .param("name", "name"))
                .andExpect(status().isOk())
                .andExpect(content().json(mapper.writeValueAsString(expectedDto)));
    }

    @Test
    @DisplayName("должен обновить и вернуть жанр")
    void shouldUpdateGenre() throws Exception {
        var genreDto = new GenreDto().setName("name");
        var expectedDto = new GenreDto().setId(1L).setName("name");
        given(genreService.update(1L, genreDto)).willReturn(expectedDto);

        mvc.perform(put("/genre/1")
                        .param("name", "name"))
                .andExpect(status().isOk())
                .andExpect(content().json(mapper.writeValueAsString(expectedDto)));
    }

    @Test
    @DisplayName("должен удалить жанр по идентификатору")
    void deleteGenreById() throws Exception {
        doNothing().when(genreService).deleteById(1L);

        mvc.perform(delete("/genre/1"))
                .andExpect(status().isOk());
    }
}