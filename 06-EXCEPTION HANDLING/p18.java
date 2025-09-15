//MULTIPLE CATCH BLOCKS 
// Program 18: Demonstrating Multiple Catch Blocks in Java
//
// Multiple catch blocks allow a try block to handle different types of exceptions separately.
// The first catch block that matches the exception type is executed.
// This helps provide specific error handling for different runtime issues.



public class p18 {
    public static void main(String[] args) {
        try{
            int arr[]={1,2,3};
            System.out.println(arr[6]);

            int res=2/0;
            System.out.println(res);

            String s = null;
            System.out.println(s.length());
        }

        catch(ArithmeticException e){
            System.out.println("Arithmetic exception");
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array Index Out Of Bounds Exception");
        }
        catch (NullPointerException e) {
            System.out.println("Error: Null object reference.");
        }
        catch(Exception e){
            System.out.println("General erros");
        }
        System.out.println("Program continues");
    
    }
}
