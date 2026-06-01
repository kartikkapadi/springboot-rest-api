package com.jsp.Employeemangement.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.jsp.Employeemangement.entity.Employee;
import com.jsp.Employeemangement.repo.Emprepo;

@Controller
public class EmployeeController {
	 @Autowired
	 private Emprepo repo;
	 
	 @GetMapping("/get")
	 public String getemp()
	 {
		 return "home";
	 }
	 
	 @GetMapping("/reg")
	 public String getreg()
	 {
		 return "register";
	 }
	 
	 @PostMapping("/save")
	 public String saveemp(@ModelAttribute Employee emp)
	 {
		 repo.save(emp);
		 
		 return "redirect:/get";
	 }
	 
	 @GetMapping("/display")
	 public ModelAndView displayemp(ModelAndView mav)
	 {
		 List<Employee> list=repo.findAll(Sort.by("name"));
		 mav.addObject("empls", list);
		 mav.setViewName("display");
		 return mav;
	 }
	 @GetMapping("/pagination")
	 public String displayemployee(@RequestParam int id, Model model)
	 {
		 System.out.println("id : " + id);
		 PageRequest pagereq=PageRequest.of(id, 3);
		 Page<Employee> all = repo.findAll(pagereq);
		 List<Employee> list=all.getContent();
		 model.addAttribute("empls", list);
		 
		 return "pagination";
	 }
	 
	 @GetMapping("/delete")
	 public String deleteemp(@RequestParam int id, Model m)
	 {
		System.out.print("id:"+id);
		repo.deleteById(id);
		return "redirect:/display";
	 }
	 @GetMapping("/update")
	 public String updateemp(@RequestParam int id, Model m)
	 {
		 Optional<Employee> byId = repo.findById(id);
		 m.addAttribute("employee",byId.get());
		 return "update";
	 }
	 @GetMapping("/edit")
	 public String editemp(@ModelAttribute Employee emp)
	 {
		 repo.save(emp);
		 return "redirect:/display";
	 }
	 @GetMapping("/search")
	 public String searchemp(@RequestParam String EmployeeName,Model m)
	 {
		 Employee all = repo.findbyname(EmployeeName);
	//	 List<Employee> list = List.of(all);
		 m.addAttribute("empls",all);
		 return "display";
	 }
	 
}
