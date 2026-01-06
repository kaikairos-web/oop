package oopdemo;

public class Main {
    public static void main(String[] args) {
        Animal[] animals = new Animal[] {
            new Dog("Rex", 3),
            new Cat("Mittens", 2)
        };

        System.out.println("=== Animals info ===");
        for (Animal a : animals) {
            System.out.println(a);        // uses encapsulated fields via toString
            a.eat();                     // concrete method from abstract class
            a.makeSound();               // runtime polymorphism (overridden)
            if (a instanceof Pet) {
                Pet p = (Pet) a;        // interface polymorphism
                p.play();
            }
            System.out.println();
        }

        // Demonstrate overloading (compile-time polymorphism)
        Dog rex = new Dog("Rex", 3);
        rex.play();
        rex.play("ball");

        // Encapsulation: validation in setter
        try {
            rex.setAge(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("Failed to set age: " + e.getMessage());
        }
    }
}
