package com.javaproject;

public class Employees {

	public static void main(String[] args) {
		System.out.println("main method started");
		
		welcome();
		Employee e = new Emlpoyee();
		e.Show();
		
		System.out.println("main method ended ");

	}
	public static void welcome() {
		System.out.println("welcome to vcube");
	}
	public void Show() {
		System.out.println("show your id card ");
	}

}
