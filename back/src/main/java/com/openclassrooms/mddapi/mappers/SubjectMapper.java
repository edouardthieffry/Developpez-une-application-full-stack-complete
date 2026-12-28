package com.openclassrooms.mddapi.mappers;

import com.openclassrooms.mddapi.dto.SubjectResponse;
import com.openclassrooms.mddapi.models.Subject;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SubjectMapper {

    SubjectResponse toDto(Subject subject);

    List<SubjectResponse> toDtoList(List<Subject> subjects);
}