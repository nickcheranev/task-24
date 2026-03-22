package ru.diasoft.ncheranev.otus.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.diasoft.ncheranev.otus.domain.Book;

import java.util.List;

/**
 * Реализация репозитория с пользовательским методом findAll для BookRepository
 *
 * @see BookRepository
 */
@Component
@RequiredArgsConstructor
public class CustomizedBookRepositoryImpl implements CustomizedBookRepository {
    private final EntityManager em;

    /**
     * Запрос findAll, использующий book-genre-entity-graph для решения N+1 (join genre)
     * @return список книг
     */
    @Override
    public List<Book> findAll() {
        var entityGraph = em.getEntityGraph("book-genre-entity-graph");
        TypedQuery<Book> query = em.createQuery("select b from Book b left join fetch b.genre", Book.class);
        query.setHint("jakarta.persistence.fetchgraph", entityGraph);
        return query.getResultList();
    }
}
