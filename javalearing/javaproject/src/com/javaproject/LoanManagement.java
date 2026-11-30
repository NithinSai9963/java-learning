package com.javaproject;

class LoanManagement {

    
    String customerName;
    double loanAmount;
    double interestRate;
    int loanTenure;

 
    double calculateInterest(double loanAmount, double interestRate) {
        double interest = (loanAmount * interestRate * loanTenure) / 100;
        return interest;
    }
    double calculateTotalAmount(double interest) {
        double totalAmount = loanAmount + interest;
        return totalAmount;
    }
    double calculateMonthlyEMI(double totalPayableAmount, int loanTenure) {
        int totalMonths = loanTenure * 12;
        double monthlyEMI = totalPayableAmount / totalMonths;
        return monthlyEMI;
    }
    void displayLoanSummary(double interest, double totalAmount, double emi) {
        System.out.println("LOAN AMOUNT");
        System.out.println("Customer Name       : " + customerName);
        System.out.println("Loan Amount         : Rs. " + loanAmount);
        System.out.println("Interest Rate       : " + interestRate + "%");
        System.out.println("Loan Tenure         : " + loanTenure + " Years");
        System.out.println("Calculated Interest : Rs. " + interest);
        System.out.println("Total Amount Payable: Rs. " + totalAmount);
        System.out.println("Monthly EMI         : Rs. " + emi);
    }
    public static void main(String[] args) {
        LoanManagement loan1 = new LoanManagement();
        loan1.customerName = "Nithin sai";
        loan1.loanAmount = 500000;
        loan1.interestRate = 8.5;
        loan1.loanTenure = 5;
        double interest1 = loan1.calculateInterest(
                loan1.loanAmount,
                loan1.interestRate
        );

        double totalAmount1 = loan1.calculateTotalAmount(interest1);
        double emi1 = loan1.calculateMonthlyEMI(
                totalAmount1,
                loan1.loanTenure
        );

        loan1.displayLoanSummary(
                interest1,
                totalAmount1,
                emi1
        );
        LoanManagement loan2 = new LoanManagement();

        loan2.customerName = "sai nithin";
        loan2.loanAmount = 1000000;
        loan2.interestRate = 9.25;
        loan2.loanTenure = 10;
        double interest2 = loan2.calculateInterest(
                loan2.loanAmount,
                loan2.interestRate
        );
        double totalAmount2 = loan2.calculateTotalAmount(interest2);
        double emi2 = loan2.calculateMonthlyEMI(
                totalAmount2,
                loan2.loanTenure
        );

        loan2.displayLoanSummary(
                interest2,
                totalAmount2,
                emi2
        );
    }
}