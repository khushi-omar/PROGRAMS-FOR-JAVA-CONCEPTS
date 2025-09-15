// Program 2: Demonstrating Constructors in Java

// A constructor is a special method used to initialize objects.
// Default constructor sets default values when no arguments are passed.
// Parameterized constructor allows initialization with specific values.
// Copy constructor creates a new object by copying values from another object.

public class p2 {
    String name;
    int age;

    p2(){  //default constructor
        name="khushi";
        age=0;
    }
    p2(String s, int a){   //parametrized constructor
        name=s;
        age=a;
    }
    p2(p2 c){
        name=c.name;
        age=c.age;
    }
    void display(){
        System.out.println("name= "+name+", age= "+age);
    }
    public static void main(String args[]){
        p2 obj1= new p2();
        p2 obj2= new p2("Charvi",21);
        p2 obj3= new p2(obj2);
        System.out.println("default constructor value:");
        obj1.display();
        System.out.println("parametrizes value:");
        obj2.display();
        System.out.println(" copy value:");
        obj3.display();

    }
}
