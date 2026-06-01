package com.jsp.model.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TestController {
	
	@GetMapping("/get")
	public String sendDataToViewpage(Model model)
	{
		model.addAttribute("userName","postgres");
		model.addAttribute("password","root");
		return "display";
	}

}
