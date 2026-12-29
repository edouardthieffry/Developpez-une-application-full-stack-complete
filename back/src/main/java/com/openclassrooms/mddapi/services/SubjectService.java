package com.openclassrooms.mddapi.services;

import com.openclassrooms.mddapi.dto.SubjectResponse;
import com.openclassrooms.mddapi.exceptions.ResourceNotFoundException;
import com.openclassrooms.mddapi.mappers.SubjectMapper;
import com.openclassrooms.mddapi.models.Subject;
import com.openclassrooms.mddapi.models.User;
import com.openclassrooms.mddapi.repository.SubjectRepository;
import com.openclassrooms.mddapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SubjectService {
    private final SubjectRepository subjectRepository;
    private final SubjectMapper subjectMapper;
    private final UserRepository userRepository;
    private final UserService userService;


    /** Returns all subjects sorted by name. */
    public List<SubjectResponse> getAllSubjects() {
        return subjectRepository.findAll(Sort.by("name").ascending()).stream().map(subjectMapper::toDto).collect(Collectors.toList());
    }
    @Transactional
    public List<SubjectResponse> subscribe(Long userId, Long subjectId) {
        User user = userService.getAuthenticatedUser();
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Topic not found"));

        if (!user.getSubjects().contains(subject)) {
            user.getSubjects().add(subject);
            userRepository.save(user);
        }
        return subjectMapper.toSubscriptionDtoList(user);
    }

    @Transactional
    public List<SubjectResponse> unsubscribe(Long userId, Long subjectId) {
        User user = userService.getAuthenticatedUser();
        subjectRepository.findById(subjectId)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found: " + subjectId));

        boolean removed = user.getSubjects().removeIf(s -> s.getId().equals(subjectId));
        if(!removed) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Not subscribed to this subject");
        }

        userRepository.save(user);
        return subjectMapper.toSubscriptionDtoList(user);
    }
}
