// Program 7: Demonstrating Multilevel Inheritance in Java
//
// In multilevel inheritance, a class is derived from another derived class, 
// forming a chain of inheritance (Grandparent → Parent → Child).
// Each child class inherits features from its parent and can also add its own features.

public class p7 {
    void name(){
        System.out.println("khushi");
    }

}
class age extends p7{
    void isage(){
        System.out.println("20");
    }
}

class student extends age{
    void isstudent(){
        System.out.println("is a student");
    }
    public static void main(String args[]){
        student obj= new student();

        obj.name();
        obj.isage();
        obj.isstudent();
    }
}

