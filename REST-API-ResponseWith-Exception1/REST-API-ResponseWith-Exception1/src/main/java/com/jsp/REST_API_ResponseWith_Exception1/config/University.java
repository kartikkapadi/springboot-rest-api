package com.jsp.REST_API_ResponseWith_Exception1.config;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class University {
	@Id
	private int id;
	private String name;
	private String loc;

	public University() {

	}

	public University(int id, String name, String loc) {
		this.id = id;
		this.name = name;
		this.loc = loc;
	}

	@Override
	public String toString() {
		return "University [id=" + id + ", name=" + name + ", loc=" + loc + "]";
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

	public String getLoc() {
		return loc;
	}

	public void setLoc(String loc) {
		this.loc = loc;
	}

}
