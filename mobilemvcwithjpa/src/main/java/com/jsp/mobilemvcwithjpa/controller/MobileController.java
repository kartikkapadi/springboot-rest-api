package com.jsp.mobilemvcwithjpa.controller;

import java.io.IOException;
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

import com.jsp.mobilemvcwithjpa.entity.Mobile;
import com.jsp.mobilemvcwithjpa.repo.MobileRepo;

import jakarta.servlet.http.HttpServletResponse;

@Controller
public class MobileController {
	@Autowired
	private MobileRepo repo;

	@GetMapping("/get")
	public String getMobile() {
		return "home";
	}

	@GetMapping("/reg")
	public String getRegister() {
		return "register";
	}

	@PostMapping("/save")
	public String saveMobile(@ModelAttribute Mobile Mobile) {
		repo.save(Mobile);
//		return "register";
		return "redirect:/get";
	}

	@GetMapping("/dis")
	public ModelAndView disEmp(ModelAndView mav, @RequestParam(defaultValue = "0") int page) {

		PageRequest pageRequest = PageRequest.of(page, 5, Sort.by("id").descending());

		Page<Mobile> mobilePage = repo.findAll(pageRequest);

		mav.addObject("list", mobilePage.getContent());
		mav.addObject("currentPage", page);
		mav.addObject("totalPages", mobilePage.getTotalPages());

		mav.setViewName("display");

		return mav;
	}

	@GetMapping("/delete")
	public String deleteBasedOnId(@RequestParam int id) {
		System.out.println("id : " + id);
		repo.deleteById(id);
		return "redirect:/dis";
	}

	@GetMapping("/update")
	public String updateId(@RequestParam int id, Model m) {
		Optional<Mobile> optional = repo.findById(id);
		m.addAttribute("mob", optional.get());
		return "update";
	}

	@GetMapping("/edit")
	public String edit(@ModelAttribute Mobile Mobile) {
		repo.save(Mobile);
		return "redirect:/dis";
	}

	@GetMapping("/sea")
	public String searchMobile(@RequestParam String name, Model m) {
		Mobile list = repo.findByName(name);
		m.addAttribute("mob",list);
		return "displaymob";
	}

}
