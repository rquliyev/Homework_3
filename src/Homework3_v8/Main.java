package Homework3_v8;

public class Main {
    static void main() {
//        Vehicle car = new Car("M5","BMW");
//        Vehicle moto = new Motorcycle("Ninja","Kawasaki");
//        Vehicle electro = new ElectricCar("Prius","Toyota");
//
//        car.displayInfo();
//        car.startEngine();
//        System.out.println("********");
//        moto.displayInfo();
//        moto.startEngine();
//        System.out.println("********");
//        electro.displayInfo();
//        electro.startEngine();
//
//        Garage garage1 = new Garage();
//        Garage garage2 = new Garage();
//        Garage garage3 = new Garage();
//        garage1.serviceVehicle(car);
//        System.out.println("********");
//        garage2.serviceVehicle(moto);
//        System.out.println("********");
//        garage3.serviceVehicle(electro);


        int day = 6;
        String dayType = switch(day) {
            case 1,2,3,4,5 -> "Work Day";
            case 6,7 ->"Weekend";
            default -> "Wrong day";
        };
        System.out.println(dayType);


    }
}
