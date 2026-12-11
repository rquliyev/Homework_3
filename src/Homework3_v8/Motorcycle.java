package Homework3_v8;

public class Motorcycle extends Vehicle{

    public Motorcycle(String model, String brand) {
        super(model, brand);
    }

    @Override
    public void startEngine() {
        System.out.println("Motorcycle's engine has started ! ");
    }
}
