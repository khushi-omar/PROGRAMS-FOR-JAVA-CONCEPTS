// Program 13: Demonstrating Single Interface Implementation in Java
//
// An interface in Java is a blueprint of a class that contains only abstract methods 
// (methods without a body). A class implements an interface to provide concrete 
// behavior for those methods. This supports abstraction and multiple inheritance.


interface parent {
    void eat();
    void sound();
}

class p13 implements parent{
    void animal(){
        System.out.println("animal is dog");
    }
    public void eat(){
        System.out.println("Dog eats");
    }
    public void sound(){
        System.out.println("dog barks");
    }
    public static void main(String[] args) {
        p13 obj=new p13();
        obj.animal();
        obj.eat();
        obj.sound();
    }
}
