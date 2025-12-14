package com.shubhsachin.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.shubhsachin.entity.User;
import com.shubhsachin.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {
	@Autowired private UserService userService;

    @PutMapping("/updateProfile")
    public User updateProfile(@RequestParam Long id, @RequestParam String fullName) {
        return userService.updateProfile(id, fullName);
    }

    @PutMapping("/changePass")
    public User changePass(@RequestParam Long id, @RequestParam String newPass) {
        return userService.changePassword(id, newPass);
    }

}
