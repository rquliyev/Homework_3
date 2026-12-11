package Homework3_v8;

public class Car extends Vehicle{

    public Car(String model, String brand) {
        super(model, brand);
    }

    @Override
    public void startEngine() {
        System.out.println("Car's engine has started ! ");
    }
}
