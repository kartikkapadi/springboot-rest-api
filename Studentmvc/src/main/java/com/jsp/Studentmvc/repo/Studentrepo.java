package com.jsp.Studentmvc.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jsp.Studentmvc.entity.Student;

@Repository
public interface Studentrepo  extends JpaRepository<Student, Integer>{

}
