package com.jsp.Vechile.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class vechile {
	@Id
	private int id;
	private String type;
	private String company;
	private String model;
	private double price ;
	
	public vechile() {
		super();
		// TODO Auto-generated constructor stub
	}

	public vechile(int id, String type, String company, String model, double price) {
		super();
		this.id = id;
		this.type = type;
		this.company = company;
		this.model = model;
		this.price = price;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "vechile [id=" + id + ", type=" + type + ", company=" + company + ", model=" + model + ", price=" + price
				+ "]";
	}
	
	
	
	
	
	
	

}
