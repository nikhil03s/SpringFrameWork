package com.spring.Spring_boot_rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.spring.Spring_boot_rest.model.JobPost;
import com.spring.Spring_boot_rest.service.JobService;

@RestController
public class JobRestController {
	@Autowired
	JobService service;
	
	@GetMapping("jobposts")
	public List<JobPost> viewall() {
		return service.getAllJobs();
	}
	
	@GetMapping("job/{postId}")
	public JobPost viewJob(@PathVariable int postId) {
		return service.getJob(postId);
	}
//	
//	@PostMapping("addJob")
//	public void addjob(@RequestBody JobPost jobPost) {
//		service.addJob(jobPost);
//	}
	
	
//	@PostMapping("addJob")
//	public JobPost addjob(@RequestBody JobPost jobPost) {
//		service.addJob(jobPost);
//		return jobPost;
//	}
	@PostMapping("addJob")
	public JobPost addjob(@RequestBody JobPost jobPost) {
		service.addJob(jobPost);
		return service.getJob(jobPost.getPostId());
	}
	
	@PutMapping("update")
	public void updatejob(@RequestBody JobPost jobPost)
	{
		service.updatejob(jobPost);
	}
	
	@DeleteMapping("del/{id}")
	public void deletejob(@PathVariable int id)
	{
		service.deletejob(id);
	}
}
