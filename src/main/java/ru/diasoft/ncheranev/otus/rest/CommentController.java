package ru.diasoft.ncheranev.otus.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.diasoft.ncheranev.otus.rest.dto.CommentDto;
import ru.diasoft.ncheranev.otus.service.CommentService;

import java.util.List;

@RestController
@RequestMapping("/comment")
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;

    /**
     * Получить комментарии к книге
     *
     * @param title название книги
     * @return список комментариев
     */
    @GetMapping("/byBook")
    public List<CommentDto> allByBookTitle(@RequestParam("title") String title) {
        return commentService.findByBookTitle(title);
    }

    /**
     * Добавить комментарий к книге
     *
     * @param commentDto комментарий
     * @return добавленный комментарий
     */
    @PostMapping
    public CommentDto create(@RequestBody CommentDto commentDto) {
        return commentService.create(commentDto);
    }

    /**
     * Изменить содержимое комментария книги
     *
     * @param id идентификатор комментария
     * @param text текст комментария
     */
    @PutMapping("/{id}")
    public CommentDto update(@PathVariable Long id, @RequestParam("text") String text) {
        return commentService.update(id, text);
    }

    /**
     * Удалить комментарий по идентификатору
     *
     * @param id идентификатор удаляемого комментария
     */
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable("id") Long id) {
        commentService.deleteById(id);
    }
}
