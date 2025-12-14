package ArrayDeque;

import java.util.ArrayDeque;
import java.util.Iterator;

public class Demo02 {

    public static void main(String[] args) {

        // ✅ Creating ArrayDeque (Raw type as you requested)
        ArrayDeque ll = new ArrayDeque();

        // ✅ Adding Elements
        ll.add(100);
        ll.add(200);
        ll.add(300);
        ll.add(400);
        ll.add(500);
        // Current: [100, 200, 300, 400, 500]

        // ---------------------------------------------------------
        // ✅ 1) ACCESSING USING NORMAL FOR LOOP
        // Purpose: You want index-based access
        // Note: ArrayDeque does NOT support get(i), so this is NOT possible
        //       Therefore, Normal For Loop CANNOT be used with ArrayDeque.
        // ---------------------------------------------------------
        System.out.println("---- Normal For Loop (NOT SUPPORTED) ----");
        System.out.println("ArrayDeque does NOT allow index-based access (get(i) not available)\n");


        // ---------------------------------------------------------
        // ✅ 2) ACCESSING USING FOR-EACH LOOP
        // Purpose: Simple and clean way to access ALL elements
        // ---------------------------------------------------------
        System.out.println("---- For Each Loop ----");

        for (Object element : ll) {
            System.out.println(element);
        }


        // ---------------------------------------------------------
        // ✅ 3) ACCESSING USING ITERATOR
        // Purpose: Standard way to access elements forward
        // ---------------------------------------------------------
        System.out.println("---- Iterator Loop ----");

        Iterator it = ll.iterator();

        while (it.hasNext()) {
            System.out.println(it.next());
        }


        // ---------------------------------------------------------
        // ✅ 4) ACCESSING FIRST AND LAST ELEMENT
        // Purpose: Direct access to front and rear
        // ---------------------------------------------------------
        System.out.println("---- Access First & Last ----");

        System.out.println("First Element: " + ll.getFirst());
        System.out.println("Last Element: " + ll.getLast());


        // ---------------------------------------------------------
        // ✅ 5) ACCESSING USING PEEK METHODS
        // Purpose: Safe way (does NOT remove the element)
        // ---------------------------------------------------------
        System.out.println("---- Peek Methods ----");

        System.out.println("Peek First: " + ll.peekFirst());
        System.out.println("Peek Last: " + ll.peekLast());
    }
}
