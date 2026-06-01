package com.jsp.REST_API_ResponseWith_Exception.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.REST_API_ResponseWith_Exception.Exception.NoEntitiesFoundException;
import com.jsp.REST_API_ResponseWith_Exception.Exception.NoModificationException;
import com.jsp.REST_API_ResponseWith_Exception.Exception.ResourseAlreadyExistException;
import com.jsp.REST_API_ResponseWith_Exception.Exception.ResourseNotFoundException;
import com.jsp.REST_API_ResponseWith_Exception.Rspo.CollegeRepo;
import com.jsp.REST_API_ResponseWith_Exception.entity.College;

@Service
public class ServiceImp implements CollegeService {
	@Autowired
	private CollegeRepo repo;

	@Override

	public College save(College college) {
		if(repo.existsById(college.getId())) {
		
			throw new ResourseAlreadyExistException("RESPONSE ALREADY EXIST WITH ID"+college.getId());
		}
		return repo.save(college);
	}

	@Override
	public College getById(int id) {
		if(repo.existsById(id))
		{
			return repo.findById(id).get();
			
		}
		else
		{
			throw new ResourseNotFoundException("RESPONSE NOT EXIST WITH ID"+id);  
		}
	}
	

	@Override
	public College deleteById(int id) {
		// TODO Auto-generated method stub
		if(repo.existsById(id))
		{
			College college = repo.findById(id).get();
			repo.deleteById(id);
			return college;
		}
		else
		{
			throw new ResourseNotFoundException("Resource not exists with id :"+id);
		}
	}

	@Override
	public College updateLocationBasedOnId(int id, String name) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public College completeUpdate(College college) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<College> getAll() {
		// TODO Auto-generated method stub
		
		if(repo.count()==0)
			throw new NoEntitiesFoundException("DB is empty....");
		return null;
	}

	@Override
	public College partialUpdate(int id, String name) {
		// TODO Auto-generated method stub
		if(repo.existsById(id))
		{
			College college = repo.findById(id).get();
			college.setName(name);
			repo.save(college);
			return college;
		}
		else
		{
			throw new NoModificationException("we cannot do modification beacuse resource not exist with id:"+id);
		}
		
	}
	

}
