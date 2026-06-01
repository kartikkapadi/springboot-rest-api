package com.jsp.REST_API_ResponseWith_Exception3.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.jsp.REST_API_ResponseWith_Exception3.config.Fruit;
import com.jsp.REST_API_ResponseWith_Exception3.service.Service;

@RestController
public class Controller {

	@Autowired
	private Service service;

	@PostMapping("/save")
	public ResponseEntity<Fruit> save(@RequestBody Fruit fruit) {

		service.save(fruit);

		return new ResponseEntity<>(fruit, HttpStatusCode.valueOf(201));
	}

	@GetMapping("/get/{id}")
	public ResponseEntity<Fruit> getById(@PathVariable int id) {

		Fruit fruit = service.getById(id);

		return new ResponseEntity<>(fruit, HttpStatusCode.valueOf(200));
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Fruit> deleteById(@PathVariable int id) {

		Fruit fruit = service.deleteById(id);

		return new ResponseEntity<>(fruit, HttpStatusCode.valueOf(200));
	}

	@GetMapping("/all")
	public ResponseEntity<List<Fruit>> getAll() {

		List<Fruit> list = service.findAll();

		return new ResponseEntity<>(list, HttpStatusCode.valueOf(200));
	}

	@PatchMapping("/update/{id}/{color}")
	public ResponseEntity<Fruit> updatePartial(@PathVariable int id, @PathVariable String color) {

		Fruit fruit = service.updateColorBasedOnId(id, color);

		return new ResponseEntity<>(fruit, HttpStatusCode.valueOf(200));
	}

	@PutMapping("/put")
	public ResponseEntity<Fruit> update(@RequestBody Fruit fruit) {

		Fruit update = service.completeUpdate(fruit);

		return new ResponseEntity<>(update, HttpStatusCode.valueOf(200));
	}
}