package Homework3_v8;

public class ElectricCar extends Vehicle{

    public ElectricCar(String model, String brand) {
        super(model, brand);
    }

    @Override
    public void startEngine() {
        System.out.println("Electric car's engine has started ! ");
    }
}
