package com.nhamtheanh.ecom_project.controller;

import com.nhamtheanh.ecom_project.model.Users;
import com.nhamtheanh.ecom_project.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin
public class UserController {
    @Autowired
    UserService userService;

    @PostMapping("/api/auth/register")
    public Users Register(@RequestBody Users user) {
        return userService.Register(user);
    }

    @PostMapping("/api/auth/login")
    public String Login(@RequestBody Users user) {
        System.out.println(userService.verify(user));
        return userService.verify(user);
    }
}
