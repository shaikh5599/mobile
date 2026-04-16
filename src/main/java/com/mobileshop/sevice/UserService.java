package com.mobileshop.service;

import com.mobileshop.model.User;
import com.mobileshop.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // 👇 YEH HAI WO NAYA METHOD JISKI WAJAH SE ERROR AA RAHA THA 👇
    public void saveUser(User user) {
        userRepository.save(user);
    }
    
    // (Aapke purane methods jaise findByUsername waghera yahan niche ho sakte hain, unhe mat hatayega)
}
