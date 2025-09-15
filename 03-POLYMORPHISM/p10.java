// Program 10: Demonstrating Method Overloading (Polymorphism) in Java
//
// Polymorphism means "many forms" – the same method can behave differently based on input.
// Method Overloading is a type of compile-time polymorphism where multiple methods 
// have the same name but different parameter lists (number or type of arguments).
// The compiler determines which method to call at compile time.
// method overloading: same name, different parameters


class p10 {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }
    public static void main(String[] args) {
        p10 calc = new p10();
        System.out.println("Add 2 ints: " + calc.add(10, 20));
        System.out.println("Add 3 ints: " + calc.add(10, 20, 30));
        System.out.println("Add 2 doubles: " + calc.add(5.5, 6.5));
    }
}
