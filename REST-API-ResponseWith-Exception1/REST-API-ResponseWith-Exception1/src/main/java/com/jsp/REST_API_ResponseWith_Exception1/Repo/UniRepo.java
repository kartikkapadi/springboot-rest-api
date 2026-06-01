package com.jsp.REST_API_ResponseWith_Exception1.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jsp.REST_API_ResponseWith_Exception1.config.University;
@Repository
public interface UniRepo extends JpaRepository<University, Integer>{

}
