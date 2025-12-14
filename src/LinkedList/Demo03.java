package LinkedList;

//Accessing Elements

import java.util.LinkedList;
import java.util.Iterator;
import java.util.ListIterator;

public class Demo03 {

    public static void main(String[] args) {

        // ✅ Creating LinkedList (Raw Type – as you requested)
        LinkedList ll = new LinkedList();
        ll.add(100);
        ll.add(200);
        ll.add(300);
        ll.add(400);

        // ---------------------------------------------------------
        // ✅ 1) ACCESSING USING NORMAL FOR LOOP
        // Purpose: When you need index access (i = 0, 1, 2...)
        // ---------------------------------------------------------
        System.out.println("---- Normal For Loop ----");

        for (int i = 0; i < ll.size(); i++) {
            System.out.println(ll.get(i));   // get(i) returns element at index
        }

        // ---------------------------------------------------------
        // ✅ 2) ACCESSING USING FOR-EACH LOOP
        // Purpose: When you only need values, not index
        // ---------------------------------------------------------
        System.out.println("---- For Each Loop ----");

        for (Object element : ll) {
            System.out.println(element);
        }

        // ---------------------------------------------------------
        // ✅ 3) ACCESSING USING ITERATOR
        // Purpose: Best for LinkedList traversal; safe for removing elements
        // ---------------------------------------------------------
        System.out.println("---- Iterator ----");

        Iterator it = ll.iterator();        // Getting iterator object

        while (it.hasNext()) {              // hasNext() checks next element
            System.out.println(it.next());  // next() returns next value
        }

        // ---------------------------------------------------------
        // ✅ 4) ACCESSING USING LISTITERATOR
        // Purpose: Can move forward AND backward
        // ---------------------------------------------------------
        System.out.println("---- ListIterator (Forward) ----");

        ListIterator lit = ll.listIterator();   // ListIterator

        while (lit.hasNext()) {
            System.out.println(lit.next());
        }

        System.out.println("---- ListIterator (Backward) ----");

        while (lit.hasPrevious()) {
            System.out.println(lit.previous());
        }
    }
}
