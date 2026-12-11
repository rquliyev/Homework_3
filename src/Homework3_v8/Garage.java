package Homework3_v8;

public class Garage {
    public void serviceVehicle(Vehicle vehicle){
        vehicle.displayInfo();
        vehicle.startEngine();
        System.out.println("Vehicle has been passed through the service");

    }
}
