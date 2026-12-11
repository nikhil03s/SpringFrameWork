package com.springs.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.springs.model.CustomUserDetails;
import com.springs.model.User;
import com.springs.repo.UserRepo;

@Service
public class CustomUserDetailsService implements UserDetailsService{

	@Autowired
	private UserRepo repo;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		User user= repo.findByUsername(username);
		if(user==null) {
			System.out.println("not found");
			throw new UsernameNotFoundException("not Found");
		}
		return new CustomUserDetails(user);
	}

}
