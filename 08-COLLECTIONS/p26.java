//HASH SET
// Program 26: Demonstrating HashSet in Java
//
// HashSet is part of Java's Collections framework that stores unique elements only.
// It does not maintain insertion order and ignores duplicates.
// Useful for storing elements where uniqueness is required.
// Supports basic operations like add, remove, contains, and iteration.



import java.util.*;
public class p26 {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>();

        // Adding elements (duplicates ignored)
        set.add("DOG");
        set.add("CAT");
        set.add("COW");
        set.add("CAT"); // duplicate

        System.out.println("HashSet = " + set);

        // Check contains
        System.out.println("Contains DOG? " + set.contains("DOG"));

        // Remove element
        set.remove("COW");
        System.out.println("After removal = " + set);

        // Iterating
        System.out.println("Iterating HashSet:");
        for (String animal : set) {
            System.out.println(animal);
        }

        // Size
        System.out.println("Size = " + set.size());
    }
}
