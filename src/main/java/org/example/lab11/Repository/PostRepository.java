package org.example.lab11.Repository;

import org.example.lab11.Model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post , Integer> {

    Post findPostById(Integer id);

    List<Post> findPostByUserId(Integer userId);

    @Query("select p from Post p where p.publishDate between ?1 and ?2")
    List<Post> getAllPostBetweenTwoDate(LocalDate publishDate , LocalDate endDate);
}
