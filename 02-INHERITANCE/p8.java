// Program 8: Demonstrating Hierarchical Inheritance in Java
//
// In hierarchical inheritance, multiple child classes inherit from a single parent class.
// Each child class gets access to the parent class methods and can also define its own methods.
// This allows sharing common functionality (from parent) across multiple child classes.


public class p8 {
    void name(){
        System.out.println("khushi");
    }

}
class istudent extends p8{
    void student(){
        System.out.println("khsuhi is student");
    }
}

class isteacher extends p8{
    void teacher(){
        System.out.println("khushi is teacher");
    }
    public static void main(String[] args) {
        isteacher obj =new isteacher();
        obj.name();
        obj.teacher();

        istudent obj2=new istudent();
        obj2.name();
        obj2.student();

    }
}
