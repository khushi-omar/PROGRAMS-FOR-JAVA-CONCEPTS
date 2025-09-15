// A class is a blueprint that defines properties and behaviors of objects.
// An object is an instance of a class, created using the new keyword.
// Methods inside a class define the actions an object can perform.
// Multiple objects can be created from the same class, each with its own data.
// This program demonstrates creating objects and calling methods with parameters.

//Demonstrating Classes and Objects in Java

public class p1 {

    void display(String name, int price) {
        System.out.println("Name = " + name + ", Price = " + price);
    }

    public static void main(String[] args) {
        p1 obj1 = new p1();
        p1 obj2 = new p1();

        obj1.display("Ford", 200000);
        obj2.display("MG Hector", 1500000);
    }
}
