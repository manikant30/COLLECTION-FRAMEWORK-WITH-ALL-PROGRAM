// ======================= WHEN TO USE ARRAYLIST? =======================
//
// ✅ Heterogeneous Data (Different types allowed using Object type)
// ✅ Duplicate entries allowed
// ✅ null insertions allowed
// ✅ Maintains insertion order
// ✅ Best for frequent insertion at rear-end (amortized O(1))
// ✅ Fast data access using index (O(1))
//
// =====================================================================


// ============================ STORAGE =================================
// Array        → Stores both primitive types + objects
// ArrayList    → Stores only objects (primitives must be boxed)
//
// ======================================================================


// ============================ DATA STRUCTURE ===========================
// Array        → Fixed-size array
// ArrayList    → Resizable (dynamic) array
//
// ======================================================================


// ============================ HETEROGENEOUS ============================
// Array        → Not allowed directly (except Object[])
// ArrayList    → Allowed (using Object type)
//
// ======================================================================


// ============================== IMPORTS ================================
// Array        → No external import required
// ArrayList    → Requires importing:  import java.util.ArrayList;
//
// ======================================================================


// ============================== METHODS ================================
// Array        → Limited built-in methods
// ArrayList    → More methods (add, remove, contains, size, etc.)
//
// ======================================================================


// ============================== UTILITY CLASS ==========================
// Array        → Uses: Arrays (java.util.Arrays)
// ArrayList    → Uses: Collections (java.util.Collections)
//
// ======================================================================


// ========================== DIMENSION SUPPORT ==========================
// Array        → Can be multi-dimensional (int[][], String[][], etc.)
// ArrayList    → Only single-dimensional (but you can nest lists manually)
//
// ======================================================================
