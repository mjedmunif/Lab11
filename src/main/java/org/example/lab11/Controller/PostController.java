package org.example.lab11.Controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.lab11.API.ApiResponse;
import org.example.lab11.Model.Post;
import org.example.lab11.Service.PostService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/post")
public class PostController {

    private final PostService postService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllPosts(){
        return ResponseEntity.status(200).body(postService.getAllPosts());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addNewPost(@RequestBody @Valid Post post , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        int check = postService.addNewPost(post);
        if (check == 1){
            return ResponseEntity.status(404).body(new ApiResponse("category id not found"));
        }
        if (check == 2){
            return ResponseEntity.status(404).body(new ApiResponse("user id not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("added post successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updatePost(@PathVariable Integer id , @RequestBody @Valid Post post , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        int check = postService.updatePost(id , post);
        if (check == 1){
            return ResponseEntity.status(404).body(new ApiResponse("category id not found"));
        }
        if (check == 2){
            return ResponseEntity.status(404).body(new ApiResponse("user id not found"));
        }
        if (check == 3){
            return ResponseEntity.status(404).body(new ApiResponse("post not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("updated post successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deletePost(@PathVariable Integer id){
        boolean deleted = postService.deletePost(id);
        if (deleted){
            return ResponseEntity.status(200).body(new ApiResponse("deleted post successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("post not found"));
    }

    @GetMapping("/getPostByUserId/{id}")
    public ResponseEntity<?> getAllPostByUserId(@PathVariable Integer id){
        return ResponseEntity.status(200).body(postService.getPostByUserId(id));
    }

    @GetMapping("/getPostBetweenTwoDate/{startDate}/{endDate}")
    public ResponseEntity<?> getPostBetweenTwoDate(@PathVariable LocalDate startDate , @PathVariable LocalDate endDate){
        return ResponseEntity.status(200).body(postService.getAllPostBetweenTwoDate(startDate, endDate));
    }


}
