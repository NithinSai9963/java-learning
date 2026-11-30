package com.javaproject;

public class Cricket {
	
	static int countryId;
	static String countryNAME;
	
	int jerseyNUMBER;
	String cricketerNAME;

	public static void main(String[] args) {
		System.out.println("main method stared");
		System.out.println("welcome to indian cricket team !");
		
        Cricketer msd = new Cricketer(); 
		
		System.out.println(msd.jerseyNUMBER);
		System.out.println(msd.cricketerNAME);
		
		System.out.println("countryID");
		System.out.println("countryNAME");
		
		
	}

}
