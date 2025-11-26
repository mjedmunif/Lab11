package org.example.lab11.Repository;

import org.example.lab11.Model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment , Integer> {
    Comment findCommentById(Integer id);

    List<Comment> findCommentByCommentDateAfter(LocalDate commentDateAfter);

    @Query("select c from Comment c where c.content like ?1%")
    List<Comment> getCommentContaining(String content);

    List<Comment> findCommentByCommentDateBefore(LocalDate commentDateBefore);
}
