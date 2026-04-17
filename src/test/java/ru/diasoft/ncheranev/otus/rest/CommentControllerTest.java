package ru.diasoft.ncheranev.otus.rest;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import ru.diasoft.ncheranev.otus.rest.dto.CommentDto;
import ru.diasoft.ncheranev.otus.service.CommentService;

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

@WebMvcTest(CommentController.class)
@DisplayName("класс CommentController")
class CommentControllerTest {
    @Autowired
    private MockMvc mvc;
    @Autowired
    private ObjectMapper mapper;
    @MockitoBean
    private CommentService commentService;

    @Test
    @DisplayName("должен вернуть все комментарии к книге")
    void shouldReturnAllByBookTitle() throws Exception {
        var comments = List.of(new CommentDto().setId(1L).setText("text1"));
        given(commentService.findByBookTitle("title")).willReturn(comments);

        var expectedResult = new ArrayList<>(comments);

        mvc.perform(get("/comment/byBook")
                        .param("title", "title"))
                .andExpect(status().isOk())
                .andExpect(content().json(mapper.writeValueAsString(expectedResult)));
    }

    @Test
    @DisplayName("должен создать и вернуть комментарий к книге")
    void shouldCreateComment() throws Exception {
        var commentDto = new CommentDto().setText("text");
        var expectedCommentDto = new CommentDto().setId(1L).setText("text");
        given(commentService.create(commentDto)).willReturn(expectedCommentDto);

        mvc.perform(post("/comment")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(commentDto)))
                .andExpect(status().isOk())
                .andExpect(content().json(mapper.writeValueAsString(expectedCommentDto)));

    }

    @Test
    @DisplayName("должен обновить и вернуть комментарий")
    void shouldUpdateComment() throws Exception {
        var expectedCommentDto = new CommentDto().setId(1L).setText("text");
        given(commentService.update(1L, "text")).willReturn(expectedCommentDto);

        mvc.perform(put("/comment/1")
                        .param("text", "text"))
                .andExpect(status().isOk())
                .andExpect(content().json(mapper.writeValueAsString(expectedCommentDto)));

    }

    @Test
    @DisplayName("должен удалить комментарий по идентификатору")
    void shouldDeleteCommentById() throws Exception {
        doNothing().when(commentService).deleteById(1L);

        mvc.perform(delete("/comment/1"))
                .andExpect(status().isOk());
    }
}