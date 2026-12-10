package Homework2;

public class Main {
    static void main() {
        Student student1 = new Student("Ali",101,75);
        Student student2 = new Student("Sara",102,45);
        student1.displayInfo();
        System.out.println(student1.isPassed());
        System.out.println(student1.getGradeLetter());
        System.out.println("*******************");
        student2.displayInfo();
        System.out.println(student2.isPassed());
        System.out.println(student2.getGradeLetter());
        System.out.println("*******************");
        student2.updateGrade(65);
        student2.displayInfo();
        System.out.println(student2.isPassed());
        System.out.println(student2.getGradeLetter());


    }
}
