package com.javaproject;

public class Student {

    public static void main(String[] args) {

        // Student details
        String studentName = "Nithin Sai";
        byte age = 23;
        short admissionYear = 2022;
        int rollNumber = 40335;
        long mobileNumber = 9391522516L;
        float attendancePercentage = 85.5f;
        double totalFees = 800000;
        char grade = 'A';
        boolean passFailStatus = true;
        long studentId = 99220040335L;
        double feePaid = 800000.00;

        // Display details
        System.out.println("----- Student Details -----");
        System.out.println("Student Name       : " + studentName);
        System.out.println("Age                : " + age);
        System.out.println("Admission Year     : " + admissionYear);
        System.out.println("Roll Number        : " + rollNumber);
        System.out.println("Mobile Number      : " + mobileNumber);
        System.out.println("Attendance         : " + attendancePercentage + "%");
        System.out.println("Total Fees         : " + totalFees);
        System.out.println("Grade              : " + grade);
        System.out.println("Pass/Fail Status   : " + passFailStatus);
        System.out.println("Student ID         : " + studentId);
        System.out.println("Fee Paid           : " + feePaid);
    }
}
