package com.codegnan.oopexamples;

	import java.util.Scanner;

	class Loan {
	    // Instance variables
	    int loanId;
	    String customerName;
	    double loanAmount;
	    String loanType;

	    // Default constructor
	    Loan() {
	        this(0, "Unknown", 0.0, "None"); // Constructor chaining
	    }

	    // Parameterized constructor
	    Loan(int loanId, String customerName, double loanAmount, String loanType) {
	        this.loanId = loanId;
	        this.customerName = customerName;
	        this.loanAmount = loanAmount;
	        this.loanType = loanType;
	    }

	    // Method to calculate total amount payable
	    double calculateTotalPayable() {
	        double interestRate = 0.0;

	        if (this.loanType.equalsIgnoreCase("Home")) {
	            interestRate = 8.0;
	        } else if (this.loanType.equalsIgnoreCase("Car")) {
	            interestRate = 9.0;
	        } else if (this.loanType.equalsIgnoreCase("Personal")) {
	            interestRate = 11.0;
	        }

	        double total = this.loanAmount + (this.loanAmount * interestRate / 100);
	        return total;
	    }

	    // Method to display loan details
	    void displayDetails() {
	        System.out.println("Loan Details:");
	        System.out.println("Loan ID: " + this.loanId);
	        System.out.println("Customer Name: " + this.customerName);
	        System.out.println("Loan Amount: " + this.loanAmount);
	        System.out.println("Loan Type: " + this.loanType);
	        System.out.println("Total Payable: " + this.calculateTotalPayable());
	    }

	    // Main method
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        int loanId = sc.nextInt();
	        String customerName = sc.next();
	        double loanAmount = sc.nextDouble();
	        String loanType = sc.next();

	        // Creating object using parameterized constructor
	        Loan loan = new Loan(loanId, customerName, loanAmount, loanType);
	        loan.displayDetails();

	        sc.close();
	    }
	}