package com.jsp.REST_API_ResponseWith_Exception.service;

import java.util.List;

import com.jsp.REST_API_ResponseWith_Exception.entity.College;

public interface CollegeService {

College save(College college);
College getById(int id);
College deleteById(int id);
College updateLocationBasedOnId(int id,String name);
College completeUpdate(College college);
 
List<College> getAll();
College partialUpdate(int id,String name);


}
