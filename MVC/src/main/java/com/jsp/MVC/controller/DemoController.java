package com.jsp.MVC.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DemoController {
	@GetMapping("/get")
	public String get()
	{
		System.out.print("request reach to Controller class ");
		return "home";
		
	}

}
