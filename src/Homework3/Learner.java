package Homework3;

public class Learner extends Person {
    private int studentId;

    public Learner(String name, int age, int studentId) {
        super(name, age);
        this.studentId = studentId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public void study(){
        System.out.println("I am studying ! ");
    }
}
