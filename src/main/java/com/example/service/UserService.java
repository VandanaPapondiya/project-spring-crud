//service layer mai hmari application kaa business logic define hota hai.
// UserService class mein humne UserRepository ka use kiya hai
// jisse hum users ko add aur retrieve kar sakte hain.
// Service layer ke andar hum business logic ko implement karte hain
// jo data ko manipulate karta hai aur repository layer se interact karta hai.
//service layer directly db se interact nahi karta, balki repository layer ke through data ko manipulate karta hai.
package com.example.service;

import org.springframework.stereotype.Service;
import com.example.repository.UserRepository;

import java.util.List;

@Service
public class UserService {
    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void addUser(String name) {
        userRepository.save(name);
    }

    public List<String> getAllUsers() {
        return userRepository.findAll();
    }
}