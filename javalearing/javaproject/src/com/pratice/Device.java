package com.pratice;

public class Device {
	private String Brand;
	private double  price;
	
	public void setBrand(String Brand) {
		this.Brand = Brand; 
	}
	
	public void getBrand( ) {
		return Brand;
		
	}
	public void setPrice(double price) {
		this.price = price;
	}
	
	public void getPrice() {
		return price;
	}
	
	void displayDetails() {
		System.out.println("Brand : " + Brand);
		System.out.println("Price : " + price);
	}
	
	class Laptop extends Device {
		private int Ram;
		private String Processor;
		
		public void setRam(int Ram) {
			this.Ram = Ram;
		}
		public void getRam() {
			return Ram;
		}
		
		public void setProcessor(dDouble Processor)
	}

	
	public static void main(String[] args) {
		

	}

}
