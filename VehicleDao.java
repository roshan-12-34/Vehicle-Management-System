package com.vehicle.dao; import java.util.List;
import com.vehicle.model.Vehicle; public interface VehicleDAO {
boolean addVehicle(Vehicle vehicle); List<Vehicle> getAllVehicles();
boolean updateVehicle(Vehicle vehicle); boolean deleteVehicle(int id);
Vehicle getVehicleById(int id);
}

