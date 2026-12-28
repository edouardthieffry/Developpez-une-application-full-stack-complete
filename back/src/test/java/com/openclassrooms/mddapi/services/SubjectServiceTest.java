package com.openclassrooms.mddapi.services;

import com.openclassrooms.mddapi.dto.SubjectResponse;
import com.openclassrooms.mddapi.mappers.SubjectMapper;
import com.openclassrooms.mddapi.models.Subject;
import com.openclassrooms.mddapi.repository.SubjectRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Sort;

import java.util.List;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SubjectServiceTest {
    @Mock
    private SubjectRepository subjectRepository;

    @Mock
    private SubjectMapper subjectMapper;

    @InjectMocks
    private SubjectService subjectService;

    @Test
    void shouldReturnAllSubjectsSortedByName() {
        Subject firstSubject = Subject.builder().id(1).name("Bases de données").build();
        Subject secondSubject = Subject.builder().id(2).name("Développement front-end").build();
        SubjectResponse firstResponse = SubjectResponse.builder().id(1).name("Bases de données").build();
        SubjectResponse secondResponse = SubjectResponse.builder().id(2).name("Développement front-end").build();
        Sort sort = Sort.by("name").ascending();

        when(subjectRepository.findAll(sort)).thenReturn(List.of(firstSubject, secondSubject));
        when(subjectMapper.toDto(firstSubject)).thenReturn(firstResponse);
        when(subjectMapper.toDto(secondSubject)).thenReturn(secondResponse);

        List<SubjectResponse> actual = subjectService.getAllSubjects();

        Assertions.assertEquals(List.of(firstResponse, secondResponse), actual);
        verify(subjectRepository).findAll(sort);
        verify(subjectMapper).toDto(firstSubject);
        verify(subjectMapper).toDto(secondSubject);
    }

    @Test
    void shouldReturnEmptyListWhenNoSubjectsExist() {
        Sort sort = Sort.by("name").ascending();
        when(subjectRepository.findAll(sort)).thenReturn(List.of());

        List<SubjectResponse> actual = subjectService.getAllSubjects();

        Assertions.assertTrue(actual.isEmpty());
        verify(subjectRepository).findAll(sort);
    }
}
