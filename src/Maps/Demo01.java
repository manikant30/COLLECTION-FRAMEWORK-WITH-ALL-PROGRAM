package Maps;

//METHODS

import java.util.*;

public class Demo01 {
    public static void main(String[] args) {
        
        // Creating a HashMap to store key-value pairs
        HashMap<Integer, String> map = new HashMap<>();

        // put(Object key, Object value) → Adds a key-value pair to the map
        map.put(1, "Apple");
        map.put(2, "Banana");
        map.put(3, "Cherry");
        System.out.println("Initial Map: " + map);

        // get(Object key) → Returns the value for the specified key
        System.out.println("Value for key 2: " + map.get(2)); // prints Banana

        // containsKey(Object key) → Checks if a key exists in the map
        System.out.println("Contains key 3? " + map.containsKey(3)); // true

        // containsValue(Object value) → Checks if a value exists in the map
        System.out.println("Contains value 'Apple'? " + map.containsValue("Apple")); // true

        // size() → Returns the total number of key-value pairs
        System.out.println("Size of map: " + map.size()); // 3

        // isEmpty() → Checks if the map is empty
        System.out.println("Is map empty? " + map.isEmpty()); // false

        // remove(Object key) → Removes entry for the specified key
        map.remove(3);
        System.out.println("After removing key 3: " + map);

        // putAll(Map m) → Copies all elements from another map
        HashMap<Integer, String> newMap = new HashMap<>();
        newMap.put(4, "Dates");
        newMap.put(5, "Elderberry");
        map.putAll(newMap); // adds all entries from newMap
        System.out.println("After putAll: " + map);

        // keySet() → Returns a Set of all keys
        System.out.println("Keys: " + map.keySet());

        // values() → Returns a Collection of all values
        System.out.println("Values: " + map.values());

        // entrySet() → Returns a Set of key-value pairs (Map.Entry)
        System.out.println("Entries: " + map.entrySet());

        // Looping through entrySet to get keys and values
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            // getKey() → Returns key
            // getValue() → Returns value
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
        }

        // clear() → Removes all key-value pairs from the map
        map.clear();
        System.out.println("After clear(): " + map);
    }
}

