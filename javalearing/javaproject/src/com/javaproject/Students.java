package com.javaproject;

class Students {

    // Variables using non-primitive data types
    Integer studentId;
    String studentName;
    Character gender;
    String branchName;
    String collegeName;

    // Method to display student details
    void displayStudentDetails() {
        System.out.println("Student ID     : " + studentId);
        System.out.println("Student Name   : " + studentName);
        System.out.println("Gender         : " + gender);
        System.out.println("Branch Name    : " + branchName);
        System.out.println("College Name   : " + collegeName);
        System.out.println("-----------------------------");
    }

    public static void main(String[] args) {

        // First student
        Students s1 = new Students();
        s1.studentId = 101;
        s1.studentName = "Rahul";
        s1.gender = 'M';
        s1.branchName = "CSE";
        s1.collegeName = "ABC Engineering College";

        // Second student
        Students s2 = new Students();
        s2.studentId = 10;
        s2.studentName = "Nithin sai";
        s2.gender = 'm';
        s2.branchName = "AIML";
        s2.collegeName = "kalasalingam university";

        // Display details
        s1.displayStudentDetails();
        s2.displayStudentDetails();
    }
}
