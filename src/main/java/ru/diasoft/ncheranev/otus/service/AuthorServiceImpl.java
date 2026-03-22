package ru.diasoft.ncheranev.otus.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.diasoft.ncheranev.otus.exception.NotFoundException;
import ru.diasoft.ncheranev.otus.util.MappingUtil;
import ru.diasoft.ncheranev.otus.domain.Author;
import ru.diasoft.ncheranev.otus.repository.AuthorRepository;
import ru.diasoft.ncheranev.otus.rest.dto.AuthorDto;

import java.util.List;

/**
 * Реализация AuthorService
 *
 * @see AuthorService
 */
@Service
@RequiredArgsConstructor
public class AuthorServiceImpl implements AuthorService {
    private final AuthorRepository authorRepository;
    private final MappingUtil mapper;

    @Override
    @Transactional(readOnly = true)
    public List<AuthorDto> getAll() {
        return authorRepository.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    @Transactional
    public AuthorDto create(AuthorDto author) {
        var authorEntity = new Author().setName(author.getName());
        return mapper.toDto(authorRepository.save(authorEntity));
    }

    @Override
    @Transactional
    public AuthorDto update(Long id, AuthorDto author) {
        var foundAuthor = authorRepository.findById(id).orElseThrow(() ->
                new NotFoundException("Не найден автор с идентификатором " + id));
        return mapper.toDto(authorRepository.save(foundAuthor));
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        authorRepository.deleteById(id);
    }
}
