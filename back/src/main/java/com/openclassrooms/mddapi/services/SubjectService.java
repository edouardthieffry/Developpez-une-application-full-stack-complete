package com.openclassrooms.mddapi.services;

import com.openclassrooms.mddapi.dto.SubjectResponse;
import com.openclassrooms.mddapi.mappers.SubjectMapper;
import com.openclassrooms.mddapi.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SubjectService {
    private final SubjectRepository subjectRepository;
    private final SubjectMapper subjectMapper;

    public List<SubjectResponse> getAllSubjects() {
        return subjectRepository.findAll(Sort.by("name").ascending()).stream().map(subjectMapper::toDto).collect(Collectors.toList());
    }
}
