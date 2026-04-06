package com.prowings.sample.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.prowings.sample.model.Student;
import com.prowings.sample.service.StudentService;

@Controller
public class StudentController {
	
	@Autowired
	private StudentService service;
	
	
	@GetMapping("/search")
	public String searchPage() {
	    return "search";
	}
	
	
	@GetMapping("/home")
	public String homePage() {
		return "home";
	}
	@GetMapping("/list")
	public String listAllStudentsPage(Model model) {
		
		List<Student> stdList = service.getAll();
		
		System.out.println(stdList);
		
	    model.addAttribute("students", stdList);
		return "list";
	}

	@GetMapping("/update")
	public String updatePage() {
	    return "update";
	}

	@GetMapping("/getStudent")
	public String getStudent(@RequestParam("id") int id, Model model) {

	    Student student = service.getById(id);

	    System.out.println("Fetched Student : "+ student);
	    
	    model.addAttribute("student", student);

	    return "result";
	}
	
	@GetMapping("/edit")
	public String edit(@RequestParam int id, Model model) {
//	    model.addAttribute("student", dao.findById(id));
	    return "form"; // reuse form.jsp
	}
	
	
	// Show delete page
	@GetMapping("/deletePage")
	public String deletePage() {
	    return "delete";
	}

	@GetMapping("/register")
	public String registerPage() {
		return "index";
	}

	// Perform delete
	@PostMapping("/deleteStudent")
	public String deleteStudent(@RequestParam int id) {

//	    dao.delete(id);

	    return "redirect:/list";
	}
	@PostMapping("/registerStudent")
	public String registerNewStudent(@ModelAttribute("student") Student std)
	{
		System.out.println("Received Student from UI: " + std);
		
		//call to service
		service.save(std);
		
		return "result";
	}

	 @PostMapping("/submitForm")
	    public String handleForm(@ModelAttribute("student") Student student) {

	        System.out.println("Student Data: " + student);

	        return "result";
	    }
	
}
