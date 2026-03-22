package ru.diasoft.ncheranev.otus.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.diasoft.ncheranev.otus.domain.Genre;
import ru.diasoft.ncheranev.otus.repository.GenreRepository;
import ru.diasoft.ncheranev.otus.rest.dto.GenreDto;
import ru.diasoft.ncheranev.otus.util.MappingUtil;

import java.util.ArrayList;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("Класс GenreServiceImpl")
class GenreServiceImplTest {
    @Mock
    private GenreRepository genreRepository;
    @Mock
    private MappingUtil mappingUtil;
    @InjectMocks
    private GenreServiceImpl sut;

    @Test
    @DisplayName("должен получать все жанры")
    void shouldGetAllGenres() {
        // given
        var foundGenres = new ArrayList<Genre>();
        when(genreRepository.findAll()).thenReturn(foundGenres);
        
        // when
        var actual = sut.getAll();

        // then
        assertThat(actual).isEqualTo(foundGenres);
        verify(genreRepository).findAll();
    }

    @Test
    @DisplayName("должен создавать жанр")
    void shouldCreateGenre() {
        // given
        var genre = new Genre();
        var genreDto = new GenreDto().setName("name");
        when(genreRepository.save(any())).thenReturn(genre);
        when(mappingUtil.toDto(genre)).thenReturn(genreDto);

        // when
        var actual = sut.create(genreDto);

        // then
        assertThat(actual).isEqualTo(genreDto);
        var genreCaptor = ArgumentCaptor.forClass(Genre.class);
        verify(genreRepository).save(genreCaptor.capture());
        assertThat(genreCaptor.getValue().getName()).isEqualTo("name");
    }

    @Test
    @DisplayName("должен удалять жанр по идентификатору")
    void shouldDeleteGenreById() {
        // given
        var id = 1L;

        // when
        sut.deleteById(id);

        // then
        verify(genreRepository).deleteById(id);
    }
}