package com.tka.jdbc.dao;

import java.util.List;

import com.tka.jdbc.pojo.Vehicle;

public interface VehicleDao {
	public void addVehicle(Vehicle vehicle);
	public void deleteVehicle(int vehicleIdid);
	public void updateVehiclePrice(int vehicleId,double vehiclePrice);
	public List<Vehicle> getAllVehicles();


}

