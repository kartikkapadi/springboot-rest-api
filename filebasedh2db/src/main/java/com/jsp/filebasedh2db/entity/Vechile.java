package com.jsp.filebasedh2db.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Vechile {
	@Id
	private int id;
	
	private String name;
	private String color;
	private String price;
	public Vechile() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Vechile(int id, String name, String color, String price) {
		super();
		this.id = id;
		this.name = name;
		this.color = color;
		this.price = price;
	}
	@Override
	public String toString() {
		return "Vechile [id=" + id + ", name=" + name + ", color=" + color + ", price=" + price + "]";
	}
	
	

}
