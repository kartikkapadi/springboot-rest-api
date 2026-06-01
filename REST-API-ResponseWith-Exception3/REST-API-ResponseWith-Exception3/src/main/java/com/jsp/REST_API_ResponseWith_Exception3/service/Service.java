package com.jsp.REST_API_ResponseWith_Exception3.service;

import java.util.List;

import com.jsp.REST_API_ResponseWith_Exception3.config.Fruit;

public interface Service {

    Fruit save(Fruit fruit);

    Fruit getById(int id);

    Fruit deleteById(int id);

    Fruit updateColorBasedOnId(int id, String color);

    Fruit completeUpdate(Fruit fruit);

    List<Fruit> findAll();

}