package com.jsp.REST_API_ResponseWith_Exception.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class College {
	@Id
	private int id;
	private String name;
	private String loc;

	public College() {
		// TODO Auto-generated constructor stub
	}

	public College(int id, String name, String loc) {
		super();
		this.id = id;
		this.name = name;
		this.loc = loc;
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

	@Override
	public String toString() {
		return "College [id=" + id + ", name=" + name + ", loc=" + loc + "]";
	}

}
