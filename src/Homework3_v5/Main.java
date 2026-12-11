package Homework3_v5;

public class Main {
    static void main() {
            Shape circle = new Circle(4);
            Shape rectangle = new Rectangle(5,10);
            Shape triangle = new Triangle(5,10);

            circle.calculateArea();
            rectangle.calculateArea();
            triangle.calculateArea();

        System.out.println("Circle's area : " + circle.area);
        System.out.println("Rectangle's area : " + rectangle.area);
        System.out.println("Triangle's area : " + triangle.area);
    }
}
