package com.jsp.REST_API_ResponseWith_Exception3.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.jsp.REST_API_ResponseWith_Exception3.Repo.FruitRepo;
import com.jsp.REST_API_ResponseWith_Exception3.config.Fruit;
import com.jsp.REST_API_ResponseWith_Exception3.exception.NoEntityFoundException;
import com.jsp.REST_API_ResponseWith_Exception3.exception.NoModificationException;
import com.jsp.REST_API_ResponseWith_Exception3.exception.ResourceAlreadyExistException;
import com.jsp.REST_API_ResponseWith_Exception3.exception.ResourceNotFoundException;


@org.springframework.stereotype.Service
public class ServiceImp implements Service {

	@Autowired
	private FruitRepo repo;

	@Override
	public Fruit save(Fruit fruit) {

		if (repo.existsById(fruit.getId())) {
			throw new ResourceAlreadyExistException("RESOURCE ALREADY EXIST WITH ID : " + fruit.getId());
		}

		return repo.save(fruit);
	}

	@Override
	public Fruit getById(int id) {

		if (repo.existsById(id)) {
			return repo.findById(id).get();
		}

		throw new ResourceNotFoundException("RESOURCE NOT FOUND WITH ID : " + id);
	}

	@Override
	public Fruit deleteById(int id) {

		if (repo.existsById(id)) {

			Fruit fruit = repo.findById(id).get();
			repo.delete(fruit);

			return fruit;
		}

		throw new ResourceNotFoundException("RESOURCE NOT FOUND WITH ID : " + id);
	}

	@Override
	public Fruit updateColorBasedOnId(int id, String color) {

		if (repo.existsById(id)) {

			Fruit fruit = repo.findById(id).get();
			fruit.setColor(color);

			return repo.save(fruit);
		}

		throw new NoModificationException("RESOURCE NOT FOUND WITH ID : " + id);
	}

	@Override
	public Fruit completeUpdate(Fruit fruit) {

		if (repo.existsById(fruit.getId())) {

			Fruit fruit2 = repo.findById(fruit.getId()).get();

			fruit2.setName(fruit.getName());
			fruit2.setColor(fruit.getColor());

			return repo.save(fruit2);
		}

		throw new ResourceNotFoundException("FRUIT NOT FOUND WITH ID : " + fruit.getId());
	}

	@Override
	public List<Fruit> findAll() {

		if (repo.count() == 0) {
			throw new NoEntityFoundException("DATA NOT FOUND");
		}

		return repo.findAll();
	}


}