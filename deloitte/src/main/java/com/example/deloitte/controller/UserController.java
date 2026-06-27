package com.example.deloitte.controller;


import com.example.deloitte.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired  // ask for object
    UserService userService;

    @PostMapping("/api/v1/signup")
    public String signUp() {
       return userService.signup();
    }
}
