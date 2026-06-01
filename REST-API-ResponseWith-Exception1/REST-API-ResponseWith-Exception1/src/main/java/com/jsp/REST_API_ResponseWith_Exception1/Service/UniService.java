package com.jsp.REST_API_ResponseWith_Exception1.Service;

import java.util.List;

import com.jsp.REST_API_ResponseWith_Exception1.config.University;

public interface UniService {
  
	University save (University university);
	University getById(int id);
	University deleteById(int id);
	List<University> getAll();
	University partialUpdate(int id,String name);
	University update(University university);
}
