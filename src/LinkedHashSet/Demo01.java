package LinkedHashSet;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class Demo01 {
    public static void main(String[] args) {
        // Creating a HashSet to store Integer values
        LinkedHashSet<Integer> hs = new LinkedHashSet<>();

        // Adding elements to the HashSet
        hs.add(100);
        hs.add(25);
        hs.add(125);
        hs.add(250);
        hs.add(75);
        hs.add(200);
        hs.add(500);
        

        // Printing the HashSet
        System.out.println(hs);
    }
}

