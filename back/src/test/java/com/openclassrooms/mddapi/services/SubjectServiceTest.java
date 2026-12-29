package com.openclassrooms.mddapi.services;

import com.openclassrooms.mddapi.dto.SubjectResponse;
import com.openclassrooms.mddapi.mappers.SubjectMapper;
import com.openclassrooms.mddapi.models.Subject;
import com.openclassrooms.mddapi.models.User;
import com.openclassrooms.mddapi.repository.SubjectRepository;
import com.openclassrooms.mddapi.repository.UserRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SubjectServiceTest {
    @Mock
    private SubjectRepository subjectRepository;

    @Mock
    private SubjectMapper subjectMapper;

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserService userService;

    @InjectMocks
    private SubjectService subjectService;

    @Test
    void shouldReturnAllSubjectsSortedByName() {
        Subject firstSubject = Subject.builder().id(1L).name("Bases de données").build();
        Subject secondSubject = Subject.builder().id(2L).name("Développement front-end").build();
        SubjectResponse firstResponse = SubjectResponse.builder().id(1L).name("Bases de données").build();
        SubjectResponse secondResponse = SubjectResponse.builder().id(2L).name("Développement front-end").build();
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

    @Test
    void shouldSubscribeAuthenticatedUserToSubject() {
        User user = User.builder().id(7L).build();
        Subject subject = Subject.builder().id(3L).name("Java").build();
        SubjectResponse response = SubjectResponse.builder().id(3L).name("Java").build();

        when(userService.getAuthenticatedUser()).thenReturn(user);
        when(subjectRepository.findById(3L)).thenReturn(java.util.Optional.of(subject));
        when(subjectMapper.toSubscriptionDtoList(user)).thenReturn(List.of(response));

        List<SubjectResponse> actual = subjectService.subscribe(7L, 3L);

        Assertions.assertEquals(List.of(response), actual);
        Assertions.assertEquals(List.of(subject), user.getSubjects());
        verify(userRepository).save(user);
        verify(subjectMapper).toSubscriptionDtoList(user);
    }

    @Test
    void shouldNotSaveWhenUserIsAlreadySubscribed() {
        Subject subject = Subject.builder().id(3L).name("Java").build();
        User user = User.builder().id(7L).subjects(List.of(subject)).build();

        when(userService.getAuthenticatedUser()).thenReturn(user);
        when(subjectRepository.findById(3L)).thenReturn(java.util.Optional.of(subject));
        when(subjectMapper.toSubscriptionDtoList(user)).thenReturn(List.of());

        subjectService.subscribe(7L, 3L);

        verify(userRepository, never()).save(user);
    }

    @Test
    void shouldUnsubscribeAuthenticatedUserFromSubject() {
        Subject subject = Subject.builder().id(3L).name("Java").build();
        User user = User.builder().id(7L).subjects(new java.util.ArrayList<>(List.of(subject))).build();
        SubjectResponse response = SubjectResponse.builder().id(4L).name("Spring").build();

        when(userService.getAuthenticatedUser()).thenReturn(user);
        when(subjectRepository.findById(3L)).thenReturn(java.util.Optional.of(subject));
        when(subjectMapper.toSubscriptionDtoList(user)).thenReturn(List.of(response));

        List<SubjectResponse> actual = subjectService.unsubscribe(7L, 3L);

        Assertions.assertEquals(List.of(response), actual);
        Assertions.assertTrue(user.getSubjects().isEmpty());
        verify(userRepository).save(user);
        verify(subjectMapper).toSubscriptionDtoList(user);
    }

    @Test
    void shouldRejectUnsubscribeWhenUserIsNotSubscribed() {
        Subject subject = Subject.builder().id(3L).name("Java").build();
        User user = User.builder().id(7L).build();
        when(userService.getAuthenticatedUser()).thenReturn(user);
        when(subjectRepository.findById(3L)).thenReturn(java.util.Optional.of(subject));

        ResponseStatusException exception = Assertions.assertThrows(
                ResponseStatusException.class,
                () -> subjectService.unsubscribe(7L, 3L)
        );

        Assertions.assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
        verify(userRepository, never()).save(user);
    }
}
