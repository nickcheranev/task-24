package ru.diasoft.ncheranev.otus.repository;

import org.springframework.data.repository.ListCrudRepository;
import ru.diasoft.ncheranev.otus.domain.Comment;

import java.util.List;

/**
 * Репозиторий комментариев к книге
 */
public interface CommentRepository extends ListCrudRepository<Comment, Long> {
    /**
     * Получить комментарии к книге по id книги
     *
     * @param bookId идентификатор книги
     * @return список комментариев
     */
    List<Comment> findByBookId(Long bookId);
}
