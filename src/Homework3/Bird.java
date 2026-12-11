package Homework3;

public class Bird extends Animal{
    public Bird(String name){
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println("Bird makes no sound ! ");
    }
}
