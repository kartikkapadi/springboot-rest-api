package com.jsp.mvcwithjpa.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.jsp.mvcwithjpa.entity.Employee;
import com.jsp.mvcwithjpa.repo.EmployeeDao;

@Controller
public class Employeecontroller {
	
	@Autowired
	private EmployeeDao empdao;
	
	@GetMapping("/get")
	public String getRegPage()
	{
		return "Register";
		
	}
	@PostMapping("/save")
	public String  saveemp(@ModelAttribute Employee employee)
	{
		empdao.save(employee);
		return "redirect:/dis";
		
	}
	
	@GetMapping("/dis")
	public ModelAndView displayAlldata(ModelAndView mav)
	{
		List<Employee> list=empdao.findAll();
		mav.addObject("list",list);
		
		mav.setViewName("Display"); 
		return mav;
	}
	
	@GetMapping("/delete")
	public String   deletebasedonId(@RequestParam int id)
	{
		System.out.println("id: "+id);
		empdao.deleteById(id);
		return "redirect:/dis";
		
	}
	@GetMapping("/update")
	public String updatebyid(@RequestParam int id,Model model)
	{
		Optional<Employee> byId = empdao.findById(id);
		Employee employee = byId.get();
		model.addAttribute("emp", employee);
		return "update";
	}
	@GetMapping("/edit")
	public String edit(@ModelAttribute Employee employee)
	{
		empdao.save(employee);
		return "redirect:/dis";
	}

}
