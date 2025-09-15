// Program 4: Demonstrating 'this' Keyword in Java
//
// The 'this' keyword in Java is a reference variable that refers to the current object instance.
// It is commonly used to distinguish between instance variables and local variables (like method parameters) 
// when they share the same name.


public class p4 {
    String name;
    int age;

    p4(String name,int age){
        this.name=name;
        this.age=age;
    }
    void display(){
        System.out.println("name= "+name+", age= "+age);
    }

    public static void main(String args[]){
        p4 obj1=new p4("khushi",21);
        p4 obj2=new p4("Charvi",21);

        obj1.display();
        obj2.display();
    }

}
