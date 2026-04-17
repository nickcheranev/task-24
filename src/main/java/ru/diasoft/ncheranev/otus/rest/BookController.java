package ru.diasoft.ncheranev.otus.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.diasoft.ncheranev.otus.rest.dto.BookDto;
import ru.diasoft.ncheranev.otus.service.BookService;

import java.util.List;

import static org.apache.commons.lang3.StringUtils.isBlank;

@RestController
@RequestMapping("/book")
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;

    /**
     * Получить все книги
     * @return список книг
     */
    @GetMapping
    public List<BookDto> allBooks() {
        return bookService.getAll();
    }

    /**
     * Получить список всех книг заданного автора
     */
    @GetMapping("/byAuthor")
    public List<BookDto> allBooksByAuthor(@RequestParam("name") String name) {
        return bookService.getByAuthorName(name);
    }

    /**
     * Получить список всех книг заданного жанра
     */
    @GetMapping("/byGenre")
    public List<BookDto> allBooksByGenre(@RequestParam("name") String name) {
        return bookService.getByGenreName(name);
    }

    /**
     * Добавить книгу в хранилище
     */
    @PostMapping
    public BookDto createBook(@RequestBody BookDto bookDto) {
        if (isBlank(bookDto.getTitle()) || CollectionUtils.isEmpty(bookDto.getAuthors()) || isBlank(bookDto.getGenre())) {
            throw new IllegalArgumentException("Должны быть заданы название книги, автор и жанр");
        }
        return bookService.create(bookDto);
    }

    /**
     * Изменить атрибуты книги в хранилище (название или жанр)
     */
    @PutMapping("/{id}")
    public BookDto updateBook(@PathVariable("id") Long id, @RequestBody BookDto book) {
        return bookService.update(id, book);
    }

    /**
     * Обновить название книги
     */
    @PatchMapping("/{id}/title")
    public BookDto updateTitleById(@PathVariable("id") Long id, @RequestParam String title) {
        return bookService.updateTitle(id, title);
    }

    /**
     * Удалить книгу из хранилища по id
     */
    @DeleteMapping("/{id}")
    public void deleteBookById(@PathVariable("id") Long id) {
        bookService.deleteById(id);
    }
}
