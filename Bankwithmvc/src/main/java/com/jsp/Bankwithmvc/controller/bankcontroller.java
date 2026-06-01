package com.jsp.Bankwithmvc.controller;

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

import com.jsp.Bankwithmvc.entity.bank;
import com.jsp.Bankwithmvc.repo.bankrepo;

@Controller
public class bankcontroller {
	
	@Autowired
	private bankrepo repo;

	@GetMapping("/get")
	public String getBank() {
		return "home";
	}

	@GetMapping("/reg")
	public String getRegister() {
		return "register";
	}

	@PostMapping("/save")
	public String saveBank(@ModelAttribute bank bank) {

		repo.save(bank);

		return "redirect:/get";
	}

	@GetMapping("/dis")
	public ModelAndView display(ModelAndView mav,
	        @RequestParam(defaultValue = "0") int page) {

	    PageRequest pageable =
	            PageRequest.of(page, 5, Sort.by("id").descending());

	    Page<bank> bankPage = repo.findAll(pageable);

	    mav.addObject("list", bankPage.getContent());

	    mav.addObject("currentPage", page);

	    mav.addObject("totalPages", bankPage.getTotalPages());

	    mav.setViewName("display");

	    return mav;
	}

	@GetMapping("/delete")
	public String deleteBank(@RequestParam int id) {

		System.out.println("id : " + id);

		repo.deleteById(id);

		return "redirect:/dis";
	}

	@GetMapping("/update")
	public String updateBank(@RequestParam int id, Model m) {

		Optional<bank> optional = repo.findById(id);

		m.addAttribute("bank", optional.get());

		return "update";
	}

	@GetMapping("/edit")
	public String editBank(@ModelAttribute bank bank) {

		repo.save(bank);

		return "redirect:/dis";
	}

	@GetMapping("/sea")
	public String searchBank(
			@RequestParam String bankName,
			Model m) {

		bank bank = repo.findByBankName(bankName);

		m.addAttribute("bank", bank);

		return "displaybank";
	}

}
