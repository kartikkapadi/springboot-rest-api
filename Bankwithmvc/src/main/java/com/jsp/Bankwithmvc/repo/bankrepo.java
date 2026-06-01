package com.jsp.Bankwithmvc.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.jsp.Bankwithmvc.entity.bank;

public interface bankrepo extends JpaRepository<bank, Integer> {
	
	@Query("FROM bank WHERE bankName=?1")
	bank findByBankName(String bankName);

}
