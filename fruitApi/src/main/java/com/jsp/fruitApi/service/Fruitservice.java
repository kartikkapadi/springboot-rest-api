package com.jsp.fruitApi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.fruitApi.Exception.resourcealreadyexistexception;
import com.jsp.fruitApi.entity.Fruit;
import com.jsp.fruitApi.repo.Fruitrepo;

@Service
public class Fruitservice  implements fruitserviceimp{
	@Autowired
	private Fruitrepo repo;
	
	@Override
	public Fruit save(Fruit fruit)
	{
		if(repo.existsById(fruit.getId()))
		{
			throw new resourcealreadyexistexception("response already exits with id "+fruit.getId());
		}
		return repo.save(fruit);
	}
	@Override
	public Fruit  getById(int id)
	{
		if(repo.existsById(id))
		{
			return repo.findById(id).get();
		}
		else
		{
			throw new resourcealreadyexistexception("response not exists with id"+id);
		}
	}
	@Override
	public Fruit deleteById(int id) {
		// TODO Auto-generated method stub
		if(repo.existsById(id))
		{
			Fruit fruit = repo.findById(id).get();
			repo.deleteById(id);
		//	return repo.findById(id).get();
			return fruit;
		}
		else
		{
			throw new resourcealreadyexistexception("response not exist with id"+ id);
		}

		
	}
	@Override
	public Fruit updateprice(int id, int price) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public Fruit completeUpdate(Fruit fruit) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public List<Fruit> getAll() {
		// TODO Auto-generated method stub
		if(repo.count()==0)
			throw new resourcealreadyexistexception("Db is empty...");
		
		return null;
	}
	@Override
	public Fruit partialupdate(int id, String name) {
		// TODO Auto-generated method stub
		if(repo.existsById(id)) {
		Fruit fruit = repo.findById(id).get();
		fruit.setName(name);
		repo.save(fruit);
		
		return fruit;
	}
		else
		{
			throw new resourcealreadyexistexception("we cannot do modification because resource not exist with id :"+id);
		}
		}

}
