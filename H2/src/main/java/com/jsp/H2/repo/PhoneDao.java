package com.jsp.H2.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.H2.entity.Phone;

public interface PhoneDao extends JpaRepository<Phone , Integer> {

}
