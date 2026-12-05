package com.nikhil.spring_data_JPAEx;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.nikhil.spring_data_JPAEx.model.Student;
import com.nikhil.spring_data_JPAEx.repo.StudentRepo;

@SpringBootApplication
public class SpringDataJpaExApplication {

	public static void main(String[] args) {
		ApplicationContext context =SpringApplication.run(SpringDataJpaExApplication.class, args);
		
		StudentRepo repo=context.getBean(StudentRepo.class);
		
		Student s1=context.getBean(Student.class);
		s1.setRollNo(101);
		s1.setName("Nikhil");
		s1.setMarks(100);
		
		repo.save(s1);
	}

}
