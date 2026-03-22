package ru.diasoft.ncheranev.otus.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.diasoft.ncheranev.otus.domain.Author;
import ru.diasoft.ncheranev.otus.repository.AuthorRepository;
import ru.diasoft.ncheranev.otus.rest.dto.AuthorDto;
import ru.diasoft.ncheranev.otus.util.MappingUtil;

import java.util.ArrayList;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("Класс AuthorServiceImpl")
class AuthorServiceImplTest {
    @Mock
    private AuthorRepository authorRepository;
    @Mock
    private MappingUtil mappingUtil;
    @InjectMocks
    private AuthorServiceImpl sut;

    @Test
    @DisplayName("должен получать всех авторов")
    void shouldGetAllAuthors() {
        // given
        var foundAuthors = new ArrayList<Author>();
        when(authorRepository.findAll()).thenReturn(foundAuthors);
        
        // when
        var actual = sut.getAll();

        // then
        assertThat(actual).isEqualTo(foundAuthors);
        verify(authorRepository).findAll();
    }

    @Test
    @DisplayName("должен создавать автора")
    void shouldCreateAuthor() {
        // given
        var author = new Author();
        var authorDto = new AuthorDto().setName("name");
        when(authorRepository.save(any())).thenReturn(author);
        when(mappingUtil.toDto(author)).thenReturn(authorDto);

        // when
        var actual = sut.create(authorDto);

        // then
        assertThat(actual).isEqualTo(authorDto);
        var authorCaptor = ArgumentCaptor.forClass(Author.class);
        verify(authorRepository).save(authorCaptor.capture());
        assertThat(authorCaptor.getValue().getName()).isEqualTo("name");

    }

    @Test
    @DisplayName("должен удалять автора по идентификатору")
    void shouldDeleteAuthorById() {
        // given
        var id = 1L;

        // when
        sut.deleteById(id);

        // then
        verify(authorRepository).deleteById(id);
    }
}