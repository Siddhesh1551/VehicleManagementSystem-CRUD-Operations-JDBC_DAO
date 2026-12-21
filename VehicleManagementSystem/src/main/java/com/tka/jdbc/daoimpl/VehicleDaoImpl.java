package com.tka.jdbc.daoimpl;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import com.tka.jdbc.dao.VehicleDao;
import com.tka.jdbc.pojo.Bike;
import com.tka.jdbc.pojo.Car;
import com.tka.jdbc.pojo.Vehicle;

public class VehicleDaoImpl implements VehicleDao {
	private static String driverClass = null;
	private static String databaseUrl = null;
	private static String databaseName = null;
	private static String databaseUsername = null;
	private static String databasePassword = null;
	private static Connection connection = null;
	private static Statement statement = null;
	private static ResultSet resultSet = null;
	private static PreparedStatement preparedStatement = null;

	public VehicleDaoImpl() {
		readDatabaseFile();
	}

	public void readDatabaseFile() {
		Properties properties = new Properties();
		FileInputStream fileInputStream = null;
		try {
			fileInputStream = new FileInputStream("db_info.properties");
			properties.load(fileInputStream);
			driverClass = properties.getProperty("driverClass");
//			System.out.println("driverClass: "+driverClass);
			databaseUrl = properties.getProperty("databaseUrl");
//			System.out.println("databaseUrl: "+databaseUrl);
			databaseName = properties.getProperty("databaseName");
//			System.out.println("databaseName: "+databaseName);
			databaseUsername = properties.getProperty("databaseUsername");
//			System.out.println("databaseUsername: "+databaseUsername);
			databasePassword = properties.getProperty("databasePassword");
//			System.out.println("databasePassword: "+databasePassword);
		} catch (FileNotFoundException e) {
			System.out.println(e);
		} catch (IOException e) {
			System.out.println(e);
		}
	}

	// close connection
	private void closeConnection() {
		try {
			if (statement != null)
				statement.close();	
			if (resultSet != null)
				resultSet.close();
			if (connection != null)
				connection.close();
			if (preparedStatement != null)
				preparedStatement.close();
		} catch (SQLException e) {
			System.out.println(e);
		} catch (NullPointerException e) {
			System.out.println(e);		
		}
	}

	// open connection
	private void openConnection() {
		readDatabaseFile();
		try {
			Class.forName(driverClass);
			connection = DriverManager.getConnection(databaseUrl + databaseName, databaseUsername, databasePassword);
//			System.out.println("Open Connection");
		} catch (ClassNotFoundException e) {
			System.out.println(e);
		} catch (SQLException e) {
			System.out.println(e);
		}
	}

	@Override
	public void addVehicle(Vehicle vehicle) {
		if (vehicle instanceof Car) {
			Car car = (Car) vehicle;
			String query = "INSERT INTO vehicle "
					+ "(vehicleId, vehicleType, vehicleBrand, vehicleColour, vehiclePrice, "
					+ "fuelType, carModel, numberOfDoors) " + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
			try {
				openConnection();
				preparedStatement = connection.prepareStatement(query);
				preparedStatement.setInt(1, car.getVehicleId());
				preparedStatement.setString(2, car.getVehicleType());
				preparedStatement.setString(3, car.getVehicleBrand());
				preparedStatement.setString(4, car.getVehicleColour());
				preparedStatement.setDouble(5, car.getVehiclePrice());
				preparedStatement.setString(6, car.getFuelType());
				preparedStatement.setString(7, car.getCarModel());
				preparedStatement.setInt(8, car.getNumberOfDoors());
				int row = preparedStatement.executeUpdate();
				if (row > 0) {
					System.out.println("Data is inserted");
				} else {
					System.out.println("Data is not inserted");
				}
			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				closeConnection();
			}
		} else if (vehicle instanceof Bike) {
			Bike bike = (Bike) vehicle;
			String query = "INSERT INTO vehicle "
					+ "(vehicleId, vehicleType, vehicleBrand, vehicleColour, vehiclePrice, "
					+ "fuelType, bikeModel, engineCC) " + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
			try {
				openConnection();
				preparedStatement = connection.prepareStatement(query);
				preparedStatement.setInt(1, bike.getVehicleId());
				preparedStatement.setString(2, bike.getVehicleType());
				preparedStatement.setString(3, bike.getVehicleBrand());
				preparedStatement.setString(4, bike.getVehicleColour());
				preparedStatement.setDouble(5, bike.getVehiclePrice());
				preparedStatement.setString(6, bike.getFuelType());
				preparedStatement.setString(7, bike.getBikeModel());
				preparedStatement.setInt(8, bike.getEngineCC());
				int row=preparedStatement.executeUpdate();
				if (row > 0) {
					System.out.println("Data is inserted");
				} else {
					System.out.println("Data is not inserted");
				}
			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				closeConnection();
			}
		} else {
		    System.out.println("Invalid vehicle type. Only Car and Bike are supported.");
		}
	}

	@Override
	public void deleteVehicle(int vehicleId) {
		String query="delete from vehicle where vehicleId=?";
		try {
			openConnection();
			preparedStatement=connection.prepareStatement(query);
			preparedStatement.setInt(1, vehicleId);
			int row=preparedStatement.executeUpdate();
			if(row>0) {
				System.out.println("Data is Deleted");
			}
			else {
				System.out.println("Data is not Deleted");
			}
		} catch(SQLException e) {
			System.out.println(e);
		} finally {
			closeConnection();
		}
		
	}

	@Override
	public void updateVehiclePrice(int vehicleId, double vehiclePrice) {
		String query="update vehicle set vehiclePrice=? where vehicleId=?";
		try {
			openConnection();
			preparedStatement=connection.prepareStatement(query);
			preparedStatement.setDouble(1, vehiclePrice);
			preparedStatement.setInt(2, vehicleId);
			int row=preparedStatement.executeUpdate();
			if(row>0) {
				System.out.println("Data is Updated");
			}
			else {
				System.out.println("Data is not updated");
			}
		} catch(SQLException e) {
			System.out.println(e);
		} finally {
			closeConnection();
		}
	}

	@Override
	public List<Vehicle> getAllVehicles() {
		List<Vehicle> vehicleList = new ArrayList<>();
		String query = "SELECT * FROM vehicle";
	    try {
	        openConnection();
	        preparedStatement = connection.prepareStatement(query);
	        resultSet = preparedStatement.executeQuery();

	        while (resultSet.next()) {
	            String type = resultSet.getString("vehicleType");
	            Vehicle vehicle;
	            if (type.equalsIgnoreCase("Car")) {
	                Car car = new Car();
	                car.setCarModel(resultSet.getString("carModel"));
	                car.setNumberOfDoors(resultSet.getInt("numberOfDoors"));
	                vehicle = car;
	            } else if (type.equalsIgnoreCase("Bike")) {
	                Bike bike = new Bike();
	                bike.setBikeModel(resultSet.getString("bikeModel"));
	                bike.setEngineCC(resultSet.getInt("engineCC"));
	                vehicle = bike;
	            } else {
	                continue;
	            }
	            vehicle.setVehicleId(resultSet.getInt("vehicleId"));
	            vehicle.setVehicleType(type);
	            vehicle.setVehicleBrand(resultSet.getString("vehicleBrand"));
	            vehicle.setVehicleColour(resultSet.getString("vehicleColour"));
	            vehicle.setVehiclePrice(resultSet.getDouble("vehiclePrice"));
	            vehicle.setFuelType(resultSet.getString("fuelType"));
	            vehicleList.add(vehicle);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        closeConnection();
	    }
	    return vehicleList;
	}
	
	

}
