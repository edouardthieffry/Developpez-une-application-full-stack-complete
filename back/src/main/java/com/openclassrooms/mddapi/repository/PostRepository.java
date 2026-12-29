package com.openclassrooms.mddapi.repository;

import com.openclassrooms.mddapi.models.Post;
import com.openclassrooms.mddapi.models.Subject;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PostRepository extends JpaRepository<Post,Integer> {
    @Override
    @EntityGraph(attributePaths = {"author", "subject"})
    List<Post> findAll(Sort sort);

    @Override
    @EntityGraph(attributePaths = {"author", "subject"})
    Optional<Post> findById(Integer id);

    @EntityGraph(attributePaths = {"author", "subject"})
    List<Post> findBySubjectIn(List<Subject> subjects, Sort sort);
}
