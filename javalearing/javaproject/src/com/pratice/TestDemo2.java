package com.pratice;

import java.util.Arrays;

public class TestDemo2 {
	static int k =3;

	public static void main(String[] args) {
		System.out.println("main method started");
		int [] a = {4, 5, 7, 1, 3};
	
		Arrays.sort(a);
		System.out.println(a[k-1]);
		System.out.println("main method end");

	}

}
