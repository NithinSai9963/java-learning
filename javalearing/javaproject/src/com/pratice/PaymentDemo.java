package com.pratice;

class Payment {
	String Customer;
	double amount;
	
	Payment(String Customer,double amount){
		this.Customer = Customer;
		this.amount = amount;
	}
	
	void makePayment() {
		System.out.println("procissing payment"); 
	}
}

class UPIPayment extends Payment {
	String upiId;
	
	UPIPayment(String customerName, double amount, String upiId) {
		super(customerName, amount);
		this.upiId = upiId;
	}
}



public class PaymentDemo {

}
