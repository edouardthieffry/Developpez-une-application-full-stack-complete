package com.openclassrooms.mddapi.services;

import com.openclassrooms.mddapi.dto.SubjectResponse;
import com.openclassrooms.mddapi.exceptions.ResourceNotFoundException;
import com.openclassrooms.mddapi.mappers.SubjectMapper;
import com.openclassrooms.mddapi.models.Subject;
import com.openclassrooms.mddapi.models.User;
import com.openclassrooms.mddapi.repository.SubjectRepository;
import com.openclassrooms.mddapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SubscriptionService {

    private final UserRepository userRepository;
    private final UserService userService;
    private final SubjectRepository subjectRepository;
    private final SubjectMapper subjectMapper;

    /** Returns the subjects followed by the authenticated user. */
    public List<SubjectResponse> getSubscriptions() {
        User user = userService.getAuthenticatedUser();
        return subjectMapper.toSubscriptionDtoList(user);
    }

    /** Subscribes the authenticated user to a subject; repeating the operation is safe. */
    @Transactional
    public List<SubjectResponse> subscribe(Long subjectId) {
        User user = userService.getAuthenticatedUser();
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new ResourceNotFoundException("Sujet introuvable."));

        if (user.getSubjects().stream().noneMatch(existing -> existing.getId().equals(subjectId))) {
            user.getSubjects().add(subject);
            userRepository.save(user);
        }
        return subjectMapper.toSubscriptionDtoList(user);
    }

    /** Removes the authenticated user's subscription to a subject. */
    @Transactional
    public List<SubjectResponse> unsubscribe(Long subjectId) {
        User user = userService.getAuthenticatedUser();
        subjectRepository.findById(subjectId)
                .orElseThrow(() -> new ResourceNotFoundException("Sujet introuvable."));

        boolean removed = user.getSubjects().removeIf(subject -> subject.getId().equals(subjectId));
        if (!removed) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Vous n'êtes pas abonné à ce sujet.");
        }

        userRepository.save(user);
        return subjectMapper.toSubscriptionDtoList(user);
    }
}
