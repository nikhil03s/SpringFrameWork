package com.spring.Spring_boot_rest.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spring.Spring_boot_rest.model.User;
import java.util.List;


@Repository
public interface UserRepo extends JpaRepository<User, Integer>{
	User findByUsername(String username);
}
