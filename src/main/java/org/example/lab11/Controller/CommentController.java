package org.example.lab11.Controller;

import jakarta.annotation.security.PermitAll;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.lab11.API.ApiResponse;
import org.example.lab11.Model.Comment;
import org.example.lab11.Service.CommentService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/comment")
public class CommentController {

    private final CommentService commentService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllComment(){
        return ResponseEntity.status(200).body(commentService.getAllComment());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addNewComment(@RequestBody @Valid Comment comment , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        int check = commentService.addNewComment(comment);
        if (check == 1){
            return ResponseEntity.status(404).body(new ApiResponse("post not found"));
        }
        if (check == 2){
            return ResponseEntity.status(404).body(new ApiResponse("user not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("added comment successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateComment(@PathVariable Integer id , @RequestBody @Valid Comment comment , Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        int check = commentService.updateComment(id, comment);
        if (check == 1){
            return ResponseEntity.status(404).body(new ApiResponse("post not found"));
        }
        if (check == 2){
            return ResponseEntity.status(404).body(new ApiResponse("user not found"));
        }
        if (check == 3){
            return ResponseEntity.status(404).body(new ApiResponse("invalid id comment"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("updated comment successfully"));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteComment(@PathVariable Integer id){
        boolean deleted = commentService.deleteComment(id);
        if (deleted){
            return ResponseEntity.status(200).body(new ApiResponse("deleted comment successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("invalid id comment"));
    }

    @GetMapping("/getCommentAfter/{date}")
    public ResponseEntity<?> getCommentAfterDate(@PathVariable LocalDate date){
        return ResponseEntity.status(200).body(commentService.getCommentAfterDate(date));
    }

    @GetMapping("/getCommentBefore{date}")
    public ResponseEntity<?> getCommentBeforeDate(@PathVariable LocalDate date){
        return ResponseEntity.status(200).body(commentService.getCommentBeforeDate(date));
    }

    @GetMapping("/getCommentLike")
    public ResponseEntity<?> getCommentContaining(@PathVariable String contain){
        return ResponseEntity.status(200).body(commentService.getCommentContaining(contain));
    }
}
