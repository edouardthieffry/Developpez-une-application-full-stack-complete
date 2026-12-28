package com.openclassrooms.mddapi.services;

import com.openclassrooms.mddapi.dto.SubjectResponse;
import com.openclassrooms.mddapi.models.Subject;
import com.openclassrooms.mddapi.models.User;
import com.openclassrooms.mddapi.mappers.SubjectMapper;
import com.openclassrooms.mddapi.repository.SubjectRepository;
import com.openclassrooms.mddapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import com.openclassrooms.mddapi.exceptions.ResourceNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SubscriptionService {

    private final UserRepository userRepository;
    private final UserService userService;
    private final SubjectRepository subjectRepository;
    private final SubjectMapper subjectMapper;

    public List<SubjectResponse> getSubscriptions(Long userId) {
        User user = userService.getAuthenticatedUser();
        return null;
    }

}