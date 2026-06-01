package com.jsp.REST_API_ResponseWith_Exception1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.REST_API_ResponseWith_Exception1.Service.UniService;
import com.jsp.REST_API_ResponseWith_Exception1.config.University;

@RestController
public class UniController {
	@Autowired
	private UniService service;

	@PostMapping("/save")
	public ResponseEntity<University> post(@RequestBody University university) {
		service.save(university);
		return new ResponseEntity<University>(university, HttpStatusCode.valueOf(200));
	} 
	@GetMapping("/get/{id}")
	public ResponseEntity<University> getById(@PathVariable int id){
		
		University university = service.getById(id);
		return new ResponseEntity<University>(university, HttpStatusCode.valueOf(200));
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<University>deleteById(@PathVariable int id){
		University deleteById = service.deleteById(id);
		return new ResponseEntity<University>(deleteById,HttpStatusCode.valueOf(200));
		
	}
	@GetMapping("/all")
	public ResponseEntity<List<University>>findAll(){
		List<University> list = service.getAll();
		return new ResponseEntity<List<University>>(list,HttpStatusCode.valueOf(200));
	}
	@PatchMapping("/update/{id}/{loc}")
	public ResponseEntity<University>updatePartial(@PathVariable int id ,@PathVariable String loc){
		University college = service.partialUpdate(id, loc);
		return new ResponseEntity<University>(college,HttpStatusCode.valueOf(200));

	}
	@PutMapping("/put")
	public ResponseEntity<University> update(@RequestBody University university){
		University update = service.update(university);
		return new ResponseEntity<University>(update,HttpStatusCode.valueOf(200));
	}
}
