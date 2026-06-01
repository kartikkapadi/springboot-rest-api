package com.jsp.responseentity.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.responseentity.entity.Laptop;
import com.jsp.responseentity.repo.LaptopDao;
@Service
public class LaptopServiceImp implements LaptopService{
	@Autowired
	private LaptopDao dao;

	@Override
	public Laptop save(Laptop laptop) {
		dao.save(laptop);
		return laptop;
	}

	@Override
	public Laptop fetchById(int id) {
		Optional<Laptop> byId = dao.findById(id);
		Laptop laptop = byId.get();
		return laptop;
	}

	@Override
	public Laptop deleteById(int id) {
		Laptop laptop = dao.findById(id).get();
		dao.delete(laptop);
		return laptop;
	}

	@Override
	public Laptop updatePartially(int id,double price,Laptop laptop) {
		Optional<Laptop> byId = dao.findById(id);
		Laptop lap = byId.get();
		lap.setPrice(price);
		dao.save(lap);
		return lap;
	}

	@Override
	public Laptop updateAllData(int id,Laptop laptop) {
		Optional<Laptop> byId = dao.findById(id);
		Laptop lap = byId.get();
		lap.setName(laptop.getName());
		lap.setPrice(laptop.getPrice());
		dao.save(lap);
		return lap;
	}
}
