package com.jsp.Vechile.controller;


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

import com.jsp.Vechile.entity.vechile;
import com.jsp.Vechile.repo.vechilerepo;


@Controller
public class vechilecontroller {
	 @Autowired
	 private vechilerepo repo;
	 
	 @GetMapping("/get")
	 public String getvechile()
	 {
		 return "home";
	 }
	 @GetMapping("/save")
	 public String getregister()
	 {
		 return "register";
	 }
	 @PostMapping("/save")
	 public String savevechile(@ModelAttribute vechile vech)
	 {
		 repo.save(vech);
		 return "redirect:/get";
	 }
	 @GetMapping("/dis")
	 public ModelAndView disvech(ModelAndView mav,@RequestParam(defaultValue = "0")int page)
	 {
		 PageRequest pagereq=PageRequest.of(page,5,Sort.by("id").descending());
		 Page<vechile> vehiclePage = repo.findAll(pagereq);
		 mav.addObject("list",vehiclePage.getContent());
		 mav.addObject("currentPage",page);
		 mav.addObject("totalPages",vehiclePage.getTotalPages());
		 mav.setViewName("display");
		 return mav;

	 }
	 @GetMapping("/delete")
	 public String deletebasedonid(@RequestParam int id)
	 {
		 System.out.println("id"+id);
		 repo.deleteById(id);
		 return "redirect:/dis";
	 }
	 @GetMapping("/update")
	 public String updateid(@RequestParam int id,Model m)
	 {
		 Optional<vechile> byId = repo.findById(id);
		 m.addAttribute("vech", byId.get());
		 return "update";
	 }
	 @GetMapping("/edit")
	 public String edit(@ModelAttribute vechile vech)
	 {
		 repo.save(vech);
		 return "redirect:/dis";
	 }
	 
	 @GetMapping("/search")
	 public String searchVehicle(@RequestParam String company, Model m)
	 {
	     vechile v = repo.findByCompany(company);

	     m.addAttribute("vech", v);

	     return "search";
	 }
	 

}
