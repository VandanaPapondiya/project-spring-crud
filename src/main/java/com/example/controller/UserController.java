//Ye application ka entry point hota hai jo interact krta hai service layer se.
// UserController class mein humne UserService ka use kiya hai jisse hum
// users ko create aur list kar sakte hain. Ye controller layer ke
// andar aata hai jo user requests ko handle karta hai aur service
// layer se data ko manipulate karta hai.
package com.example.controller;

import org.springframework.stereotype.Controller;
import com.example.service.UserService;

import java.util.List;

@Controller
public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    public void createUser(String name) {
        userService.addUser(name);
        System.out.println("User added: " + name);
    }

    public void listUsers() {
        List<String> users = userService.getAllUsers();
        System.out.println("All Users: " + users);
    }
}