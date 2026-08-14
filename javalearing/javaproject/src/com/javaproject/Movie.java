package com.javaproject;

public class Movie {

    String movieName;
    int releasedYear;
    double ticketPrice;

    public static void main(String[] args) {

        Movie m1 = new Movie();
        Movie m2 = new Movie();
        Movie m3 = new Movie();

        m1.movieName = "RRR";
        m1.releasedYear = 2022;
        m1.ticketPrice = 250.0;

        m2.movieName = "Pushpa 2";
        m2.releasedYear = 2024;
        m2.ticketPrice = 300.0;

        m3.movieName = "Baahubali 2";
        m3.releasedYear = 2017;
        m3.ticketPrice = 200.0;

        System.out.println("Movie 1 Details");
        System.out.println("Movie Name: " + m1.movieName);
        System.out.println("Released Year: " + m1.releasedYear);
        System.out.println("Ticket Price: " + m1.ticketPrice);

        System.out.println();

        System.out.println("Movie 2 Details");
        System.out.println("Movie Name: " + m2.movieName);
        System.out.println("Released Year: " + m2.releasedYear);
        System.out.println("Ticket Price: " + m2.ticketPrice);

        System.out.println();

        System.out.println("Movie 3 Details");
        System.out.println("Movie Name: " + m3.movieName);
        System.out.println("Released Year: " + m3.releasedYear);
        System.out.println("Ticket Price: " + m3.ticketPrice);
    }
}