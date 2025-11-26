package org.example.lab11.Repository;

import org.example.lab11.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User , Integer> {
    User findUserById(Integer id);

    @Query("select count(u) from User u")
    long countUsers();

    @Query("select u.username , u.email from User u ")
    List<Object[]> getUsersOnlyEmailAndPassword();


}
