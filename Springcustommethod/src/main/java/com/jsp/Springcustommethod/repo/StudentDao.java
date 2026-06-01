package com.jsp.Springcustommethod.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.jsp.Springcustommethod.entity.Student;

import jakarta.transaction.Transactional;

@Repository
public interface StudentDao  extends JpaRepository<Student, Integer>{
	
	@Query(value = "FROM Student WHERE name=:myName")
	  List<Student> findByName(@Param("myName")String name);
	
//	@Query(value="DELETE FROM Student WHERE name=?1 ")
//	@Modifying
//	@Transactional
//	List<Student> removebeasedonNames(String name);
//	
	
	
	@Query(value="DELETE FROM Student WHERE name=?1 name",nativeQuery = true)
	@Modifying
	@Transactional
	void  removedatabasedonname(String name);
	
	
	
	

}
