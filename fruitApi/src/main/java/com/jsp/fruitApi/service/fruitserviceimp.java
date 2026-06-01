package com.jsp.fruitApi.service;

import java.util.List;

import com.jsp.fruitApi.entity.Fruit;

public interface fruitserviceimp {
	
	Fruit save(Fruit fruit);
	Fruit getById(int id);
	Fruit deleteById(int id);
	Fruit updateprice(int id,int price);
	Fruit completeUpdate(Fruit fruit);
	List<Fruit> getAll();
	
	Fruit partialupdate(int id, String name);
	
	

}
