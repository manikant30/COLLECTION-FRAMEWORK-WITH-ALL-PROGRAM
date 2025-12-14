package LinkedList;

import java.util.LinkedList;

public class Demo01 {

    public static void main(String[] args) {

        // ✅ LinkedList Definition:
        // LinkedList is a doubly-linked list data structure.
        // It preserves insertion order and allows duplicate & null values.

        // ✅ Creating LinkedList (Raw Type) → Allows heterogeneous data
        LinkedList ll = new LinkedList();   
        // NOTE: Raw type is not recommended, but used here only to show concept.

        // ✅ Adding elements (Heterogeneous data allowed)
        ll.add(10);         // Integer
        ll.add(20.5f);      // Float
        ll.add(null);       // null allowed
        ll.add("JULY");     // String
        ll.add('J');        // Character
        ll.add('J');        // Duplicate allowed
        ll.add('J');        // Another duplicate

        // ✅ Printing LinkedList → maintains insertion order
        System.out.println(ll);

        // ✅ Important Properties:
        // 1) Insertion Order → Preserved
        // 2) Duplicates → Allowed
        // 3) Null Values → Allowed
        // 4) Heterogeneous Data → Allowed (only in raw type)
        // 5) Initial Capacity → NOT applicable (LinkedList is not array-based)
        // 6) It is based on Nodes, not index positions internally

        // ✅ Constructors of LinkedList:
        // LinkedList()                     → creates empty list
        // LinkedList(Collection c)         → creates list from another collection


        // ✅ 8) Internal Data Structure
        // LinkedList internally uses DOUBLY LINKED LIST.
        // Each node has: previous reference + data + next reference.


        // ✅ 9) Hierarchy of LinkedList
        // Object 
        //   ↑
        // AbstractCollection
        //   ↑
        // AbstractList
        //   ↑
        // AbstractSequentialList
        //   ↑
        // LinkedList
        //
        // Implements: List, Deque, Queue, Cloneable, Serializable
    }
}
