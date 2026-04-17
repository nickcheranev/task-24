package ru.diasoft.ncheranev.otus.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.diasoft.ncheranev.otus.exception.DuplicateException;
import ru.diasoft.ncheranev.otus.exception.NotFoundException;
import ru.diasoft.ncheranev.otus.util.MappingUtil;
import ru.diasoft.ncheranev.otus.repository.AuthorRepository;
import ru.diasoft.ncheranev.otus.repository.BookRepository;
import ru.diasoft.ncheranev.otus.domain.Book;
import ru.diasoft.ncheranev.otus.repository.GenreRepository;
import ru.diasoft.ncheranev.otus.rest.dto.BookDto;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Реализация BookService
 *
 * @see BookService
 */
@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final GenreRepository genreRepository;
    private final MappingUtil mapper;

    @Override
    @Transactional(readOnly = true)
    public List<BookDto> getAll() {
        return bookRepository.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    @Transactional
    public BookDto create(BookDto bookDto) {
        var authors = bookDto.getAuthors().stream()
                .map(name -> authorRepository.findByName(name).orElseThrow(() -> new NotFoundException("Автор " + name+ " не найден")))
                .collect(Collectors.toSet());
        var genre = genreRepository.findByName(bookDto.getGenre()).orElseThrow();

        authors.forEach(author -> {
            if (bookRepository.existsByTitleAndAuthorsName(bookDto.getTitle(), author.getName())) {
                throw new DuplicateException("Книга '" + bookDto.getTitle() + "' автора '" + author.getName() + "' уже имеется");
            }
        });

        return mapper.toDto(bookRepository.save(new Book()
                .setTitle(bookDto.getTitle())
                .setAuthors(authors)
                .setGenre(genre)
                ));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<BookDto> findById(long id) {
        return bookRepository.findById(id).map(mapper::toDto);
    }

    @Override
    public Optional<BookDto> findByTitle(String title) {
        return bookRepository.findByTitle(title).map(mapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookDto> getByAuthorName(String authorName) {
        return bookRepository.findByAuthorsName(authorName).stream().map(mapper::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookDto> getByGenreName(String genreName) {
        return bookRepository.findByGenreName(genreName).stream().map(mapper::toDto).toList();
    }

    @Override
    @Transactional
    public void deleteById(long id) {
        bookRepository.deleteById(id);
    }

    @Override
    @Transactional
    public BookDto update(Long id, BookDto bookDto) {
        var book = bookRepository.findById(id).orElseThrow(() ->
                new NotFoundException("Книга с идентификатором " + id + " не найдена"));
        var genre = genreRepository.findByName(bookDto.getGenre()).orElseThrow(() ->
                new NotFoundException("Жанр '" + bookDto.getGenre() + "' не найден"));
        var authors = bookDto.getAuthors().stream().map(author -> authorRepository.findByName(author).orElseThrow(() ->
                        new NotFoundException("Жанр '" + bookDto.getGenre() + "' не найден")))
                .collect(Collectors.toSet());
        book.setTitle(bookDto.getTitle());
        book.setGenre(genre);
        book.setAuthors(authors);
        return mapper.toDto(bookRepository.save(book));
    }

    @Override
    @Transactional
    public BookDto updateTitle(Long id, String title) {
        var book = bookRepository.findById(id).orElseThrow(() ->
                new NotFoundException("Книга с идентификатором " + id + " не найдена"));
        book.setTitle(title);
        return mapper.toDto(bookRepository.save(book));
    }
}
