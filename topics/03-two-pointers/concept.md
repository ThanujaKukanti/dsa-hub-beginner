# 03 · Two Pointers — Concept

**Two pointers** means keeping two indices into the data and moving them according to a rule, so one pass replaces a nested loop: **O(n²) → O(n)**.

It isn't a data structure but a *technique*, and it works on arrays, strings and linked lists.

---

## The three shapes

### 1. Opposite ends (converging)

```
 L                         R
 ↓                         ↓
[1] [3] [4] [6] [8] [10] [12]
      L →             ← R          move toward each other until they meet
```
Use for: reversing, palindromes, pairs in a **sorted** array, "largest/smallest from both ends".

### 2. Same direction: reader and writer (fast/slow)

```
read  →  scans every element
write →  marks where the next "kept" element goes

[0] [1] [0] [3] [12]
 w   r                 nums[r]=1 kept → nums[w]=1, w++
```
Use for: removing/moving elements **in place**, deduplicating sorted arrays, compacting.

### 3. Two inputs, one pointer each (merge)

```
A: [1] [3] [5]        B: [2] [4] [6]
    i                     j
take the smaller of A[i], B[j], advance that pointer → [1,2,3,4,5,6]
```
Use for: merging sorted arrays/lists, checking subsequences, intersections.

---

## Why it works (and when it doesn't)

Two pointers is correct only when **each move safely throws away possibilities**. Example: in a sorted array looking for `a + b = target`:
- if `nums[L] + nums[R] < target`, then pairing `nums[L]` with *anything* left of R is even smaller, so `L` can never be part of an answer → move `L` right.
- if the sum is too big, by symmetry move `R` left.

No such argument? Then two pointers won't work (e.g. unsorted pair-sum → use a HashMap instead).

## Basic implementation: the three templates

```java
// 1) Opposite ends
int l = 0, r = n - 1;
while (l < r) {
    // look at a[l], a[r]; decide which side moves (or both)
    l++; r--;
}

// 2) Reader / writer (keep elements that satisfy a condition, in order)
int w = 0;
for (int r = 0; r < n; r++) {
    if (keep(a[r])) a[w++] = a[r];
}
// a[0..w-1] is the result

// 3) Merge two sorted arrays
int i = 0, j = 0, k = 0;
while (i < A.length && j < B.length) out[k++] = (A[i] <= B[j]) ? A[i++] : B[j++];
while (i < A.length) out[k++] = A[i++];
while (j < B.length) out[k++] = B[j++];
```

## Complexity

Each pointer only moves forward (or only backward), so the total number of moves is at most `n` (or `n + m`): **O(n) time, O(1) extra space**.

---

Next: [patterns.md](patterns.md)
