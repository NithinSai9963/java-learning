package com.javaproject;
// method calling code

public class TestDemo3 {
	
	void method1() {
		System.out.println("method1 called");
	}
	
	void method2() {
		System.out.println("method2 called");
	}
	
	void method3() {
		System.out.println("method3 called");
	}
	
	void method4() {
		System.out.println("method4 called");
	}
	void method5() {
		System.out.println("method5 called");
	}
	void method6() {
		System.out.println("method6 called");
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		
		int a =10;
		int b = 20;
		System.out.println(a+b);
		
		TestDemo3 t = new TestDemo3();
		t.method1();
		t.method2();
		t.method3();
		t.method4();
		t.method5();
		t.method6();
		
		
		System.out.println("main method ended");

	}

}
