package ru.diasoft.ncheranev.otus.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.diasoft.ncheranev.otus.rest.dto.AuthorDto;
import ru.diasoft.ncheranev.otus.service.AuthorService;

import java.util.List;

@RestController
@RequestMapping("/author")
@RequiredArgsConstructor
public class AuthorController {
    private final AuthorService authorService;

    /**
     * Получить список всех авторов
     */
    @GetMapping
    public List<AuthorDto> allAuthors() {
        return authorService.getAll();
    }

    /**
     * Добавить автора в хранилище
     *
     * @param name Имя автора
     */
    @PostMapping
    public AuthorDto createAuthor(@RequestParam("name") String name) {
        return authorService.create(new AuthorDto().setName(name));
    }

    /**
     * Изменить атрибуты автора (имя) в хранилище
     *
     * @param name Имя автора
     */
    @PutMapping("/{id}")
    public AuthorDto updateAuthor(@PathVariable Long id, @RequestParam("name") String name) {
        return authorService.update(id, new AuthorDto().setName(name));
    }

    /**
     * Удалить автора из хранилища по id
     *
     * @param id идентификатор удаляемого автора
     */
    @DeleteMapping("/{id}")
    public void deleteAuthorById(@PathVariable("id") Long id) {
        authorService.deleteById(id);
    }
}
