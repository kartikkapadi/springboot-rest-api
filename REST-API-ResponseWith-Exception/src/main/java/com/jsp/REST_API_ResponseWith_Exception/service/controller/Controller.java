package com.jsp.REST_API_ResponseWith_Exception.service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.REST_API_ResponseWith_Exception.entity.College;
import com.jsp.REST_API_ResponseWith_Exception.service.CollegeService;

@RestController
public class Controller {
	
	@Autowired
private CollegeService service;


@PostMapping("/save")
public ResponseEntity<College> save(@RequestBody College college) {
	service.save(college);
	return new ResponseEntity<>(college, HttpStatusCode.valueOf(201));
}
@GetMapping("/get/{id}")
public ResponseEntity<College> getById(@PathVariable int id){
	
	College college = service.getById(id);
	return new ResponseEntity<College>(college, HttpStatusCode.valueOf(200));
}
@PatchMapping("/update/{id}/{name}")
public ResponseEntity<College> updateNameonId(@PathVariable int id, @PathVariable String name)
{
	College partialUpdate = service.partialUpdate(id, name);
	return new ResponseEntity<College>(partialUpdate,HttpStatusCode.valueOf(200));
}
@DeleteMapping("/delete/{id}")
public ResponseEntity<College> deleteCollegebaseonId(@PathVariable int id)
{
	College deleteById = service.deleteById(id);
	return new ResponseEntity<College>(deleteById,HttpStatusCode.valueOf(200));
}



}
