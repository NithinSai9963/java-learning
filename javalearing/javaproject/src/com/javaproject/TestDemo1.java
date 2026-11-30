package com.javaproject;

public class TestDemo1 {
	
	static void hello() {
		System.out.println("hello good morning");
	}

	public static void main(String[] args) {
		
		System.out.println("main method stared");
		TestDemo1 t =new TestDemo1();
		hello();
		t.welcome();
		
		System.out.println("main method end");
		

	}
	
	void welcome() {
		System.out.println("welcome to java");
		System.out.println("welcome to java");
		System.out.println("welcome to java");
		System.out.println("welcome to java");
	}
	
	
	
}
