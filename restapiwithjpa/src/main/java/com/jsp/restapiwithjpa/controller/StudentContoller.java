package com.jsp.restapiwithjpa.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import com.jsp.restapiwithjpa.entity.Student;
import com.jsp.restapiwithjpa.service.StuServiceImpl;

@Controller
@ResponseBody
public class StudentContoller {
	@Autowired
	private StuServiceImpl impl;
	
	@PostMapping("/save")
	public Student storestu(@RequestBody Student s)
	{
		impl.save(s);
		return s;
	}
	@GetMapping("/get/{id}")
	public Student studentbyid(@PathVariable int id)
	{
		return impl.getstubyid(id);
	}
	
	@GetMapping("/delete/{id}")
	public Student deletestu(@PathVariable int id)
	{
		return impl.deletebyid(id);
	}
	@GetMapping("/update/{id}")
	public Student partialupdatebyid(@PathVariable int id, @PathVariable String name)
	{
		return impl.updatebaseonid(id, name);
	}
	@GetMapping("/put")
	public Student completeupdatestu(@RequestBody Student s)
	{
		return impl.updatestuobj(s);
	}

}
