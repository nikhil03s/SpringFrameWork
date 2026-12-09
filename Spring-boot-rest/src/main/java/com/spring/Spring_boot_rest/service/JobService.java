package com.spring.Spring_boot_rest.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.Spring_boot_rest.model.JobPosts;
import com.spring.Spring_boot_rest.repo.JobRepo;



@Service
public class JobService {

	@Autowired
	private JobRepo repo;
	public void addJob(JobPosts jobPost)
	{
		repo.save(jobPost);
	}
	
	public List<JobPosts> getAllJobs()
	{
		return repo.findAll();
	}

	public Optional<JobPosts> getJob(int postId) {
		// TODO Auto-generated method stub
		return repo.findById(postId);
	}

	public void updatejob(JobPosts jobPost) {
		// TODO Auto-generated method stub
		repo.save(jobPost);
	}

	public void deletejob(int id) {
		// TODO Auto-generated method stub
		repo.deleteById(id);
	}
	
	public void load()
	{
		List<JobPosts> jobs = new ArrayList<>(Arrays.asList(
			    new JobPosts(1, "Java Developer", "Need good experience in Core Java and JEE", 2,
			                Arrays.asList("Core Java", "J2EE", "Spring Boot", "Hibernate")),

			    new JobPosts(2, "Frontend Developer", "Experience in building web UI", 3,
			                Arrays.asList("HTML", "CSS", "JavaScript", "React")),

			    new JobPosts(3, "Data Scientist", "Python and ML experience required", 4,
			                Arrays.asList("Python", "Machine Learning", "TensorFlow"))
			));
		repo.saveAll(jobs);
	}
}
