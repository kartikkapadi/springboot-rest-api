package com.jsp.mvcwithjpamock.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Library {
	@Id
	private int id;
	private String name;
	private String email;
	private String loc;
	private String ownerName;
	private int noOfBook;
	private String librarianName;
	private long contact;
	private String password;
	
	public Library() {
		// TODO Auto-generated constructor stub
	}
	
	public Library(int id, String name, String email, String loc, String ownerName, int noOfBook, String librarianName,
			long contact, String password) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.loc = loc;
		this.ownerName = ownerName;
		this.noOfBook = noOfBook;
		this.librarianName = librarianName;
		this.contact = contact;
		this.password = password;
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getLoc() {
		return loc;
	}

	public void setLoc(String loc) {
		this.loc = loc;
	}

	public String getOwnerName() {
		return ownerName;
	}

	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}

	public int getNoOfBook() {
		return noOfBook;
	}

	public void setNoOfBook(int noOfBook) {
		this.noOfBook = noOfBook;
	}

	public String getLibrarianName() {
		return librarianName;
	}

	public void setLibrarianName(String librarianName) {
		this.librarianName = librarianName;
	}

	public long getContact() {
		return contact;
	}

	public void setContact(long contact) {
		this.contact = contact;
	}
	
	

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public String toString() {
		return "Library [id=" + id + ", name=" + name + ", email=" + email + ", loc=" + loc + ", ownerName=" + ownerName
				+ ", noOfBook=" + noOfBook + ", librarianName=" + librarianName + ", contact=" + contact + ", password="
				+ password + "]";
	}
}
