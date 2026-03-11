package com.bank.banking_system.controller;

import com.bank.banking_system.dto.LoginRequest;
import com.bank.banking_system.dto.LoginResponse;
import com.bank.banking_system.dto.RegisterRequest;
import com.bank.banking_system.entity.User;
import com.bank.banking_system.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest request) {

        return userService.register(request);
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request){

        String token = userService.login(request);

        return new LoginResponse(token);
    }
}
