//MULTIPLE INHERITANCE

// Program 14: Demonstrating Multiple Inheritance in Java using Interfaces
//
// In Java, a class cannot extend (inherit from) more than one class directly 
// (to avoid ambiguity, known as the "Diamond Problem").


interface car{
    void name();
}

interface truck{
    void company();
}

class p14 implements car,truck{
    public void name(){
        System.out.println("MG Hector");
    }
    public void company(){
        System.out.println("Mahindra");
    }
    public static void main(String[] args) {
        p14 obj=new p14();
        obj.name();
        obj.company();
    }
}