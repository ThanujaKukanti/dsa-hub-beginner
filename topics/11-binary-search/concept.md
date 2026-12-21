# 11 · Binary Search — Concept

Binary search finds a target in a **sorted** range by repeatedly halving it: **O(log n)**. With n = 10⁹, that's only about 30 steps.

---

## The idea

```
target = 7
index:  0   1   2   3   4   5   6   7   8
       [1,  3,  4,  6,  7,  9, 11, 15, 20]
        lo              mid             hi      a[4]=7 … found!

target = 9
        lo              mid             hi      7 < 9  → search right half: lo = mid + 1
                            lo   mid        hi  11 > 9 → search left half:  hi = mid - 1
                            lo/mid/hi           a[5] = 9 found
```

Each comparison throws away **half** of the remaining range: n → n/2 → n/4 → … → 1 takes log₂ n steps.

## Basic implementation: exact match (closed interval `[lo, hi]`)

```java
static int binarySearch(int[] a, int target) {
    int lo = 0, hi = a.length - 1;
    while (lo <= hi) {                       // range not empty
        int mid = lo + (hi - lo) / 2;        // NOT (lo + hi) / 2: overflow for big indices
        if (a[mid] == target) return mid;
        if (a[mid] < target) lo = mid + 1;   // target is to the right
        else hi = mid - 1;                   // target is to the left
    }
    return -1;                               // lo is now the insertion point
}
```

## The more powerful form: find the first position where a condition becomes true

Most "binary search" problems aren't "find x". They're **"find the boundary"** in a monotonic yes/no sequence:

```
condition(i):  F  F  F  F  T  T  T  T
                           ↑ answer: first T
```

```java
// half-open interval [lo, hi): answer in [lo, hi], hi may be "not found"
static int firstTrue(int lo, int hi) {
    while (lo < hi) {
        int mid = lo + (hi - lo) / 2;
        if (condition(mid)) hi = mid;        // mid could be the answer, keep it
        else lo = mid + 1;                   // mid is false, answer is to the right
    }
    return lo;                               // == hi
}
```

Examples of `condition`:
| Problem | condition(i) |
|---|---|
| lower bound (first ≥ target) | `a[i] >= target` |
| upper bound (first > target) | `a[i] > target` |
| first bad version | `isBad(i)` |
| integer square root | `i * i > x` (then answer = first true − 1) |
| Koko eating bananas (Level 2) | `hoursNeeded(speed) <= h` |

## Two templates, side by side

| | Closed `[lo, hi]` | Half-open `[lo, hi)` |
|---|---|---|
| init | `hi = n - 1` | `hi = n` |
| loop | `while (lo <= hi)` | `while (lo < hi)` |
| shrink | `lo = mid + 1` / `hi = mid - 1` | `lo = mid + 1` / `hi = mid` |
| ends with | `lo = hi + 1` | `lo == hi` |
| best for | exact match | boundaries ("first that…") |

Pick **one** style and use it consistently. Mixing them causes infinite loops.

## Binary search on the answer (preview)

If you can check "is X feasible?" and feasibility is monotonic (once feasible, always feasible for bigger X), binary search over **X itself**, not over an array:
```
lo = smallest possible answer, hi = largest possible answer
while lo < hi: mid; if feasible(mid): hi = mid else lo = mid + 1
```
*Sqrt(x)* and *Valid Perfect Square* are tiny examples; Level 2 is full of them.

## Java built-ins

```java
int idx = Arrays.binarySearch(a, target);   // found: index; else: -(insertionPoint) - 1
Collections.binarySearch(list, target);
TreeMap / TreeSet: floorKey, ceilingKey, higherKey, lowerKey   // O(log n) on a balanced tree
```

---

Next: [patterns.md](patterns.md)
