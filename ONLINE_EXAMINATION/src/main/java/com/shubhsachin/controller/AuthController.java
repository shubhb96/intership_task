package com.shubhsachin.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shubhsachin.entity.User;
import com.shubhsachin.repository.UserRepository;

@RestController
@RequestMapping("/auth")
public class AuthController {
	 @Autowired private AuthenticationManager authManager;
	    @Autowired private JwtUtil jwtUtil;
	    @Autowired private UserRepository userRepo;

	    @PostMapping("/login")
	    public String login(@RequestBody AuthRequest req) {
	        authManager.authenticate(new UsernamePasswordAuthenticationToken(
	            req.getUsername(), req.getPassword()));

	        User user = userRepo.findByUsername(req.getUsername()).orElseThrow();
	        return jwtUtil.generateToken(user.getUsername());
	    }

}
