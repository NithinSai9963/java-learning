package com.switchCase;

import java.util.Scanner;

public class TestDemo1 {

	public static void main(String[] args) {
		
		System.out.println("welcome to vegtable market");
		
	Scanner sc = new Scanner(System.in);
	System.out.println("enter the category");
	String catg = sc.next();
	double vegPrice = 0;
	double nonVegPrice = 0;
	
	String yn = "";
	do {
		
		switch(catg) {
		case "veg" -> {
			
			String vegItems = "";
			do {
				System.out.println("enter the item");
				String item = sc.next();
				switch(item) {
					case "pannerBriyani" -> {
						System.out.println("the panner 1 packet is 120rs");
						double pannerBriyaniPrice = 120.0;
						vegPrice = vegPrice+ pannerBriyaniPrice;
					}
					case "mashuroomBriyani" -> {
						System.out.println("the mashuroom 1 packet is 140");
						double mashuroomBriyaniPrice = 140.0;
						vegPrice = vegPrice+ mashuroomBriyaniPrice;
					}
					case "tomataRice" -> {
						System.out.println("the tomatoRice 1 packet is 70");
						double tomataRicePrice = 70.0;
						vegPrice = vegPrice+ tomataRicePrice;
					}
					case "curdRice" -> {
						System.out.println("the cuerdRice 1 packet is 50");
						double curdRicePrice = 50.0;
						vegPrice = vegPrice+ curdRicePrice;
					}
					default -> System.out.println("entered category is not availble right now :");
					}
				System.out.println("do you want to continue with veg click Y or N");
				vegItems = sc.next();
				
			}while(vegItems.equalsIgnoreCase("Y"));
			System.out.println("Exit from the veg !");
			System.out.println("Total vegBriyani price is : " + vegPrice );
			
		}
		case "nonVeg" -> {
			String nonVeg = "";
			do {
				System.out.println("enter the item");
				String item = sc.next();
				switch(item) {
				
				case "chickenBriyani" -> {
					System.out.println("the chickenBriyani 1 packet is 130");
					double chickenBriyaniPrice =130.0;
					nonVegPrice = chickenBriyaniPrice + nonVegPrice;
					
				}
				case "muttonBriyani" -> {
					System.out.println("the muttonBriyani 1 packet is 220");
					double muttonBriyaniPrice = 220;
					nonVegPrice = muttonBriyaniPrice + nonVegPrice;
				}
				case "franceBriyani" -> {
					System.out.println("the franceBriyani 1 packet is 250");
					double franceBriyaniPrice = 250;
					nonVegPrice = franceBriyaniPrice + nonVegPrice;
				}
				case "bonlessChickenBriyani" -> {
					System.out.println("the bonlessChickenBriyani 1 packet is 180");
					double bonlessChickenBriyaniPrice = 180.0;
					nonVegPrice = bonlessChickenBriyaniPrice + nonVegPrice;
				}
				default -> {
					
					System.out.println("enter the non-veg item is not avaliable !");
				}
				}
				System.out.println("Do want to continue with non-veg Y or N");
				nonVeg = sc.next();
			}while(nonVeg.equalsIgnoreCase("Y"));
			System.out.println("exit for the nonVeg Briyani : ");
			System.out.println("total nonVeg Briyani price is : " + nonVegPrice);
		}
		default  ->System.out.println("entered category is not availabe right now |");
		
		}
		System.out.println("Do you want to continue with the Category Click Y or N");
		yn = sc.next();
	}while(yn.equalsIgnoreCase("Y"));
	System.out.println("total price is :  " + (vegPrice + nonVegPrice))	;
	sc.close();
		

	}

}
