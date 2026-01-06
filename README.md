# Simple Java OOP Demo

This small demo shows: **Encapsulation**, **Inheritance**, **Polymorphism**, and **Abstraction**.

Files:
- `src/oopdemo/Animal.java` (abstract base class, encapsulated fields)
- `src/oopdemo/Dog.java` (extends `Animal`, implements `Pet`)
- `src/oopdemo/Cat.java` (extends `Animal`, implements `Pet`)
- `src/oopdemo/Pet.java` (interface)
- `src/oopdemo/Main.java` (example runner)

Compile and run (Windows):

1. Compile:
   javac -d out src\oopdemo\*.java
2. Run:
   java -cp out oopdemo.Main

Expected output (sample):

=== Animals info ===
Dog{name='Rex', age=3}
Rex is eating.
Rex says: Woof!
Rex is playing fetch.

Cat{name='Mittens', age=2}
Mittens is eating.
Mittens says: Meow!
Mittens is batting a toy.

Rex is playing fetch.
Rex plays with ball.
Failed to set age: Age cannot be negative
