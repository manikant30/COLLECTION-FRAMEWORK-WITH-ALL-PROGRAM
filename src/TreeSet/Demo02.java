package TreeSet;

//ACESSING ELEMENT

import java.util.TreeSet;
import java.util.Iterator;

//ACCESSING ELEMENT
public class Demo02 {
    public static void main(String[] args) {

        // ✅ TreeSet stores values in sorted (ascending) order
        TreeSet<Integer> ts = new TreeSet<>();

        // ✅ Adding elements to TreeSet
        ts.add(50);
        ts.add(10);
        ts.add(30);
        ts.add(70);
        ts.add(90);

        // ✅ Printing whole TreeSet
        System.out.println("TreeSet: " + ts);
        // Output → [10, 30, 50, 70, 90]


        // ✅ 1) FOR LOOP  (⚠️ Not directly possible for TreeSet)
        // TreeSet does NOT support index-based access → no get(index)
        System.out.println("\n1) For Loop:");
        System.out.println("❌ TreeSet does NOT support normal for-loop because elements have NO index");
        // Example Not possible:
        // for (int i = 0; i < ts.size(); i++) { ts.get(i); }


        // ✅ 2) FOR-EACH LOOP (✅ Recommended)
        System.out.println("\n2) For-Each Loop (Easy and most used):");
        for (int value : ts) {
            System.out.println("Value → " + value);
        }


        // ✅ 3) ITERATOR (✅ Allows forward iteration)
        System.out.println("\n3) Iterator (Forward direction):");
        Iterator<Integer> it = ts.iterator();

        while (it.hasNext()) {
            System.out.println("Iterator Value → " + it.next());
        }


        // ✅ 4) LISTITERATOR (❌ Not supported in TreeSet)
        System.out.println("\n4) ListIterator:");
        System.out.println("❌ TreeSet does NOT support ListIterator because it is NOT a List.");
        System.out.println("✅ ListIterator works only for List classes like ArrayList, LinkedList.");


        // ✅ 5) DESCENDING ITERATOR (✅ Reverse Order)
        System.out.println("\n5) Descending Iterator (Reverse order):");
        Iterator<Integer> dit = ts.descendingIterator();

        while (dit.hasNext()) {
            System.out.println("Descending Value → " + dit.next());
        }
    }
}
