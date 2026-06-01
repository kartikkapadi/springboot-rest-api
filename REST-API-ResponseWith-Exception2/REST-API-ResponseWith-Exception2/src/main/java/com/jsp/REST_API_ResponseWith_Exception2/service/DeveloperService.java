package com.jsp.REST_API_ResponseWith_Exception2.service;

import java.util.List;

import com.jsp.REST_API_ResponseWith_Exception2.config.Developer;


public interface DeveloperService {

    Developer save(Developer developer);

    Developer getById(int id);

    Developer deleteById(int id);

    List<Developer> getAll();

    Developer partialUpdate(int id, String loc);

    Developer update(Developer developer);
}