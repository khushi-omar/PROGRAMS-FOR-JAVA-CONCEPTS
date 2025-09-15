// SIMPLE TRY CATCH BLOCK
// Program 17: Demonstrating Simple Try-Catch-Finally in Java
//
// Exception handling in Java ensures that runtime errors do not crash the program.
// - The try block contains code that might throw an exception.
// - The catch block handles the exception if it occurs.
// - The finally block always executes (whether an exception occurs or not), 



public class p17 {
    public static void main(String[] args) {
        try{
    int a =10;
    int b=0;
    int c=a/b;
    System.out.println("result = "+ c);
    }
    catch(ArithmeticException e){
            System.out.println("Error: Division by zero is not allowed.");
        }
    finally {
            System.out.println("Finally block always executes (closing resources, etc).");
        }
    System.out.println("Program still runs");
    }
}
