package com.jsp.LaptopMA.config;

public class LaptopRegister {
	private int id ;
	private String name;
	private  double price ;
	private  int ram;
	private int rom;
	private int warranty;
	private int batterycapacity;
	public LaptopRegister() {
		super();
		// TODO Auto-generated constructor stub
	}
	public LaptopRegister(int id, String name, double price, int ram, int rom, int warranty, int batterycapacity) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		this.ram = ram;
		this.rom = rom;
		this.warranty = warranty;
		this.batterycapacity = batterycapacity;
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
	public int getWarranty() {
		return warranty;
	}
	public void setWarranty(int warranty) {
		this.warranty = warranty;
	}
	public int getBatterycapacity() {
		return batterycapacity;
	}
	public void setBatterycapacity(int batterycapacity) {
		this.batterycapacity = batterycapacity;
	}
	@Override
	public String toString() {
		return "LaptopRegister [id=" + id + ", name=" + name + ", price=" + price + ", ram=" + ram + ", rom=" + rom
				+ ", warranty=" + warranty + ", batterycapacity=" + batterycapacity + "]";
	}
	
	
	

}
