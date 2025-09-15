
// Program 20: Demonstrating User-Defined Exceptions in Java
//
// Java allows creating custom exceptions by extending the Exception class.
// User-defined exceptions provide meaningful messages for specific application logic.
// The 'throw' keyword is used to explicitly throw the custom exception.

class MyException extends Exception {
    public MyException(String message) {
        super(message);
    }
}

public class p20 {
    static void validate(int age) throws MyException {
        if (age < 18) {
            throw new MyException("Custom Exception: Age must be 18 or above");
        } else {
            System.out.println("Valid age");
        }
    }

    public static void main(String[] args) {
        try {
            validate(16);
        } catch (MyException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}