package com.spring.Spring_boot_rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.spring.Spring_boot_rest.model.User;
import com.spring.Spring_boot_rest.service.CustomUserDetailService;
import com.spring.Spring_boot_rest.service.JWTService;

@RestController
public class UserController {

	@Autowired
	private CustomUserDetailService service;
	
	@Autowired
	private BCryptPasswordEncoder encoder;

	@Autowired
	private AuthenticationManager authenticationManager;
	
	@PostMapping("register")
	public User register(@RequestBody User user) {
		
		user.setPassword(encoder.encode(user.getPassword()));
		return service.register(user);
	}
	
	@PostMapping("login")
	public String login(@RequestBody User user)
	{
		Authentication authentication= authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
		
		if(authentication.isAuthenticated())
			return JWTService.genrateToken(user.getUsername());
		else
			return"failed";
	}
}
