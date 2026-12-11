package Homework3_v5;

public class Circle extends Shape{
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public void calculateArea() {
        area=Math.PI*radius*radius;
    }
}
