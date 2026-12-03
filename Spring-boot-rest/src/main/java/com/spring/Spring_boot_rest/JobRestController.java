package com.spring.Spring_boot_rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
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
}
