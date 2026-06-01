package com.jsp.Vechile.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.Vechile.entity.vechile;

public interface vechilerepo  extends JpaRepository<vechile, Integer>{
	vechile findByCompany(String company);
}
