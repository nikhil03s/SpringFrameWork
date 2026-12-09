package com.springs.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springs.model.Student;

import jakarta.servlet.http.HttpServletRequest;

@RestController

public class HomeController {

	@GetMapping("/csrf")
	public CsrfToken geToken(HttpServletRequest request)
	{
		return (CsrfToken) request.getAttribute("_csrf");
	}
	
	@GetMapping("/")
	public String Hello(HttpServletRequest request)
	{
		return "hello"+request.getSession().getId();
	}
	
	
	List<Student> students=new ArrayList<Student>(
			List.of(
				new Student(1,"Nikhil","Java"),
				new Student(2,"Harsh","Js")
					)
			);
	
	@GetMapping("/students")
	public List<Student> getStudents()
	{
		return students;
	}
	
	@PostMapping("/student")
	public void addStudent(@RequestBody Student student)
	{
		students.add(student);
	}
	
}
