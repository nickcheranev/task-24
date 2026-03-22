package ru.diasoft.ncheranev.otus.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.diasoft.ncheranev.otus.domain.Genre;
import ru.diasoft.ncheranev.otus.exception.NotFoundException;
import ru.diasoft.ncheranev.otus.repository.GenreRepository;
import ru.diasoft.ncheranev.otus.rest.dto.GenreDto;
import ru.diasoft.ncheranev.otus.util.MappingUtil;

import java.util.List;

/**
 * Реализация GenreService
 *
 * @see GenreService
 */
@Service
@RequiredArgsConstructor
public class GenreServiceImpl implements GenreService {
    private final GenreRepository genreRepository;
    private final MappingUtil mapper;

    @Override
    @Transactional(readOnly = true)
    public List<GenreDto> getAll() {
        return genreRepository.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    @Transactional
    public GenreDto create(GenreDto genreDto) {
        var genreEntity = new Genre().setName(genreDto.getName());
        return mapper.toDto(genreRepository.save(genreEntity));
    }

    @Override
    @Transactional
    public GenreDto update(Long id, GenreDto genreDto) {
        var foundGenre = genreRepository.findById(id).orElseThrow(() ->
                new NotFoundException("Не найден жанр с идентификатором " + id));
        foundGenre.setName(genreDto.getName());
        return mapper.toDto(genreRepository.save(foundGenre));
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        genreRepository.deleteById(id);
    }
}
