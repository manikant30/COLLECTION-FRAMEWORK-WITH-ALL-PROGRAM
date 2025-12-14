package TreeSet;

import java.util.TreeSet;

public class Demo01 {
    public static void main(String[] args) {

        // ✅ Creating TreeSet (stores elements in sorted order)
        TreeSet<Integer> ts = new TreeSet<>();

        // ✅ Adding elements to TreeSet
        ts.add(100);
        ts.add(25);
        ts.add(125);
        ts.add(15);
        ts.add(75);
        ts.add(110);
        ts.add(200);

        // ✅ Printing TreeSet (will print in sorted ascending order)
        System.out.println(ts);
    }
}

