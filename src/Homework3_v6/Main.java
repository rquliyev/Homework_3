package Homework3_v6;

public class Main {
    static void main() {
        Employee dev = new Developer("Rauf",1000);
        Employee des = new Designer("Ziya",900);
        Employee man = new Manager("Mahammad",2000);
        dev.calculateBonus(100);
        dev.displayInfo();
        System.out.println("***********");
        des.calculateBonus(100);
        des.displayInfo();
        System.out.println("***********");
        man.calculateBonus(500);
        man.displayInfo();
    }
}
