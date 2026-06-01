package com.jsp.mvcwithjpamock.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.mvcwithjpamock.entity.Library;

public interface LibraryDao extends JpaRepository<Library, Integer>{

}
