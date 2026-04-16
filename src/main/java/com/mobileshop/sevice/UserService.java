package com.mobileshop.sevice;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mobileshop.model.User;
import com.mobileshop.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

	@Autowired // 👉 Yahan @Autowired lagaya
    private UserRepository userRepository;

    /**
     * Handles user registration and sets default user roles.
     */
    public void registerUser(User user) {
        // In a production environment, you would encode the password here (e.g., using BCryptPasswordEncoder)
        if (user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("USER"); // Default role for new signups
        }
        userRepository.save(user);
    }

    /**
     * Finds a user by their exact username.
     */
    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    /**
     * Authenticates a user based on plain-text password comparison.
     */
    public boolean authenticate(String username, String password) {
        User user = userRepository.findByUsername(username);
        return user != null && user.getPassword().equals(password);
    }
}