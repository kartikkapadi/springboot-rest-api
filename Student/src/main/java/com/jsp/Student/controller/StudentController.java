package com.jsp.Student.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.jsp.Student.config.Student;

@Controller
public class StudentController {
	
	@GetMapping("/dis")
	public String sendreq(Model model)
	{
		Student student=new Student(101,"kartik",24);
		model.addAttribute("Stu",student);
		return "student";
	}

}
