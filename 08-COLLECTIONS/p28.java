// PRIORITY QUEUE
// Program 28: Demonstrating PriorityQueue in Java
//
// PriorityQueue is a part of Java's Collections framework that stores elements based on priority.
// By default, it implements a min-heap (smallest element at the head).
// You can use Collections.reverseOrder() to create a max-heap (largest element at the head).



import java.util.*;

public class p28 {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(); // min-heap (default)

        // Add elements
        pq.add(50);
        pq.add(10);
        pq.add(30);
        pq.add(20);

        System.out.println("PriorityQueue = " + pq);

        // Peek (check head element)
        System.out.println("Peek = " + pq.peek());

        // Poll elements (remove in priority order)
        System.out.println("Polling elements:");
        while (!pq.isEmpty()) {
            System.out.println(pq.poll());
        }

        // Max-heap version
        PriorityQueue<Integer> maxPQ = new PriorityQueue<>(Collections.reverseOrder());
        maxPQ.add(50);
        maxPQ.add(10);
        maxPQ.add(30);

        System.out.println("Max-Heap PriorityQueue = " + maxPQ);
    }
}
