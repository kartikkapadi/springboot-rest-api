package com.jsp.restapiwithjpa.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.restapiwithjpa.entity.Student;
import com.jsp.restapiwithjpa.repo.Studentrepo;


@Service
public class StuServiceImpl  implements  Stuservice {
	
	@Autowired
	 Studentrepo repo;
	
	@Override
	public Student save(Student student)
	{
		repo.save(student);
		return student;
	}
	@Override
	public Student getstubyid(int id)
	{
		Optional<Student> byId = repo.findById(id);
		Student student =byId.get();
		return student;
	}
	@Override
	public Student deletebyid(int id)
	{
		Student student = repo.findById(id).get();
		return student;
		
	}
	@Override
	public Student updatebaseonid(int id, String name)
	{
		Student student=repo.findById(id).get();
		student.setName(name);
		repo.save(student);
		return student;
		}
	@Override
	public Student updatestuobj(Student student)
	{
		Student student2=repo.findById(student.getId()).get();
		student2.setName(student.getName());
		repo.save(student2);
		return student2;
	}

}
