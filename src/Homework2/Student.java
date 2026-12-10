package Homework2;

public class Student {
    private String name;
    private int studentId;
    private int grade;

    public Student(String name, int studentId, int grade) {
        this.name = name;
        this.studentId = studentId;
        updateGrade(grade);
    }

    public String getName() {
        return name;
    }

    public int getStudentId() {
        return studentId;
    }

    public int getGrade() {
        return grade;
    }

    public void displayInfo(){
        System.out.println("Student's name : " + name);
        System.out.println("Student's ID : " + studentId);
        System.out.println("Student's grade : " + grade);
    }

    public boolean isPassed(){
        return grade>=50;
    }

    public void updateGrade(int newGrade){
        if (newGrade>=0 && newGrade<101){
            grade = newGrade;
        }
        else {
            System.out.println("Grade cannot less than zero or greater than 100 !");
        }
    }

    public String getGradeLetter(){
        return switch (grade/10) {
            case 10 ,9 -> "A";
            case 8 -> "B";
            case 7 -> "C";
            case 6 -> "D";
            default -> "F";
        };
    }
}
