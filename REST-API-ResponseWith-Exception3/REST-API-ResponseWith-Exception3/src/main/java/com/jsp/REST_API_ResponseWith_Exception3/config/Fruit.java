package com.jsp.REST_API_ResponseWith_Exception3.config;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Fruit {
	@Id
	private int id;
	private String name;
	private double price;
	private String color;

	public Fruit() {
		// TODO Auto-generated constructor stub
	}

	public Fruit(int id, String name, double price, String color) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		this.color = color;
	}

	@Override
	public String toString() {
		return "Furit [id=" + id + ", name=" + name + ", price=" + price + ", color=" + color + "]";
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

}
