package ArrayList;

/*
 * ============================== BOXING ===============================
 * Boxing → Converting a **primitive value** into its **wrapper class object**.
 *
 * Example:
 *    int  →  Integer
 *
 * Used because:
 * - Collections like ArrayList store only objects.
 * - Wrapper classes provide utility methods.
 * ====================================================================
 *
 * ============================ AUTOBOXING =============================
 * Autoboxing → Automatic conversion done by Java from
 *              primitive → wrapper object.
 *
 * Example:
 *    Integer x = 10;    // Java automatically converts int to Integer
 *
 * No need for: new Integer(10)
 * ====================================================================
 *
 * ============================== UNBOXING =============================
 * Unboxing → Converting a **wrapper class object** back into a **primitive**.
 *
 * Example:
 *    Integer obj = new Integer(10);
 *    int num = obj.intValue();     // Manual Unboxing
 * ====================================================================
 *
 * =========================== AUTO-UNBOXING ===========================
 * Auto-unboxing → Java automatically converts a wrapper object → primitive.
 *
 * Example:
 *    int num = obj;     // Java automatically extracts the int
 * ====================================================================
 */

public class Demo23 {
	public static void main(String[] args) {

		// Manual Boxing (old way)
		Integer i = new Integer(10);


		// Autoboxing example (modern)
		Integer j = 20;           // int → Integer done automatically

		// Manual Unboxing
		int a = i.intValue();     // Extracting primitive value manually


		// Auto-unboxing example
		int b = j;                // Integer → int done automatically
	}
}
