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
import ru.diasoft.ncheranev.otus.rest.dto.GenreDto;
import ru.diasoft.ncheranev.otus.service.GenreService;

import java.util.List;

@RestController
@RequestMapping("/genre")
@RequiredArgsConstructor
public class GenreController {
    private final GenreService genreService;

    /**
     * Получить список всех жанров
     */
    @GetMapping
    public List<GenreDto> allGenres() {
        return genreService.getAll();
    }

    /**
     * Добавить жанр в хранилище
     *
     * @param name Наименование жанра
     */
    @PostMapping
    public GenreDto createGenre(@RequestParam("name") String name) {
        return genreService.create(new GenreDto().setName(name));
    }

    /**
     * Обновить жанр в хранилище
     *
     * @param name Жанр
     */
    @PutMapping("/{id}")
    public GenreDto updateGenre(@PathVariable Long id, @RequestParam("name") String name) {
        return genreService.update(id, new GenreDto().setName(name));
    }

    /**
     * Удалить жанр из хранилища по id
     *
     * @param id идентификатор удаляемого жанра
     */
    @DeleteMapping("/{id}")
    public void deleteGenreById(@PathVariable("id") Long id) {
        genreService.deleteById(id);
    }
}
