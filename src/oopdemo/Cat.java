package oopdemo;

public class Cat extends Animal implements Pet {
    public Cat(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Meow!");
    }

    @Override
    public void play() {
        System.out.println(getName() + " is batting a toy.");
    }
}
