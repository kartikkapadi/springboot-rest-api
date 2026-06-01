package com.jsp.mvcwithjpamock.controller;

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

import com.jsp.mvcwithjpamock.entity.Library;
import com.jsp.mvcwithjpamock.repo.LibraryDao;

import jakarta.servlet.http.HttpServletResponse;

@Controller
public class LibraryController {
	@Autowired
	private LibraryDao dao;
	
	@GetMapping("/home")
	public String home() {
		return "home";
	}
	
	@GetMapping("/register")
	public String register() {
		return "register";
	}
	
	@GetMapping("/display")
	public ModelAndView displayAllData(ModelAndView mav) {
		List<Library> list = dao.findAll(Sort.by("noOfBook"));
		mav.addObject("list", list);
		mav.setViewName("display");
		return mav;

	}
	
	@PostMapping("/save")
	public String saveData(@ModelAttribute Library library) {
		dao.save(library);
		return "redirect:/display";
	}
	
	@GetMapping("/delete")
	public String deleteBasedonId(@RequestParam int id) {
		dao.deleteById(id);
		return "redirect:/display";

	}
	
	@GetMapping("/update")
	public String updateById(@RequestParam int id, Model model) {
		Optional<Library> byId = dao.findById(id);
		Library library = byId.get();
		model.addAttribute("lab", library);

		return "update";
	}

	@GetMapping("/edit")
	public String edit(@ModelAttribute Library e) {
		dao.save(e);
		return "redirect:/display";
	}
	
	@GetMapping("/pagination")
	public String pagination(@RequestParam int id, Model model) {
		PageRequest pageable = PageRequest.of(id, 2);
		Page<Library> employees = dao.findAll(pageable);
		List<Library> list = employees.getContent();
		model.addAttribute("lab", list);
		return "pagination";
	}
	@GetMapping("/search")
	public void search(HttpServletResponse res, @RequestParam String search) throws IOException {
		res.sendRedirect("https://www.google.com/search?q=" + search);
	}
}
