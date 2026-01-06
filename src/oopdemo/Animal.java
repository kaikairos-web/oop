package oopdemo;

public abstract class Animal {
    private String name;
    private int age;

    public Animal(String name, int age) {
        setName(name);
        setAge(age);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) this.name = "Unknown";
        else this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0) throw new IllegalArgumentException("Age cannot be negative");
        this.age = age;
    }

    public void eat() {
        System.out.println(getName() + " is eating.");
    }

    // Abstraction: subclass must implement this
    public abstract void makeSound();

    @Override
    public String toString() {
        return String.format("%s{name='%s', age=%d}", this.getClass().getSimpleName(), getName(), getAge());
    }
}
