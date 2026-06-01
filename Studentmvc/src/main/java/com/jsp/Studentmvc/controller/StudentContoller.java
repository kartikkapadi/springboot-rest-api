package com.jsp.Studentmvc.controller;

import java.io.IOException;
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

import com.jsp.Studentmvc.entity.Student;
import com.jsp.Studentmvc.repo.Studentrepo;

import jakarta.servlet.http.HttpServletResponse;


@Controller
public class StudentContoller {
	@Autowired
	private Studentrepo studentrepo;
	
	@GetMapping("/getstudent")
	public String getregpage()
	{
		return "RegisterStudent";
	}
	@PostMapping("/savestudent")
	public String saveStudent(@ModelAttribute Student student)
	{
		studentrepo.save(student);
		return "redirect:/disstudent";
	}
	@GetMapping("/disstudent")
	public ModelAndView displayAlldata(ModelAndView mav)
	{
		List<Student> list=studentrepo.findAll();
		mav.addObject("list",list);
		
		mav.setViewName("DisplayStudent"); 
		return mav;
	}
	@GetMapping("/delete")
	public String updatebyid(@RequestParam int id)
	{
		System.out.println("id:"+id);
		studentrepo.deleteById(id);
		return "redirect:/disstudent";
		
	}
	@GetMapping("/update")
	public String updatebyid(@RequestParam int id ,Model model)
	{
		Optional<Student> byId = studentrepo.findById(id);
		Student student = byId.get();
		model.addAttribute("stu", student);
		return "updatestudent";
	}
	@GetMapping("/edit")
	public String edit(@ModelAttribute Student student)
	{
		studentrepo.save(student);
		return "redirect:/disstudent";
	}
	@GetMapping("/search")
	public void search(HttpServletResponse req , @RequestParam String search) throws IOException
	{
		req.sendRedirect("https://www.google.com/search?q="+search);
	}

}
