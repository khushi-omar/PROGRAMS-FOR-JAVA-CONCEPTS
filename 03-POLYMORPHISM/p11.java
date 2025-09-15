// Program 11: Demonstrating Method Overriding (Runtime Polymorphism) in Java
//
// Polymorphism allows the same method to perform different actions based on the object.
// Method Overriding is a type of runtime polymorphism where a subclass provides 
// a specific implementation of a method already defined in the parent class.


class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
   
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {

    void sound() {
        System.out.println("Cat meows");
    }
}

public class p11 {
    public static void main(String[] args) {
        Animal a = new Dog();  // object of Dog
        a.sound();      // runtime decision

        Animal b = new Cat();  // object of Cat
        b.sound();      // runtime decision
    }
}
