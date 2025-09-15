//Program 16: Demonstrating Encapsulation in Java
//
// Encapsulation is the practice of restricting direct access to class fields 
// by declaring them private, and providing public getter and setter methods 
// to control access. 
// This improves security and maintains control over how data is modified.


class p16{
    private String name;
    private int age;

    public String getname(){
        return name;
    }
    public void setname(String name){
        this.name=name;
    }
    
    public int getage(){
        return age;
    }
    public void setage(int age){
        this.age=age;
    }
    public static void main(String[] args) {
        p16 obj=new p16();

        obj.setname("Khushi");
        System.out.println(obj.getname());

        obj.setage(20);
        System.out.println(obj.getage());
    }

}
