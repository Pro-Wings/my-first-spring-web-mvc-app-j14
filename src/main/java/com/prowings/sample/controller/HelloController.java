package com.prowings.sample.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HelloController {
	
	
	@RequestMapping("/hello")
	public String sayHello()
	{
		System.out.println(">> Request received from Dispatcher Servlet!!");
		return "hello";
	}

}
