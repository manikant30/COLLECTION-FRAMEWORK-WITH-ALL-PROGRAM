package ArrayDeque;

import java.util.ArrayDeque;

public class Demo01 {

    public static void main(String[] args) {

        // ✅ Creating ArrayDeque (Raw Type – as you requested)
        ArrayDeque ll = new ArrayDeque();

        // ---------------------------------------------------------
        // ✅ 1) addFirst() – Insert element at FRONT
        // ---------------------------------------------------------
        ll.addFirst(100);
        ll.addFirst(200);   // 200 comes at front
        // Current: [200, 100]

        // ---------------------------------------------------------
        // ✅ 2) addLast() – Insert element at END
        // ---------------------------------------------------------
        ll.addLast(300);
        ll.addLast(400);
        // Current: [200, 100, 300, 400]

        // ---------------------------------------------------------
        // ✅ 3) getFirst() – Only returns FIRST element (NO removal)
        // ---------------------------------------------------------
        System.out.println("First Element: " + ll.getFirst());  // 200

        // ---------------------------------------------------------
        // ✅ 4) getLast() – Only returns LAST element (NO removal)
        // ---------------------------------------------------------
        System.out.println("Last Element: " + ll.getLast());   // 400

        // ---------------------------------------------------------
        // ✅ 5) removeFirst() – Removes element from FRONT
        // ---------------------------------------------------------
        System.out.println("Removed First: " + ll.removeFirst()); // removes 200

        // ---------------------------------------------------------
        // ✅ 6) removeLast() – Removes element from END
        // ---------------------------------------------------------
        System.out.println("Removed Last: " + ll.removeLast());  // removes 400

        // Current: [100, 300]

        // ---------------------------------------------------------
        // ✅ 7) offerFirst() – Safe insert at FRONT (returns true/false)
        // ---------------------------------------------------------
        ll.offerFirst(10);

        // ---------------------------------------------------------
        // ✅ 8) offerLast() – Safe insert at END
        // ---------------------------------------------------------
        ll.offerLast(500);

        // Current: [10, 100, 300, 500]

        // ---------------------------------------------------------
        // ✅ 9) peekFirst() – Returns FIRST element but does NOT remove
        // ---------------------------------------------------------
        System.out.println("Peek First: " + ll.peekFirst());  // 10

        // ---------------------------------------------------------
        // ✅ 10) peekLast() – Returns LAST element but does NOT remove
        // ---------------------------------------------------------
        System.out.println("Peek Last: " + ll.peekLast()); // 500

        // ---------------------------------------------------------
        // ✅ 11) remove() – Removes FIRST element (same as removeFirst)
        // ---------------------------------------------------------
        System.out.println("Removed (default): " + ll.remove()); // removes 10

        // ---------------------------------------------------------
        // ✅ 12) clear() – Remove all elements
        // ---------------------------------------------------------
        ll.clear();

        // ---------------------------------------------------------
        // ✅ print deque after clearing
        // ---------------------------------------------------------
        System.out.println("ArrayDeque After clear(): " + ll); // []
    }
}
