//Program 12: Demonstrating Operator Overloading with Different Data Types
//
// Method overloading allows multiple methods with the same name 
// but different parameter lists. 
// Here, `add` is overloaded to perform integer addition and string concatenation.


class MathOperation {
    
    int add(int a, int b) {
        return a + b;   //  + operator using method overloading
    }

    String add(String a, String b) {
        return a + b;  // works like string concatenation
    }
}

public class p12 {
    public static void main(String[] args) {
        MathOperation op = new MathOperation();

        System.out.println("Add ints: " + op.add(5, 10));       // 15
        System.out.println("Add strings: " + op.add("Hello ", "World")); // Hello World
    }
}
