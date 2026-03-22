package ru.diasoft.ncheranev.otus.repository;

import ru.diasoft.ncheranev.otus.domain.Book;

import java.util.List;

/**
 * Репозитория с пользовательским методом findAll для BookRepository
 */
public interface CustomizedBookRepository {
    List<Book> findAll();
}
