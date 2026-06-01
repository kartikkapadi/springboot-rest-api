package com.jsp.responseentity.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.jsp.responseentity.entity.Laptop;
import com.jsp.responseentity.service.LaptopService;

@Controller
public class LaptopController {
	@Autowired
	private LaptopService service;

	@PostMapping("/post")
	public ResponseEntity<Laptop> post(@RequestBody Laptop laptop) {
		service.save(laptop);
		return new ResponseEntity<Laptop>(laptop, HttpStatusCode.valueOf(201));
	}
	
	@GetMapping("/get/{id}")
	public ResponseEntity<Laptop> get(@PathVariable int id) {
		Laptop laptop = service.fetchById(id);
		return new ResponseEntity<Laptop>(laptop, HttpStatusCode.valueOf(200));
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Laptop> deleteById(@PathVariable int id) {
		Laptop laptop = service.deleteById(id);
		return new ResponseEntity<Laptop>(laptop, HttpStatusCode.valueOf(200));
	}

	@PatchMapping("/patch/{id}/{price}")
	public ResponseEntity<Laptop> patch(@PathVariable int id,@PathVariable double price,@RequestBody Laptop laptop) {
		Laptop lap = service.updatePartially(id, price,laptop);
		
		return new ResponseEntity<Laptop>(lap, HttpStatusCode.valueOf(200));
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<Laptop> update(@PathVariable int id,@RequestBody Laptop laptop) {
		Laptop lap = service.updateAllData(id, laptop);
		return new ResponseEntity<Laptop>(lap, HttpStatusCode.valueOf(200));
	}
}
