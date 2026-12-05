package com.nikhil.spring_data_JPAEx.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.nikhil.spring_data_JPAEx.model.Student;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer> {

	
	//@Query("SELECT s FROM Student s WHERE s.name = :string")
	List<Student> findByName(String string);



}
