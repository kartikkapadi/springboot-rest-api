package com.jsp.mobilemvcwithjpa.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.jsp.mobilemvcwithjpa.entity.Mobile;

public interface MobileRepo extends JpaRepository<Mobile, Integer> {

	@Query("FROM Mobile WHERE name=?1")
	Mobile findByName(String name);

}
