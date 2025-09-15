//HASHMAP
// Program 27: Demonstrating HashMap in Java
//
// HashMap is a part of Java's Collections framework that stores key-value pairs.
// Keys are unique, but values can be duplicated. It does not maintain order.
// Provides fast access, insertion, and deletion using keys.



import java.util.*;
public class p27 {
    public static void main(String[] args) {
        
    HashMap<Integer, String> map = new HashMap<>();

    map.put(1,"ONE");
    map.put(2,"TWO");
    map.put(3,"THREE");
    map.put(4,"FOUR");
    map.put(5,"FIVE");
    System.out.println("HashMap : " + map);

    // Access value
    System.out.println("Key 1 = " + map.get(1));

    // Remove entry
    map.remove(3);
    System.out.println("After removal = " + map);

    System.out.println("Contains key 2? " + map.containsKey(2));
    System.out.println("Contains value 'THREE'? " + map.containsValue("THREE"));

    //iterating 
        System.out.println("Iterating HashMap:");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // Size
        System.out.println("Size = " + map.size());
    
}
}
