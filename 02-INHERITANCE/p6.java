
// Program 6: Demonstrating Single Inheritance in Java
//
// Inheritance allows one class (child) to acquire the properties and behaviors of another class (parent).
// Single Inheritance means a child class inherits from one parent class.
// The child class can use parent class methods directly and also define its own methods.


public class p6 {
    void eat(){
        System.out.println("the dog eats");
    }
    void speak(){
        System.err.println("the dog barks");
    }
}
class animal extends p6{
    void isanimal(){
        System.out.println("its a dog");
    }

    public static void main(String args[]){
        animal obj=new animal();
        obj.isanimal();
        obj.speak();
        obj.eat();
    }
}

//javac p6.java
//java animal