//ARRAY LIST
// Program 24: Demonstrating ArrayList in Java
//
// ArrayList is a resizable array implementation in Java from the Collections framework.
// It allows dynamic addition, removal, and access of elements.
// ArrayList maintains insertion order and allows duplicates.



import java.util.*;
public class p24 {
    public static void main(String[] args) {
        ArrayList<String> ls= new ArrayList<>();

        ls.add("MANGO");
        ls.add("APPLE");
        ls.add("GUAVA");
        ls.add("BANANA");
        ls.add("LICHI");

        System.out.println("ArrayList= "+ls);

        System.out.println(ls.get(1));
        
        ls.set(3,"PEAR");
        System.out.println("Replaced word= "+ls.get(3));

        ls.remove("Pear");
        System.out.println("New List= "+ ls);

        System.out.println(ls.size());

        if(ls.contains("LICHI"))
        System.out.println("Has Word");
        else
        System.out.println("Not Found");

        System.out.println("Previous = " + ls);
        Collections.sort(ls);
        System.out.println("After Sorting = "+ ls);

        Collections.reverse(ls);
        System.out.println("After Reversing = "+ls);
        
    }
}
