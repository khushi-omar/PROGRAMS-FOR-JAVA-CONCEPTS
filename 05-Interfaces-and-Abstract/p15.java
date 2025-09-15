// ABSTRACT CLASS AND METHODS
// Program 15: Demonstrating Abstract Classes and Methods in Java
//
// An abstract class is a class declared with the 'abstract' keyword. 
// It can have abstract methods (without a body) as well as concrete methods (with implementation). 
// Abstract classes cannot be instantiated directly; they are meant to be extended by subclasses. 



abstract class Shape {
    abstract void draw();   // abstract method
    void info() {           // concrete method
        System.out.println("This is a shape.");
    }
}

class Circle extends Shape {
    void draw() {
        System.out.println("Drawing a circle");
    }
}

public class p15 {
    public static void main(String[] args) {
        Shape s = new Circle();
        s.info();
        s.draw();
    }
}