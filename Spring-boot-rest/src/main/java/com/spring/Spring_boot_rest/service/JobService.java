package com.spring.Spring_boot_rest.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.Spring_boot_rest.model.JobPost;
import com.spring.Spring_boot_rest.repo.JobRepo;



@Service
public class JobService {

	@Autowired
	private JobRepo repo;
	public void addJob(JobPost jobPost)
	{
		repo.addJob(jobPost);
	}
	
	public List<JobPost> getAllJobs()
	{
		return repo.getAllJobs();
	}

	public JobPost getJob(int postId) {
		// TODO Auto-generated method stub
		return repo.getJob(postId);
	}

	public void updatejob(JobPost jobPost) {
		// TODO Auto-generated method stub
		repo.update(jobPost);
	}

	public void deletejob(int id) {
		// TODO Auto-generated method stub
		repo.delete(id);
	}
}
