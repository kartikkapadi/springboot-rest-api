package com.jsp.REST_API_ResponseWith_Exception5.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.jsp.REST_API_ResponseWith_Exception5.entity.Animal;

public interface AnimalRepo extends JpaRepository<Animal, Integer> {

}
