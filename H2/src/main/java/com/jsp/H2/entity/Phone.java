package com.jsp.H2.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Phone {
	@Id
	private int id;
	private String name;
	private double price;
	public Phone() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Phone(int id, String name, double price) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
	}
	@Override
	public String toString() {
		return "Phone [id=" + id + ", name=" + name + ", price=" + price + "]";
	}
	
	
	

}
