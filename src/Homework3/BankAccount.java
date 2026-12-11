package Homework3;

public class BankAccount {
    private String owner;
    private double balance;

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        if (balance<0){
            throw new IllegalArgumentException("Balance cannot be negative ! ");
        }
        else {
            this.balance = balance;
        }

    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double d){
        if (d<=0){
            System.out.println("Deposit amount cannot be zero or negative ! ");
        }
        else {
            balance+=d;
        }
    }

    public void withdraw(double w ){
        if(w>balance){
            System.out.println("Withdrawal amount cannot be greater than balance");
        }
        else {
            balance=balance-w;
        }
    }
    public void displayBalance(){
        System.out.println("Owner : " + owner);
        System.out.println("Balance : " + balance);
    }
}
