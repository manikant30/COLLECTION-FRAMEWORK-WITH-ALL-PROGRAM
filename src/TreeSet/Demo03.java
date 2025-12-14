package TreeSet;

//METHODS

import java.util.TreeSet;

public class Demo03 {
	public static void main(String[] args) {

		// ✅ Creating TreeSet (stores elements in sorted order)
		TreeSet<Integer> ts = new TreeSet<>();

		// ✅ Adding elements
		ts.add(50);
		ts.add(10);
		ts.add(30);
		ts.add(70);
		ts.add(90);

		System.out.println("Initial TreeSet: " + ts);
		// Output: [10, 30, 50, 70, 90]

		// ----------------------------------------------------------
		// ✅ TreeSet Methods

		// contains()
		System.out.println("\ncontains(30): " + ts.contains(30));

		// size()
		System.out.println("size(): " + ts.size());

		// first() → smallest element
		System.out.println("first(): " + ts.first());

		// last() → largest element
		System.out.println("last(): " + ts.last());

		// higher() → next greater element
		System.out.println("higher(50): " + ts.higher(50));

		// lower() → next smaller element
		System.out.println("lower(50): " + ts.lower(50));

		// ceiling() → same or next greater value
		System.out.println("ceiling(55): " + ts.ceiling(55));
		System.out.println("ceiling(50): " + ts.ceiling(50));

		// floor() → same or next smaller value
		System.out.println("floor(55): " + ts.floor(55));
		System.out.println("floor(50): " + ts.floor(50));

		// subSet() → from 30 to 90 (90 excluded)
		System.out.println("\nsubSet(30, 90): " + ts.subSet(30, 90));

		// headSet() → less than 50
		System.out.println("headSet(50): " + ts.headSet(50));

		// tailSet() → greater or equal to 50
		System.out.println("tailSet(50): " + ts.tailSet(50));

		// descendingSet() → reversed view
		System.out.println("\ndescendingSet(): " + ts.descendingSet());

		// pollFirst() → removes first element
		System.out.println("\npollFirst(): " + ts.pollFirst());
		System.out.println("TreeSet after pollFirst: " + ts);

		// pollLast() → removes last element
		System.out.println("pollLast(): " + ts.pollLast());
		System.out.println("TreeSet after pollLast: " + ts);

		// isEmpty()
		System.out.println("\nisEmpty(): " + ts.isEmpty());

		// clear()
		ts.clear();
		System.out.println("TreeSet after clear(): " + ts);
		System.out.println("isEmpty(): " + ts.isEmpty());
	}
}
