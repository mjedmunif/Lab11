package org.example.lab11.Service;

import lombok.RequiredArgsConstructor;
import org.example.lab11.Model.Category;
import org.example.lab11.Model.Comment;
import org.example.lab11.Model.Post;
import org.example.lab11.Model.User;
import org.example.lab11.Repository.CommentRepository;
import org.example.lab11.Repository.PostRepository;
import org.example.lab11.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public List<Comment>  getAllComment(){
        return commentRepository.findAll();
    }

    public Integer addNewComment(Comment comment){
        Post postCheckId = postRepository.findPostById(comment.getPostId());
        if (postCheckId == null){
            return 1;
        }
        User checkUserId = userRepository.findUserById(comment.getUserId());
        if (checkUserId == null){
            return 2;
        }
        commentRepository.save(comment);
        return 0;
    }

    public Integer updateComment(Integer id , Comment comment){
        Post postCheckId = postRepository.findPostById(comment.getPostId());
        if (postCheckId == null){
            return 1;
        }
        User checkUserId = userRepository.findUserById(comment.getUserId());
        if (checkUserId == null){
            return 2;
        }
        Comment oldComment = commentRepository.findCommentById(id);
        if (oldComment == null){
            return 3;
        }
        oldComment.setCommentDate(comment.getCommentDate());
        oldComment.setContent(comment.getContent());
        oldComment.setPostId(comment.getPostId());
        oldComment.setUserId(comment.getUserId());
        commentRepository.save(oldComment);
        return 0;
    }

    public Boolean deleteComment(Integer id){
        Comment deleted = commentRepository.findCommentById(id);
        if (deleted == null){
            return false;
        }
        commentRepository.delete(deleted);
        return true;
    }

    public List<Comment> getCommentAfterDate(LocalDate date){
        return commentRepository.findCommentByCommentDateAfter(date);
    }

    public List<Comment> getCommentContaining(String content){
        return commentRepository.getCommentContaining(content);
    }

    public List<Comment> getCommentBeforeDate(LocalDate date){
        return commentRepository.findCommentByCommentDateBefore(date);
    }
}
