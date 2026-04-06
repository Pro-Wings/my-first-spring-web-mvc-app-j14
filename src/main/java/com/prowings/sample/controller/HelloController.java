package com.prowings.sample.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.prowings.sample.model.Student;

@Controller
public class HelloController {
	
	
//	@RequestMapping("/hello")
//	public String sayHello()
//	{
//		System.out.println(">> Request received from Dispatcher Servlet!!");
//		return "hello";
//	}

	@RequestMapping("/hello")
	public String greet(Model model)
	{
		System.out.println(">> Request received from Dispatcher Servlet!!");
		
		List<String> subs = List.of("Maths","Physics","Chemistry");
		
		Student student = new Student(10, "Ram", "Pune",subs);
		
		// Add data to model
        model.addAttribute("course", "Spring Framework");
        model.addAttribute("time", new java.util.Date());
        model.addAttribute("student", student);
		
		return "hello";
	}

}
