package Maps;

import java.util.*;

public class Demo02 {
    public static void main(String[] args) {

        // ✅ Create a HashMap
        HashMap<Integer, String> fruits = new HashMap<>();
        fruits.put(1, "Apple");
        fruits.put(2, "Banana");
        fruits.put(3, "Cherry");
        fruits.put(4, "Mango");
        fruits.put(5, "Orange");

        System.out.println("=== Accessing HashMap Elements in Different Ways ===\n");

        // ---------------------------------------------------------
        // 1️⃣ Using keySet() with Loop (index-like access)
        // ---------------------------------------------------------
        System.out.println("1️⃣ Using keySet() with For Loop:");
        for (Integer key : fruits.keySet()) {
            System.out.println("Key: " + key + "  Value: " + fruits.get(key));
        }

        // ---------------------------------------------------------
        // 2️⃣ Using Enhanced For-Each Loop on entrySet()
        // ---------------------------------------------------------
        System.out.println("\n2️⃣ Using For-Each Loop (entrySet):");
        for (Map.Entry<Integer, String> entry : fruits.entrySet()) {
            System.out.println("Key: " + entry.getKey() + "  Value: " + entry.getValue());
        }

        // ---------------------------------------------------------
        // 3️⃣ Using Iterator on entrySet()
        // ---------------------------------------------------------
        System.out.println("\n3️⃣ Using Iterator (entrySet):");
        Iterator<Map.Entry<Integer, String>> itr = fruits.entrySet().iterator();
        while (itr.hasNext()) {
            Map.Entry<Integer, String> entry = itr.next();
            System.out.println("Iterator -> Key: " + entry.getKey() + ", Value: " + entry.getValue());
        }

        // ---------------------------------------------------------
        // 4️⃣ Using values() (only values)
        // ---------------------------------------------------------
        System.out.println("\n4️⃣ Using values():");
        for (String value : fruits.values()) {
            System.out.println("Value: " + value);
        }

        // ---------------------------------------------------------
        // 5️⃣ Using keySet() (only keys)
        // ---------------------------------------------------------
        System.out.println("\n5️⃣ Using keySet():");
        for (Integer key : fruits.keySet()) {
            System.out.println("Key: " + key);
        }
    }
}
