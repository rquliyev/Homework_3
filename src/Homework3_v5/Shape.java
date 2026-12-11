package Homework3_v5;

public class Shape {
    protected double area;

    public Shape(double area) {
        this.area = area;
    }

    public Shape(){}

    public void calculateArea(){
        System.out.println("Calculating area...");
    }
}
