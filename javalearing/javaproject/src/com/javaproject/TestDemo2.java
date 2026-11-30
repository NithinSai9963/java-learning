package com.javaproject;

public class TestDemo2 {
	
	static void method1() {
		TestDemo2 t =new TestDemo2();
		t.method2();
		System.out.println("static method1 called");
	}
	
	void method2() {
	
		System.out.println("void method2 called");
	}
	
	static void method3() {
		method1();
		System.out.println("static method3 called");
	}
	
	 void method4() {
		 method2();
		System.out.println("void method4 called");
	}

	public static void main(String[] args) {
		
		System.out.println("main method started");
		method1();
		
		
		
		System.out.println("main method ended");
		

	}

}
