package com.codegnan.oopexamples;

	import java.util.Scanner;

	class Vehicle1 {
	    // Instance variables
	    String vehicleNo;
	    String brand;
	    double fuelConsumed;
	    double distanceTravelled;

	    // Default constructor
	    Vehicle1() {
	        this("Unknown", "Unknown", 0.0, 0.0); // Constructor chaining
	    }

	    // Parameterized constructor
	    Vehicle1(String vehicleNo, String brand, double fuelConsumed, double distanceTravelled) {
	        this.vehicleNo = vehicleNo;
	        this.brand = brand;
	        this.fuelConsumed = fuelConsumed;
	        this.distanceTravelled = distanceTravelled;
	    }

	    // Method to calculate mileage
	    double calculateMileage() {
	        if (this.fuelConsumed == 0) {
	            return 0.0; // Avoid division by zero
	        }
	        return this.distanceTravelled / this.fuelConsumed;
	    }

	    // Method to display vehicle details
	    void displayDetails() {
	        System.out.println("Vehicle Details:");
	        System.out.println("Vehicle No: " + this.vehicleNo);
	        System.out.println("Brand: " + this.brand);
	        System.out.println("Fuel Consumed: " + this.fuelConsumed);
	        System.out.println("Distance Travelled: " + this.distanceTravelled);
	        System.out.println("Mileage: " + this.calculateMileage() + " km/l");
	    }

	    // Main method
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        String vehicleNo = sc.next();
	        String brand = sc.next();
	        double fuelConsumed = sc.nextDouble();
	        double distanceTravelled = sc.nextDouble();

	        // Create vehicle object using parameterized constructor
	        Vehicle1 vehicle = new Vehicle1(vehicleNo, brand, fuelConsumed, distanceTravelled);
	        vehicle.displayDetails();

	        sc.close();
	    }
	}
