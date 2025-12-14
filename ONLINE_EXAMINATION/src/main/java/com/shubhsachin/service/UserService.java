package com.shubhsachin.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shubhsachin.entity.User;
import com.shubhsachin.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired private UserRepository userRepo;

    public User updateProfile(Long id, String fullName) {
        User user = userRepo.findById(id).orElseThrow();
        user.setFullName(fullName);
        return userRepo.save(user);
    }

    public User changePassword(Long id, String newPass) {
        User user = userRepo.findById(id).orElseThrow();
        user.setPassword(newPass);
        return userRepo.save(user);
    }

}
