package com.tka.jdbc.pojo;

import java.util.Scanner;

import lombok.Data;

@Data
public class Car extends Vehicle{
	private String carModel;
    private int numberOfDoors;
    
    
    public void acceptCarInfo() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Vehicle ID: ");
		setVehicleId(sc.nextInt());
		System.out.println("Enter Vehicle Type: ");
		setVehicleType(sc.next());
		System.out.println("Enter Car Brand: ");
		setVehicleBrand(sc.next());
		System.out.println("Enter Car Colour: ");
		setVehicleColour(sc.next());
		System.out.println("Enter Car Price: ");
		setVehiclePrice(sc.nextDouble());
		System.out.println("Enter Car Fuel Type: ");
		setFuelType(sc.next());
		System.out.println("Enter Car Model: ");
		setCarModel(sc.next());
		System.out.println("Enter Car Number of Doors: ");
		setNumberOfDoors(sc.nextInt());
    }
}
