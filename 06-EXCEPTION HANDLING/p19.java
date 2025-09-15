//THROW AND THROWS
// Program 19: Demonstrating 'throw' and 'throws' in Java
//
// - The 'throw' keyword is used to explicitly throw an exception from a method or block.
// - The 'throws' keyword in a method declaration indicates the method might throw an exception.
// - The calling method must handle the exception using try-catch or propagate it further.


public class p19 {
    void checkAge(int age) throws Exception{
    if(age<18)
    throw new Exception("not eligible to vote");
    else
    System.out.println("eligible to vote");
    }
    public static void main(String[] args) {
        p19 obj=new p19();
        try{
        obj.checkAge(8);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        finally{
            System.out.println("Finally block executed");
        }
        System.out.println("end of the catch also working");
    }
}
