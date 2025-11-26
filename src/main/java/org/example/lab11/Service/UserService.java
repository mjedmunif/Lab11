package org.example.lab11.Service;


import lombok.RequiredArgsConstructor;
import org.example.lab11.Model.User;
import org.example.lab11.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public void addNewUser(User user){
        userRepository.save(user);
    }

    public boolean updateUser(Integer id, User user){
       User oldUser = userRepository.findUserById(id);
        if (oldUser == null){
            return false;
        }
        oldUser.setUsername(user.getUsername());
        oldUser.setPassword(user.getPassword());
        oldUser.setEmail(user.getEmail());
        oldUser.setRegistrationDate(user.getRegistrationDate());
        userRepository.save(oldUser);
        return true;
    }

    public boolean deleteUser(Integer id){
        User deleted = userRepository.findUserById(id);
        if (deleted == null){
            return false;
        }
        userRepository.delete(deleted);
        return true;
    }

    public Long countOfUsers(){
        return userRepository.countUsers();
    }

    public List<Object[]> getEmailAndUsernameUsers(){
        return userRepository.getUsersOnlyEmailAndPassword();
    }

}
