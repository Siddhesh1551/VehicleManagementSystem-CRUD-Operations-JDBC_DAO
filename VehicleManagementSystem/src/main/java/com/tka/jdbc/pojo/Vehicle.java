package com.tka.jdbc.pojo;

import java.util.List;

import lombok.Data;

@Data
public class Vehicle {
	private int vehicleId;
	private String vehicleType;
	private String vehicleBrand;
	private String vehicleColour;
	private double vehiclePrice;
	private String fuelType;
	
	
	public static void printVehicleList(List<Vehicle> vehicleList) {
		vehicleList.stream().forEach(s->System.out.println(s));
	}
}
