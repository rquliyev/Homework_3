package Homework3_v6;

public class Designer extends Employee{

    public Designer(String name, double salary) {
        super(name, salary);
    }

    @Override
    public void calculateBonus(double amount) {
        setSalary(getSalary()+amount);
        System.out.println("Salary + Bonus : " + getSalary());
    }
}
