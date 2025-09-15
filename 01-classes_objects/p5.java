// Program 5: Demonstrating 'final' Keyword in Java
//
// When a variable is declared 'final', its value can only be assigned once. 
// After initialization, the value cannot be changed or reassigned.
// A 'final' method cannot be overridden in subclasses.
// A 'final' class cannot be extended.


public class p5 {
    final int speed=200;

    int count=0;

    final void display(){
        System.out.println("speed limit= "+speed);
    }

    void printcount(){
        System.out.println("speed curr= "+count++);
    }

    public static void main(String args[]){
        p5 obj1=new p5();
        p5 obj2=new p5();

        obj1.display();
        obj2.printcount();
    }
}
