package com.MyTask2.service;

import com.MyTask2.entity.User;
import com.MyTask2.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;


    // Method to save a new user
    public User saveUser(User user) {
        user.setId(null);  // Ensure the ID is null for new user creation
        return userRepository.save(user);
    }

    public User getUserByUsername(String name) {
        return userRepository.findByName(name);
    }

    public User getUserById(Integer id) {
        return userRepository.findById(id).orElse(null);
    }
}
