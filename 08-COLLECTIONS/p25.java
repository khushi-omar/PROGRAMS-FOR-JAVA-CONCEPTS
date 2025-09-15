//LINKED LIST
// Program 25: Demonstrating LinkedList in Java
//
// LinkedList is a part of Java’s Collections framework that stores elements as a doubly linked list.
// It allows dynamic insertion, deletion, and retrieval of elements efficiently.
// Elements can be added/removed at the beginning, end, or a specific position.



import java.util.*;
public class p25 {
    public static void main(String[] args) {
        LinkedList<String> ls= new LinkedList<>();

        ls.add("RED");
        ls.add("GREEN");
        ls.addFirst("PURPLE");
        ls.addLast("PINK");
        ls.add("BLUE");
        System.out.println("LinkedList = " + ls);

        System.out.println("Word = " + ls.get(2));
        System.out.println("Word = " + ls.getFirst());
        System.out.println("Word = " + ls.getLast());

        ls.set(3,"LAVENDER");
        System.out.println("New List = " + ls);

        ls.remove(4);
        ls.removeFirst();   
        ls.removeLast();    
        System.out.println("After removals = " + ls);

        System.out.println("Size = " + ls.size());

       
        if (ls.contains("BLUE"))
            System.out.println("Found BLUE");
        else
            System.out.println("BLUE not found");

   
        Collections.sort(ls);
        System.out.println("Sorted = " + ls);

        Collections.reverse(ls);
        System.out.println("Reversed = " + ls);
        
    }
}
