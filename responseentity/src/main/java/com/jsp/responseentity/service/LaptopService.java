package com.jsp.responseentity.service;

import com.jsp.responseentity.entity.Laptop;

public interface LaptopService {
	public Laptop save(Laptop laptop);
	public Laptop fetchById(int id);
	public Laptop deleteById(int id);
	public Laptop updatePartially(int id, double price, Laptop laptop);
	public Laptop updateAllData(int id,Laptop laptop);
}
