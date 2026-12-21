# 00 · Foundations: Big-O and the Java Toolkit — Concept

Before any data structure: how to **measure** a solution, and the Java tools you'll use in every problem.

---

## 1. What Big-O measures

Big-O describes **how the running time (or memory) grows as the input size `n` grows**, ignoring constants and smaller terms.

```
f(n) = 3n² + 5n + 20   →   O(n²)      (keep the fastest-growing term, drop constants)
```

Why drop constants? Because at interview-scale inputs (n = 10⁵), the *shape* dominates:

| n | O(log n) | O(n) | O(n log n) | O(n²) | O(2ⁿ) |
|---|----------|------|------------|-------|-------|
| 10 | 3 | 10 | 33 | 100 | 1,024 |
| 1,000 | 10 | 1,000 | 10,000 | 1,000,000 | ∞ (too big) |
| 100,000 | 17 | 100,000 | 1.7 million | **10 billion** ❌ | ∞ |

```
time
 ▲                                   O(2ⁿ)  O(n²)
 │                                  /      /
 │                                 /     /
 │                                /    /         O(n log n)
 │                               /   /      ____/
 │                              /  /   ____/          O(n)
 │                             / / ___/      ________/
 │                            //_/  ________/
 │                           //____/____________________ O(log n)
 │_________________________//_______________________ O(1)
 └──────────────────────────────────────────────────────► n
```

## 2. The most useful table in interviews: input size → target complexity

A computer does roughly **10⁸ simple operations per second**. LeetCode allows about 1–2 s, so:

| Constraint on n | Acceptable complexity | Typical technique |
|---|---|---|
| n ≤ 10–12 | O(n!) , O(2ⁿ · n) | permutations, backtracking |
| n ≤ 20–25 | O(2ⁿ) | subsets, bitmasks |
| n ≤ 500 | O(n³) | triple loops, interval DP |
| n ≤ 5,000 | O(n²) | double loops, 2-D DP |
| n ≤ 10⁵ – 10⁶ | O(n log n) or O(n) | sorting, heaps, hashing, two pointers |
| n ≤ 10⁹ or more | O(log n) or O(1) | binary search, math |

👉 **Always read the constraints first.** They tell you which complexity the interviewer expects.

## 3. How to compute complexity

**Sequential steps add, nested steps multiply.**

```java
for (int i = 0; i < n; i++) { ... }           // O(n)
for (int j = 0; j < m; j++) { ... }           // + O(m)      → O(n + m)

for (int i = 0; i < n; i++)                   // O(n)
    for (int j = 0; j < n; j++) { ... }       // × O(n)      → O(n²)

for (int i = 0; i < n; i++)
    for (int j = i + 1; j < n; j++) { ... }   // n(n-1)/2    → still O(n²)

for (int i = 1; i < n; i *= 2) { ... }        // doubling    → O(log n)

while (n > 0) { n /= 10; }                    // digits of n → O(log₁₀ n) = O(number of digits)
```

**Halving = log.** Every time the problem is cut in half (binary search, balanced trees), you get a `log n`.

**Recursion:** count the calls × work per call.
- `fib(n) = fib(n-1) + fib(n-2)` without memo → about 2ⁿ calls → **O(2ⁿ)**
- with memo → each `n` computed once → **O(n)**

**Hidden costs in Java (common mistake):**

| Looks like O(1) | Actually |
|---|---|
| `s1 + s2` string concatenation | O(len) - in a loop it becomes O(n²). Use `StringBuilder` |
| `s.substring(i, j)` | O(j − i) (copies) |
| `list.remove(0)` on ArrayList | O(n) (shifts everything) |
| `list.contains(x)` on a List | O(n). Use a `HashSet` |
| `Arrays.sort(arr)` | O(n log n) |
| `s.toCharArray()`, `arr.clone()` | O(n) |

## 4. Space complexity

Count the **extra** memory you allocate (the input usually doesn't count):
- a few variables → O(1)
- a HashMap with up to n entries → O(n)
- an n×n table → O(n²)
- **recursion depth d → O(d)** call-stack space (easy to forget!)

## 5. Best, average, worst, amortised

- **Worst case** is what interviews usually mean.
- **Average:** e.g. HashMap get/put is O(1) on average (O(n) worst case with many collisions).
- **Amortised:** ArrayList `add` is O(1) amortised. Occasionally it doubles the array (O(n)), but spread over all adds it averages O(1).

```
capacity:  1 → 2 → 4 → 8 → 16 ...
copies:    1 + 2 + 4 + 8 + ... + n  <  2n   → total O(n) for n adds → O(1) each
```

## 6. Java toolkit you'll use everywhere

```java
import java.util.*;

// ---------- arrays ----------
int[] a = new int[n];                 // zeros
int[] b = {3, 1, 2};
Arrays.sort(b);                       // O(n log n)
Arrays.fill(a, -1);
int[] c = Arrays.copyOf(b, 5);        // pads with 0
System.out.println(Arrays.toString(b));

// ---------- strings ----------
String s = "hello";
char ch = s.charAt(0);
int len = s.length();
char[] cs = s.toCharArray();
String t = new String(cs);
StringBuilder sb = new StringBuilder();
sb.append('x').append(42).reverse();
String r = sb.toString();
int digit = '7' - '0';                // char → int
char letter = (char) ('a' + 2);       // 'c'
int idx = ch - 'a';                   // 0..25 for lowercase letters

// ---------- lists / sets / maps ----------
List<Integer> list = new ArrayList<>();      // add O(1)*, get O(1)
Set<Integer> set = new HashSet<>();          // add/contains/remove O(1) avg
Map<String, Integer> map = new HashMap<>();  // put/get O(1) avg
map.put("a", map.getOrDefault("a", 0) + 1);
map.merge("a", 1, Integer::sum);             // same thing, shorter
for (Map.Entry<String, Integer> e : map.entrySet()) { e.getKey(); e.getValue(); }

// ---------- stack / queue / heap ----------
Deque<Integer> stack = new ArrayDeque<>();   // push, pop, peek
Queue<Integer> queue = new ArrayDeque<>();   // offer, poll, peek
PriorityQueue<Integer> minHeap = new PriorityQueue<>();
PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

// ---------- integer pitfalls ----------
int big = Integer.MAX_VALUE;          // 2,147,483,647  (≈ 2.1 × 10⁹)
long safe = (long) big + 1;           // cast BEFORE adding, or it overflows
int mid = lo + (hi - lo) / 2;         // overflow-safe middle
boolean same = x.equals(y);           // compare Integer objects with equals, never ==
```

> ⚠️ `Integer == Integer` only works for values between −128 and 127 (cached). Use `.equals()` or unbox to `int`.

---

Next: [patterns.md](patterns.md) - a repeatable way to attack any problem.
