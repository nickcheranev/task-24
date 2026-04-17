package ru.diasoft.ncheranev.otus.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.diasoft.ncheranev.otus.domain.Comment;
import ru.diasoft.ncheranev.otus.exception.NotFoundException;
import ru.diasoft.ncheranev.otus.repository.BookRepository;
import ru.diasoft.ncheranev.otus.repository.CommentRepository;
import ru.diasoft.ncheranev.otus.rest.dto.CommentDto;
import ru.diasoft.ncheranev.otus.util.MappingUtil;

import java.util.List;

/**
 * Реализация CommentService
 *
 * @see CommentService
 */
@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {
    public static final String BOOK_NOT_FOUND_MESSAGE = "Книга не найдена: ";
    private final CommentRepository commentRepository;
    private final BookRepository bookRepository;
    private final MappingUtil mapper;

    @Override
    @Transactional
    public CommentDto create(CommentDto commentDto) {
        var optFoundBook = bookRepository.findByTitle(commentDto.getBookTitle());
        if (optFoundBook.isPresent()) {
            var foundBook = optFoundBook.get();
            var comment = new Comment().setText(commentDto.getText()).setBook(foundBook);
            return mapper.toDto(commentRepository.save(comment));
        } else {
            throw new NotFoundException(BOOK_NOT_FOUND_MESSAGE + commentDto.getBookTitle());
        }
    }

    @Override
    @Transactional
    public CommentDto update(Long commentId, String text) {
        var foundComment = commentRepository.findById(commentId);
        return mapper.toDto(commentRepository.save(foundComment.orElseThrow().setText(text)));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CommentDto> findByBookTitle(String title) {
        var foundBook = bookRepository.findByTitle(title);
        if (foundBook.isPresent()) {
            return commentRepository.findByBookId(foundBook.get().getId()).stream()
                    .map(mapper::toDto)
                    .toList();
        } else {
            throw new NotFoundException(BOOK_NOT_FOUND_MESSAGE + title);
        }
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        commentRepository.deleteById(id);
    }
}
