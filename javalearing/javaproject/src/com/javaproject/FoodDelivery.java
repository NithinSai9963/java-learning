package com.javaproject;

class Delivery {
	protected int ProductId;
	protected String ProductName;
	protected double salary;
	
	public Delivery(int ProductId , String ProductName, double salary) {
		this.ProductId = ProductId;
		this.ProductName = ProductName;
		this.salary = salary;
	}
	public void CalculateDelivery() {
		System.out.println("calucalate Delivery charge :");
	}
}
class BikeDelivery extends Delivery {
	private Final double Rate km =10.0;
	
	public BikeDelivery(int ProductId, String ProductName, double salary) {
		super(ProductId,ProductName,salary);
	}
	
	
	public void CaliculatedAmount() {
		double Charge = distance * Rate km;
		System.out.println("---Bike Details --")
		
		
	}
	
}
 

public class FoodDelivery{
	
}
