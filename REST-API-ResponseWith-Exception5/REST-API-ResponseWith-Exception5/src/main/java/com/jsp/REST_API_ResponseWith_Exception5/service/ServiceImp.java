package com.jsp.REST_API_ResponseWith_Exception5.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.REST_API_ResponseWith_Exception5.Repo.AnimalRepo;
import com.jsp.REST_API_ResponseWith_Exception5.entity.Animal;
import com.jsp.REST_API_ResponseWith_Exception5.exception.NoModifactionException;
import com.jsp.REST_API_ResponseWith_Exception5.exception.OnEntityFoundException;
import com.jsp.REST_API_ResponseWith_Exception5.exception.ResourseAlreadyExistException;
import com.jsp.REST_API_ResponseWith_Exception5.exception.ResourseNotFoundException;

@Service
public class ServiceImp implements AnimalService {

    @Autowired
    private AnimalRepo repo;

    @Override
    public Animal save(Animal animal) {

        if (repo.existsById(animal.getId())) {
            throw new ResourseAlreadyExistException(
                    "Animal already exists with id : " + animal.getId());
        }

        return repo.save(animal);
    }

    @Override
    public Animal getById(int id) {

        if (repo.existsById(id)) {
            return repo.findById(id).get();
        }

        throw new ResourseNotFoundException(
                "Animal not found with id : " + id);
    }

    @Override
    public Animal deleteById(int id) {

        if (repo.existsById(id)) {

            Animal animal = repo.findById(id).get();
            repo.delete(animal);

            return animal;
        }

        throw new ResourseNotFoundException(
                "Animal not found with id : " + id);
    }

    @Override
    public Animal updateTypeBasedOnId(int id, String type) {

        if (repo.existsById(id)) {

            Animal animal = repo.findById(id).get();
            animal.setType(type);

            return repo.save(animal);
        }

        throw new NoModifactionException(
                "Animal not found with id : " + id);
    }

    @Override
    public Animal completeUpdate(Animal animal) {

        if (repo.existsById(animal.getId())) {

            Animal animal2 = repo.findById(animal.getId()).get();

            animal2.setName(animal.getName());
            animal2.setType(animal.getType());

            return repo.save(animal2);
        }

        throw new ResourseNotFoundException(
                "Animal not found with id : " + animal.getId());
    }

    @Override
    public List<Animal> findAll() {

        if (repo.count() == 0) {
            throw new OnEntityFoundException("No data found");
        }

        return repo.findAll();
    }
}
