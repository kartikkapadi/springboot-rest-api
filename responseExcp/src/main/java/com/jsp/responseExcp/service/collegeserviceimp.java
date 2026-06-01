package com.jsp.responseExcp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.responseExcp.entity.College;
import com.jsp.responseExcp.exception.resourcealreadyexistexception;

@Service
public class collegeserviceimp  implements CollegeService{
	
	@Autowired
	private CollegeService repo;
	
	@Override
	public College save(College college) {
		if(repo.existsById(College.getId()));
		
		throw new resourcealreadyexistexception();
	}
	return repo.save(College);
	
	

}
