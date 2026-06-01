package com.jsp.mvcwithjpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.mvcwithjpa.entity.Employee;

public interface EmployeeDao  extends JpaRepository<Employee, Integer>{

}
