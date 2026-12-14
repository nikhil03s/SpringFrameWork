package com.spring.Spring_boot_rest.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.spring.Spring_boot_rest.model.User;
import com.spring.Spring_boot_rest.model.UserDetailsImp;
import com.spring.Spring_boot_rest.repo.UserRepo;

@Service
public class CustomUserDetailService implements UserDetailsService{

	@Autowired
	private UserRepo repo;
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		User user =repo.findByUsername(username);
		if(user==null)
			throw new UsernameNotFoundException("User not Found");
		return new UserDetailsImp(user);
	}
	public User register(User user) {
		// TODO Auto-generated method stub
		return repo.save(user);
		
	}

}
