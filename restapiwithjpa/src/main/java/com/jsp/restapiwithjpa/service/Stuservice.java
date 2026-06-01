package com.jsp.restapiwithjpa.service;

import com.jsp.restapiwithjpa.entity.Student;

public interface Stuservice {
	Student save(Student student);
	Student getstubyid(int id);
	Student deletebyid(int id);
	Student updatebaseonid(int id, String name);
	Student updatestuobj(Student student);

}
