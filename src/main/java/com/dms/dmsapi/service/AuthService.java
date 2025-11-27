package com.dms.dmsapi.service;

import com.dms.dmsapi.entity.User;
import com.dms.dmsapi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    public User login(String username, String password) {
        Optional<User> userOpt = userRepository.findByUsername(username);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            // In a real app, use BCrypt. For now, simple string comparison as per plan (or
            // simple hash)
            // Assuming plain text for MVP speed as requested, or simple check.
            if (user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }
}
