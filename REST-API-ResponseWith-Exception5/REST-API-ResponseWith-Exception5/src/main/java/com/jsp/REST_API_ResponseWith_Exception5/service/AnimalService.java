package com.jsp.REST_API_ResponseWith_Exception5.service;


import java.util.List;
import com.jsp.REST_API_ResponseWith_Exception5.entity.Animal;

public interface AnimalService {

    Animal save(Animal animal);

    Animal getById(int id);

    Animal deleteById(int id);

    List<Animal> findAll();

    Animal updateTypeBasedOnId(int id, String type);

    Animal completeUpdate(Animal animal);
}
