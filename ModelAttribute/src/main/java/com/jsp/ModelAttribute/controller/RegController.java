package com.jsp.ModelAttribute.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.jsp.ModelAttribute.config.Register;

@Controller
public class RegController {
	
	@GetMapping("/get")
	public String getRegPage()
	{
		return "Register";
	}
	
	@GetMapping("/read")
	public void read(@ModelAttribute Register register)
	{
		System.out.print(register);
	}

}
