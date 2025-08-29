package com.example.apiAuthorization.service;


import com.example.apiAuthorization.model.User;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UserService {
    private Map<Long, User> userMap = new HashMap<>();
    private Long counter = 1L;

    // CREATE
    public User addUser(User user) {
        user.setId(counter++);
        userMap.put(user.getId(), user);
        return user;
    }

    // READ ALL
    public List<User> getAllUsers() {
        return new ArrayList<>(userMap.values());
    }

    // READ ONE
    public Optional<User> getUserById(Long id) {
        return Optional.ofNullable(userMap.get(id));
    }

    // UPDATE
    public Optional<User> updateUser(Long id, User user) {
        if (userMap.containsKey(id)) {
            user.setId(id);
            userMap.put(id, user);
            return Optional.of(user);
        }
        return Optional.empty();
    }

    // DELETE
    public boolean deleteUser(Long id) {
        return userMap.remove(id) != null;
    }
}

