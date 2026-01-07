package com.firstapp.app.controller;

import org.springframework.web.bind.annotation.RestController;

import com.firstapp.app.service.UserLoginService;
import com.firstapp.app.service.UserService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

import com.firstapp.app.model.LoginUser;
import com.firstapp.app.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserService userService;

    @Autowired
    private UserLoginService userServiceLogin;

    @GetMapping("/")
    public List<User> getUsers() {

        return userService.getAll();
    }

    @PostMapping("/")
    public String postMethodName(@RequestBody User entity) {

        userService.save(entity);
        return "User saved with name: " + entity.getName();
    }

    @PostMapping("/login")
    public String loginUser(@RequestBody LoginUser entity) {
        return userServiceLogin.loginUser(entity.getEmail(), entity.getPassword());

    }

}
