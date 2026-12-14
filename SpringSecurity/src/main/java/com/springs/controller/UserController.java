package com.springs.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.springs.model.User;
import com.springs.service.UserService;

@RestController
public class UserController {
	
	@Autowired
	private UserService service;
	
	private BCryptPasswordEncoder encoder;
	
	@PostMapping("/register")
	public User register(@RequestBody User user)
	{
		user.setPassword(encoder.encode(user.getPassword()));
		return service.addUser(user);
	}
}
