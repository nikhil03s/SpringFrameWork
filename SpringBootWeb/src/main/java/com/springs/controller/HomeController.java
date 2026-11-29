package com.springs.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.springs.model.Alien;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {

	@RequestMapping("/")
	public String home() {
		System.out.println("home method called");
		return "index";
	}
	
	//We used HttpServletReq and Session for sending the data to the viwe page
	
//	@RequestMapping("/add")
//	public String add(@RequestParam("num1") int num	,int num2, HttpSession session)
//	{
////		int a=Integer.parseInt(request.getParameter("num1"));
////		int b=Integer.parseInt(request.getParameter("num2"));
//		int c=num+num2;
//		System.out.println(c);
//		
//		session.setAttribute("res", c);
//		
//		return "result.jsp";
//	}
	
	//Here we used the model concept to send the data and used RequestParam to get the data from url
//	@RequestMapping("/add")
//	public String add(@RequestParam("num1") int num	,int num2,Model model)
//	{
////		int a=Integer.parseInt(request.getParameter("num1"));
////		int b=Integer.parseInt(request.getParameter("num2"));
//		int c=num+num2;
//		System.out.println(c);
//		
//		model.addAttribute("res", c);
//		
//		return "result";
//	}
	
	//Here we done with the ModelAndView Object here we can send data as well as View
	
	@RequestMapping("/add")
	public ModelAndView add(@RequestParam("num1") int num	,int num2,ModelAndView mv)
	{
//		int a=Integer.parseInt(request.getParameter("num1"));
//		int b=Integer.parseInt(request.getParameter("num2"));
		int c=num+num2;
		System.out.println(c);
		
		mv.addObject("res",c);
		mv.setViewName("result");
		
		return mv;
	}
	
	//This is normal way to get object and print  the object 
	
//	@RequestMapping("/addAlien")
//	public ModelAndView addAline(@RequestParam("aid") int aid	,@RequestParam("aname") String aname,ModelAndView mv)
//	{
//		Alien alien =new Alien();
//		alien.setAid(aid);
//		alien.setAname(aname);
//		
//		mv.addObject("alien",alien);
//		mv.setViewName("result");
//		
//		return mv;
//	}
	
	//this used modelAttribute where we dont need to send the data to view and dont need to set the data for sending it automatically create object and set the values and without modelattribute can be done when we use diffrenet name in view page then we use modelAttribute
	
	@RequestMapping("/addAlien")
	public String addAline(@ModelAttribute("aliena") Alien alien)
	{
		return "result";
	}
	
	//We use modelAttribute on the top of the method to assign value also
	@ModelAttribute("course")
	public String courseName()
	{
		return "java";
	}
	
}
