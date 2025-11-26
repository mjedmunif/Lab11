package org.example.lab11.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.lab11.API.ApiResponse;
import org.example.lab11.Model.User;
import org.example.lab11.Repository.UserRepository;
import org.example.lab11.Service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/user")
public class UserController {

    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllUsers(){
        return ResponseEntity.status(200).body(userService.getAllUsers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addNewUser(@RequestBody @Valid  User user , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        userService.addNewUser(user);
        return ResponseEntity.status(200).body(new ApiResponse("added user successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id , @RequestBody @Valid User user , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        boolean checked = userService.updateUser(id, user);
        if (checked){
            return ResponseEntity.status(200).body(new ApiResponse("updated user successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("user not found"));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id){
        boolean deleted = userService.deleteUser(id);
        if (deleted){
            return ResponseEntity.status(200).body(new ApiResponse("deleted successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("user not found"));
    }

    @GetMapping("/countUsers")
    public ResponseEntity<?> countOfUsers(){
        return ResponseEntity.status(200).body(userService.countOfUsers());
    }

    @GetMapping("/getEmailAndUsername")
    public ResponseEntity<?> getUsersOnlyEmailAndUsername(){
        return ResponseEntity.status(200).body(userService.getEmailAndUsernameUsers());
    }
}
