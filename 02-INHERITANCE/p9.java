// Program 9: Demonstrating Multiple Inheritance in Java (via Interfaces)
//
// Java does not support multiple inheritance through classes (to avoid ambiguity, known as the "Diamond Problem").
// Instead, Java allows a class to inherit from one class and implement multiple interfaces.
// Interfaces define a contract (methods without body) that must be implemented by the class.


interface Pet {
    void play();
}

class Animal {
    void eat() {
        System.out.println("Animal eats food.");
    }
}

class Dog extends Animal implements Pet {
    public void play() {
        System.out.println("Dog plays fetch.");
    }
}

class Cat extends Animal implements Pet {
    public void play() {
        System.out.println("Cat plays with yarn.");
    }
}

public class p9 {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.eat();
        d.play();

        Cat c = new Cat();
        c.eat();
        c.play();
    }
}
