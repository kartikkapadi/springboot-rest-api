package com.jsp.fruitApi.controller;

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

import com.jsp.fruitApi.entity.Fruit;
import com.jsp.fruitApi.service.fruitserviceimp;

@RestController
public class Controller {
	
	@Autowired
	private fruitserviceimp service ;
	
	@PostMapping("/save")
	public ResponseEntity<Fruit> save(@RequestBody Fruit fruit)
	{
		service.save(fruit);
		return new ResponseEntity<>(fruit,HttpStatusCode.valueOf(201));
	}
	@GetMapping("/get/{id}")
	public ResponseEntity<Fruit> getbyid(@PathVariable int id)
	{
		Fruit byId = service.getById(id);
		return new ResponseEntity<Fruit>(byId,HttpStatusCode.valueOf(200));
	}
	@PatchMapping("/update/{id}/{name}")
	public ResponseEntity<Fruit> updatenameid(@PathVariable int id,@PathVariable String name)
	{
		Fruit partialupdate = service.partialupdate(id, name);
		return new ResponseEntity<Fruit>(partialupdate,HttpStatusCode.valueOf(200));
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Fruit> deletefruitbaseonid(@PathVariable int id)
	{
		Fruit deleteById = service.deleteById(id);
		return new ResponseEntity<Fruit>(deleteById,HttpStatusCode.valueOf(200));
	}
	

}
