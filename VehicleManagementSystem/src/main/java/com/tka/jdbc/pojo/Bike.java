package com.tka.jdbc.pojo;

import java.util.Scanner;

import lombok.Data;

@Data
public class Bike extends Vehicle {
	private String bikeModel;
    private int engineCC;
    
    public void acceptBikeInfo() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Vehicle ID: ");
		setVehicleId(sc.nextInt());
		System.out.println("Enter Vehicle Type: ");
		setVehicleType(sc.next());
		System.out.println("Enter Bike Brand: ");
		setVehicleBrand(sc.next());
		System.out.println("Enter Bike Colour: ");
		setVehicleColour(sc.next());
		System.out.println("Enter Bike Price: ");
		setVehiclePrice(sc.nextDouble());
		System.out.println("Enter Bike Fuel Type: ");
		setFuelType(sc.next());
		System.out.println("Enter Bike Model: ");
		setBikeModel(sc.next());
		System.out.println("Enter Bike EngineCC: ");
		setEngineCC(sc.nextInt());
    }
	
}
