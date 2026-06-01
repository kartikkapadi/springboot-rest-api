package com.jsp.LaptopMA.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.jsp.LaptopMA.config.LaptopRegister;

@Controller
public class LapController {
	
	@GetMapping("/lap")
	public String getLappage()
	{
		return "Laptop";
	}
	@PostMapping("/display")
	public String read(@ModelAttribute LaptopRegister laptopregister,
			           Model model)
	{
		model.addAttribute("lap", laptopregister);

		return "Display";
	}

}
