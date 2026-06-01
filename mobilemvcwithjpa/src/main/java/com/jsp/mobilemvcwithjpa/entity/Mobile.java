package com.jsp.mobilemvcwithjpa.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Mobile {
	@Id
	private int id;
	private String name;
	private int price;
	private String color;
	private int ram;
	private int rom;

	public Mobile() {
		// TODO Auto-generated constructor stub
	}

	public Mobile(int id, String name, int price, String color, int ram, int rom) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		this.color = color;
		this.ram = ram;
		this.rom = rom;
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

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public int getRam() {
		return ram;
	}

	public void setRam(int ram) {
		this.ram = ram;
	}

	public int getRom() {
		return rom;
	}

	public void setRom(int rom) {
		this.rom = rom;
	}

}
