package oopdemo;

public class Dog extends Animal implements Pet {
    public Dog(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Woof!");
    }

    // Polymorphism (compile-time via overloading)
    public void play() {
        System.out.println(getName() + " is playing fetch.");
    }

    public void play(String toy) {
        System.out.println(getName() + " plays with " + toy + ".");
    }
}
