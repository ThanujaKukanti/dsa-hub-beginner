# 10 · Sorting — Concept

Sorting is the most common **preprocessing step** in interviews: once data is sorted, duplicates sit together, two pointers and binary search work, and greedy choices become obvious.

You'll rarely write a sort from scratch in an interview, but you **must** know how the main ones work, their complexity and stability, because follow-up questions depend on it.

---

## The big table

| Algorithm | Best | Average | Worst | Extra space | Stable? | Notes |
|---|---|---|---|---|---|---|
| Bubble | O(n) | O(n²) | O(n²) | O(1) | ✅ | teaching only |
| Selection | O(n²) | O(n²) | O(n²) | O(1) | ❌ | fewest swaps |
| Insertion | O(n) | O(n²) | O(n²) | O(1) | ✅ | great for small / nearly sorted |
| **Merge sort** | O(n log n) | O(n log n) | O(n log n) | O(n) | ✅ | divide & conquer; linked lists |
| **Quick sort** | O(n log n) | O(n log n) | O(n²) | O(log n) | ❌ | fastest in practice; random pivot |
| Heap sort | O(n log n) | O(n log n) | O(n log n) | O(1) | ❌ | uses a heap (topic 18) |
| **Counting sort** | O(n + k) | O(n + k) | O(n + k) | O(k) | ✅ | small integer range k |

**Stable** = equal elements keep their original order (matters when sorting records by one key after another).

**Java:** `Arrays.sort(int[])` uses dual-pivot quicksort; `Arrays.sort(Object[])` and `Collections.sort` use **TimSort** (merge + insertion, stable). Both are O(n log n).

**Lower bound:** any **comparison** sort needs Ω(n log n) comparisons in the worst case. Counting/radix sort beat it by not comparing.

---

## Insertion sort: like sorting playing cards

```
[5 | 2 4 6 1]   take 2, shift bigger cards right → [2 5 | 4 6 1]
[2 5 | 4 6 1]   take 4                           → [2 4 5 | 6 1]
[2 4 5 | 6 1]   take 6 (already in place)        → [2 4 5 6 | 1]
[2 4 5 6 | 1]   take 1, shift everything         → [1 2 4 5 6]
```
```java
static void insertionSort(int[] a) {
    for (int i = 1; i < a.length; i++) {
        int key = a[i], j = i - 1;
        while (j >= 0 && a[j] > key) { a[j + 1] = a[j]; j--; }
        a[j + 1] = key;
    }
}
```

## Selection sort and bubble sort

```java
static void selectionSort(int[] a) {            // put the minimum of the rest at position i
    for (int i = 0; i < a.length; i++) {
        int min = i;
        for (int j = i + 1; j < a.length; j++) if (a[j] < a[min]) min = j;
        int t = a[i]; a[i] = a[min]; a[min] = t;
    }
}

static void bubbleSort(int[] a) {               // big values "bubble" to the end
    for (int end = a.length - 1; end > 0; end--) {
        boolean swapped = false;
        for (int j = 0; j < end; j++)
            if (a[j] > a[j + 1]) { int t = a[j]; a[j] = a[j + 1]; a[j + 1] = t; swapped = true; }
        if (!swapped) return;                   // already sorted → O(n) best case
    }
}
```

## Merge sort: divide, sort halves, merge

```
              [38 27 43 3 9 82 10]
            /                      \
     [38 27 43 3]               [9 82 10]
      /       \                  /     \
  [38 27]   [43 3]           [9 82]   [10]
   /  \      /  \             /  \
 [38][27] [43] [3]          [9] [82]
   \  /      \  /             \  /
  [27 38]   [3 43]           [9 82]   [10]
      \       /                  \     /
     [3 27 38 43]               [9 10 82]
            \                      /
          [3 9 10 27 38 43 82]          log n levels × O(n) merging per level
```
```java
static void mergeSort(int[] a, int lo, int hi, int[] tmp) {     // sorts a[lo..hi]
    if (lo >= hi) return;
    int mid = (lo + hi) >>> 1;
    mergeSort(a, lo, mid, tmp);
    mergeSort(a, mid + 1, hi, tmp);
    int i = lo, j = mid + 1, k = lo;
    while (i <= mid && j <= hi) tmp[k++] = (a[i] <= a[j]) ? a[i++] : a[j++];   // <= keeps it stable
    while (i <= mid) tmp[k++] = a[i++];
    while (j <= hi)  tmp[k++] = a[j++];
    for (k = lo; k <= hi; k++) a[k] = tmp[k];
}
```

## Quick sort: partition around a pivot

```
pivot = 4      [7 2 9 4 1 8 3]
partition  →   [2 1 3] 4 [7 9 8]      everything < 4 on the left, > 4 on the right
recurse on both sides (no merge step needed)
```
```java
static void quickSort(int[] a, int lo, int hi) {
    if (lo >= hi) return;
    int p = partition(a, lo, hi);
    quickSort(a, lo, p - 1);
    quickSort(a, p + 1, hi);
}

static int partition(int[] a, int lo, int hi) {           // Lomuto scheme
    int r = lo + new java.util.Random().nextInt(hi - lo + 1);
    int t = a[r]; a[r] = a[hi]; a[hi] = t;                 // random pivot → avoids O(n²) on sorted input
    int pivot = a[hi], i = lo;
    for (int j = lo; j < hi; j++)
        if (a[j] < pivot) { t = a[i]; a[i] = a[j]; a[j] = t; i++; }
    t = a[i]; a[i] = a[hi]; a[hi] = t;
    return i;
}
```
The same `partition` powers **quickselect** (k-th smallest in O(n) average, Level 2).

## Counting sort: when values are small integers

```
values in [0..5]:  a = [3 1 4 1 5 0]
count:  idx 0 1 2 3 4 5
            1 2 0 1 1 1
output: 0 1 1 3 4 5
```
```java
static int[] countingSort(int[] a, int maxValue) {
    int[] count = new int[maxValue + 1];
    for (int x : a) count[x]++;
    int[] out = new int[a.length];
    int k = 0;
    for (int v = 0; v <= maxValue; v++) while (count[v]-- > 0) out[k++] = v;
    return out;
}
```

## Sorting objects and custom orders in Java

```java
Integer[] boxed = {3, 1, 2};
Arrays.sort(boxed, Collections.reverseOrder());                 // descending (needs objects, not int[])
int[][] intervals = ...;
Arrays.sort(intervals, (x, y) -> Integer.compare(x[0], y[0]));  // by first element
list.sort(Comparator.comparingInt((int[] p) -> p[1]).thenComparingInt(p -> p[0]));
```
> ⚠️ Avoid `(x, y) -> x - y` as a comparator: it overflows for large or negative values. Use `Integer.compare`.

---

Next: [patterns.md](patterns.md)
