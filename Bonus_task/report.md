

# **KMP String Matching Algorithm — Implementation Report**

## 1. **Introduction**

The Knuth–Morris–Pratt (KMP) algorithm is a classic string-matching algorithm used to find all occurrences of a pattern within a text efficiently. Unlike naive search, KMP avoids redundant comparisons by precomputing a **Longest Prefix-Suffix (LPS)** array.

---

## 2. **Implementation**

The implementation consists of two main parts:

1. **LPS Array Construction**

    * The LPS array stores the length of the longest proper prefix which is also a suffix for each prefix of the pattern.
    * Building LPS allows the algorithm to skip characters when a mismatch occurs.
    * **Complexity:** O(m), where m is the length of the pattern.

2. **Pattern Searching**

    * We iterate over the text and compare it with the pattern.
    * On mismatch, we use the LPS array to shift the pattern without rechecking already matched characters.
    * **Complexity:** O(n), where n is the length of the text.

**Key Java Methods:**

* `buildLPS(String pattern)` – constructs the LPS array.
* `search(String text, String pattern)` – finds the first occurrence of the pattern in the text.

---

## 3. **Testing**

The algorithm was tested with three different input sizes:

| Test   | Text Length | Pattern Length | Expected Result | Actual Result |
| ------ | ----------- | -------------- | --------------- | ------------- |
| Short  | 5           | 2              | 2               | 2             |
| Medium | 15          | 5              | 0               | 0             |
| Long   | 10001       | 5001           | 5000            | 5000          |

**Observations:**

* The algorithm correctly finds the first occurrence of the pattern in all cases.
* Performance remains efficient even for long strings due to linear time complexity.

---

## 4. **Time and Space Complexity**

| Operation              | Complexity           |
| ---------------------- | -------------------- |
| LPS Array Construction | O(m)                 |
| Pattern Searching      | O(n)                 |
| Total                  | O(n + m)             |
| Space                  | O(m) (for LPS array) |

Where n is the length of the text and m is the length of the pattern.

---

## 5. **Conclusion**

The KMP algorithm efficiently solves the string-matching problem with linear time complexity.
Its implementation is straightforward in Java and suitable for texts of varying lengths.
Using the LPS array eliminates unnecessary comparisons, making it much faster than naive approaches for large inputs.


