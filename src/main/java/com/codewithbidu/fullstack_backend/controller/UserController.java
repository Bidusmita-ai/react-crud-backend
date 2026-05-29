package com.codewithbidu.fullstack_backend.controller;

import com.codewithbidu.fullstack_backend.exception.UsernotFoundException;
import com.codewithbidu.fullstack_backend.model.User;
import com.codewithbidu.fullstack_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.util.List;

@RestController
@CrossOrigin("http://localhost:3000")




public class UserController {

     @Autowired
    private UserRepository userRepository;

    @PostMapping("/User")
    User newUser(@RequestBody User newUser) {
        return userRepository.save(newUser);
    }

    @GetMapping("/users")
    List<User> getAllUsers(){
        return userRepository.findAll();
    }

    @GetMapping("/user/{id}")
    User getUserByID(@PathVariable  Long id){
        return userRepository.findById(id)
                .orElseThrow(()->new UsernotFoundException(id));

    }

    @PutMapping("/user/{id}")
User updateUser(@RequestBody User newuser, @PathVariable Long id) {
        return userRepository.findById(id)
                .map(user ->  {
                    user.setUsername(newuser.getUsername());
                    user.setUsername(newuser.getUsername());
                    user.setUsername(newuser.getUsername());
 return userRepository.save(user);
                }).orElseThrow(() -> new UsernotFoundException(id));
    }

    @DeleteMapping("/user/{id}")
    String deleteuser(@PathVariable Long id) {
        if (!userRepository.existsById(id)) {
            throw new UsernotFoundException(id);
        }
        userRepository.deleteById(id);
        return "user with id" + id + "has been deleted success,";
    }


}
