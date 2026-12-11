package Homework3;

public class Student {
    private String name;
    private int age;
    private double grade;

    public Student(String name, int age, double grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;
    }
    public void study(){
        System.out.println(name + " is studying. ");
    }
    public void introduce(){
        System.out.println(name + " is " + age + " years old.");
    }
    public void displayGrade(){
        System.out.println(name + " s grade is " + grade + ".");
    }
}
