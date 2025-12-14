package LinkedList;


//LINKEDLIST METHODS

import java.util.LinkedList;

public class Demo02 {

    public static void main(String[] args) {

        // ✅ Using RAW LinkedList (allows heterogeneous data)
        LinkedList ll = new LinkedList();


        // ✅ 1) addFirst( ) → Adds element at the beginning
        ll.addFirst("A");

        // ✅ 2) addLast( ) → Adds element at the end
        ll.addLast("B");
        ll.addLast("C");

        System.out.println("Initial List: " + ll);   // [A, B, C]


        // ✅ 3) getFirst( ) → Returns first element (no removal)
        System.out.println("getFirst(): " + ll.getFirst());   // A

        // ✅ 4) getLast( ) → Returns last element (no removal)
        System.out.println("getLast(): " + ll.getLast());     // C


        // ✅ 5) removeFirst( ) → Removes first element
        ll.removeFirst();   // removes A
        System.out.println("After removeFirst: " + ll);   // [B, C]

        // ✅ 6) removeLast( ) → Removes last element
        ll.removeLast();    // removes C
        System.out.println("After removeLast: " + ll);    // [B]


        // ✅ 7) peek( ) → Returns first element (null if empty)
        System.out.println("peek(): " + ll.peek());   // B


        // ✅ 8) poll( ) → Returns & removes first element (null if empty)
        System.out.println("poll(): " + ll.poll());   // B
        System.out.println("After poll: " + ll);      // []


        // Adding new values to test more methods
        ll.add("X");
        ll.add("Y");
        ll.add("Z");    // ll = [X, Y, Z]


        // ✅ 9) offer( ) → Adds at end (Queue style)
        ll.offer("P");  // ll = [X, Y, Z, P]


        // ✅ 10) peekFirst( ) → Same as peek(), returns null if empty
        System.out.println("peekFirst(): " + ll.peekFirst());   // X

        // ✅ 11) peekLast( ) → Returns last element without removing
        System.out.println("peekLast(): " + ll.peekLast());     // P


        // ✅ 12) pollFirst( ) → Removes first element
        System.out.println("pollFirst(): " + ll.pollFirst());   // X
        System.out.println("After pollFirst: " + ll);           // [Y, Z, P]

        // ✅ 13) pollLast( ) → Removes last element
        System.out.println("pollLast(): " + ll.pollLast());     // P
        System.out.println("After pollLast: " + ll);            // [Y, Z]
    }
}
