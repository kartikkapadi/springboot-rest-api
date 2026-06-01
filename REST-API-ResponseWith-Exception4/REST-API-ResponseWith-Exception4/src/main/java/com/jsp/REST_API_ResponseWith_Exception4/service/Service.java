package com.jsp.REST_API_ResponseWith_Exception4.service;


import java.util.List;

import com.jsp.REST_API_ResponseWith_Exception4.config.Bank;

public interface Service {

    Bank save(Bank bank);

    Bank getById(int id);

    Bank deleteById(int id);

    List<Bank> findAll();

    Bank updateBranchBasedOnId(int id, String branch);

    Bank completeUpdate(Bank bank);
}
