package com.tka.jdbc;

import java.util.List;

import com.tka.jdbc.dao.VehicleDao;
import com.tka.jdbc.daoimpl.VehicleDaoImpl;
import com.tka.jdbc.pojo.Bike;
import com.tka.jdbc.pojo.Car;
import com.tka.jdbc.pojo.Vehicle;

public class MainClass {
	public static void main(String[] args) {
		
		VehicleDao vehicleDao=new VehicleDaoImpl();
		Car car=new Car();
//		car.acceptCarInfo();
//		vehicleDao.addVehicle(car);
		Bike bike=new Bike();
//		bike.acceptBikeInfo();
//		vehicleDao.addVehicle(bike);
		
//		vehicleDao.deleteVehicle(2);
		
//		vehicleDao.updateVehiclePrice(1, 6000000);
		
		List<Vehicle> vList=vehicleDao.getAllVehicles();
		Vehicle.printVehicleList(vList);
	}
}
