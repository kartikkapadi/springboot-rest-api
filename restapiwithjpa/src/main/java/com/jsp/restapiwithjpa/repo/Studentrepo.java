package com.jsp.restapiwithjpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.restapiwithjpa.entity.Student;

public interface Studentrepo  extends JpaRepository<Student, Integer>{

}
