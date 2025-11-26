package org.example.lab11.Service;


import lombok.RequiredArgsConstructor;
import org.example.lab11.Model.Category;
import org.example.lab11.Model.Post;
import org.example.lab11.Model.User;
import org.example.lab11.Repository.CategoryRepository;
import org.example.lab11.Repository.PostRepository;
import org.example.lab11.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public List<Post> getAllPosts(){
        return postRepository.findAll();
    }

    public Integer addNewPost(Post post){
        Category checkCategoryId = categoryRepository.findCategoryById(post.getCategoryId());
        if (checkCategoryId == null){
            return 1;
        }
        User checkUserId = userRepository.findUserById(post.getUserId());
        if (checkUserId == null){
            return 2;
        }
        postRepository.save(post);
        return 0;
    }

    public Integer updatePost(Integer id , Post post){
        Post oldPost = postRepository.findPostById(id);
        Category checkCategoryId = categoryRepository.findCategoryById(post.getCategoryId());
        if (checkCategoryId == null){
            return 1;
        }
        User checkUserId = userRepository.findUserById(post.getUserId());
        if (checkUserId == null){
            return 2;
        }
        if (oldPost == null){
            return 3;
        }
        oldPost.setCategoryId(post.getCategoryId());
        oldPost.setContent(post.getContent());
        oldPost.setPublishDate(post.getPublishDate());
        oldPost.setTitle(post.getTitle());
        oldPost.setUserId(post.getUserId());
        postRepository.save(oldPost);
        return 0;
    }

    public boolean deletePost(Integer id){
        Post deleted = postRepository.findPostById(id);

        if (deleted == null){
            return false;
        }
        postRepository.delete(deleted);
        return true;
    }

    public List<Post> getPostByUserId(Integer id){
        return postRepository.findPostByUserId(id);
    }

    public List<Post> getAllPostBetweenTwoDate(LocalDate startDate , LocalDate endDate){
        return postRepository.getAllPostBetweenTwoDate(startDate, endDate);
    }
}
