package com.springs.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.springs.model.User;
import com.springs.repo.UserRepo;

@Service
public class UserService {
		
	@Autowired
	private UserRepo repo;
	@Autowired
	private BCryptPasswordEncoder encoder;
	
	public User addUser(User user) {
		// TODO Auto-generated method stub
		user.setPassword(encoder.encode(user.getPassword()));
		return repo.save(user);
	}
	
	
}
