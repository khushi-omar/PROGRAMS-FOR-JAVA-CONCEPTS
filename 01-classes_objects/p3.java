// Program 3: Demonstrating Static Members in Java

// Static variables belong to the class, not individual objects, so all objects share the same value.
// Static methods can be called directly using the class name, without creating an object.
// Static members are useful for values that should be common across all objects (e.g., counters).


public class p3 {
    String name;
    int age;
    static int count=0;

    p3(){  
        name="khushi";
        age=0;
        count++;
    }
    p3(String s, int a){   
        name=s;
        age=a;
        count++;
    }
    p3(p3 c){
        name=c.name;
        age=c.age;
        count++;
    }
    void display(){
        System.out.println("name= "+name+", age= "+age);
    }
    static void printcount(){
        System.out.println("total = "+count);
    }

    public static void main(String args[]){
        p3 obj1= new p3();
        p3 obj2= new p3("Charvi",21);
        p3 obj3= new p3(obj2);
        System.out.println("default constructor value:");
        obj1.display();
        System.out.println("parametrizes value:");
        obj2.display();
        System.out.println(" copy value:");
        obj3.display();

        p3.printcount();

    }
}


