package com.jsp.REST_API_ResponseWith_Exception4.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.jsp.REST_API_ResponseWith_Exception4.Repo.BankRepo;
import com.jsp.REST_API_ResponseWith_Exception4.config.Bank;
import com.jsp.REST_API_ResponseWith_Exception4.exception.NoModifactionException;
import com.jsp.REST_API_ResponseWith_Exception4.exception.OnEntityFoundException;
import com.jsp.REST_API_ResponseWith_Exception4.exception.ResourseAlreadyExistException;
import com.jsp.REST_API_ResponseWith_Exception4.exception.ResourseNotFoundException;

@org.springframework.stereotype.Service
public class ServiceImp implements Service {

	@Autowired
	private BankRepo repo;

	@Override
	public Bank save(Bank bank) {

		if (repo.existsById(bank.getId())) {
			throw new ResourseAlreadyExistException("RESOURCE ALREADY EXIST WITH ID : " + bank.getId());
		}

		return repo.save(bank);
	}

	@Override
	public Bank getById(int id) {

		if (repo.existsById(id)) {
			return repo.findById(id).get();
		}

		throw new ResourseNotFoundException("BANK NOT FOUND WITH ID : " + id);
	}

	@Override
	public Bank deleteById(int id) {

		if (repo.existsById(id)) {

			Bank bank = repo.findById(id).get();
			repo.delete(bank);

			return bank;
		}

		throw new ResourseNotFoundException("BANK NOT FOUND WITH ID : " + id);
	}

	@Override
	public Bank updateBranchBasedOnId(int id, String branch) {

		if (repo.existsById(id)) {

			Bank bank = repo.findById(id).get();
			bank.setBranch(branch);

			return repo.save(bank);
		}

		throw new NoModifactionException("BANK NOT FOUND WITH ID : " + id);
	}

	@Override
	public Bank completeUpdate(Bank bank) {

		if (repo.existsById(bank.getId())) {

			Bank bank2 = repo.findById(bank.getId()).get();

			bank2.setName(bank.getName());
			bank2.setBranch(bank.getBranch());

			return repo.save(bank2);
		}

		throw new ResourseNotFoundException("BANK NOT FOUND WITH ID : " + bank.getId());
	}

	@Override
	public List<Bank> findAll() {

		if (repo.count() == 0) {
			throw new OnEntityFoundException("DATA NOT FOUND");
		}

		return repo.findAll();
	}
}