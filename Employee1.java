package com.codegnan.oopexamples;

import java.util.Scanner;

class Employee1 {
	    // Instance variables
	    int empId;
	    String name;
	    double salary;
	    int experience;

	    // Constructor 1: Default constructor
	    Employee1() {
	        this(0, "Unknown", 0.0, 0); // Calls parameterized constructor
	    }

	    // Constructor 2: Parameterized constructor
	    Employee1(int empId, String name, double salary, int experience) {
	        this.empId = empId;
	        this.name = name;
	        this.salary = salary;
	        this.experience = experience;
	    }

	    // Method to calculate bonus
	    double calculateBonus() {
	        double bonus = 0.0;
	        if (this.experience < 3) {
	            bonus = 0.05 * this.salary;
	        } else if (this.experience <= 7) {
	            bonus = 0.10 * this.salary;
	        } else {
	            bonus = 0.15 * this.salary;
	        }
	        return bonus;
	    }

	    // Method to display employee details
	    void displayDetails() {
	        System.out.println("Employee Details:");
	        System.out.println("ID: " + this.empId);
	        System.out.println("Name: " + this.name);
	        System.out.println("Salary: " + this.salary);
	        System.out.println("Experience: " + this.experience);
	        System.out.println("Bonus: " + this.calculateBonus());
	    }

	    // Main method
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        int empId = sc.nextInt();
	        String name = sc.next();
	        double salary = sc.nextDouble();
	        int experience = sc.nextInt();

	        // Create employee object using parameterized constructor
	        Employee1 emp = new Employee1(empId, name, salary, experience);
	        emp.displayDetails();

	        sc.close();
	}
}
