package com.jsp.Employeemangement.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.jsp.Employeemangement.entity.Employee;

public interface Emprepo extends JpaRepository<Employee, Integer> {

	@Query("FROM Employee WHERE name=?1")
	Employee findbyname(String EmployeeName);
}
