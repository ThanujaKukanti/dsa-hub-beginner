# 04 · Sliding Window — Patterns & Cheat Sheet

**Signals:** "contiguous subarray / substring", "of size k", "longest / shortest subarray such that…", "within distance k", "at most k distinct".

```mermaid
flowchart TD
    A[Contiguous range?] -->|no| X[Not a sliding window<br/>try hashing / two pointers / DP]
    A -->|yes| B{Window size given?}
    B -->|yes, k| F[Fixed window:<br/>add right, remove right-k]
    B -->|no| C{Condition breaks when<br/>the window grows?}
    C -->|yes| V[Variable window:<br/>grow right, shrink left while invalid]
    C -->|no, negatives break monotonicity| P[Prefix sums + hashmap<br/>or monotonic deque: Level 2/3]
```

---

## Pattern 1 · Fixed window: running sum

```
nums = [1,12,-5,-6,50,3], k = 4
sum(first 4) = 2 → slide: +50 −1 = 51 → +3 −12 = 42      best = 51 → avg 12.75
```
Problem: *Maximum Average Subarray I*.

## Pattern 2 · Fixed window: count / distinct check

For tiny windows (size 3) you can compare the elements directly. For bigger windows, keep a count array and a counter of "bad" characters (duplicates) that you update as chars enter and leave.
Problem: *Substrings of Size Three with Distinct Characters*.

## Pattern 3 · Window as a set ("seen within the last k")

Keep a `HashSet` holding only the last `k` elements. Each new element: if it's in the set → found; else add it, and remove the element that just fell out of range.

```
k = 2      nums: 1  2  3  1  2  3
                 └─ window ─┘          set = {2,3} when we reach index 3: 1 not in set
```
Problem: *Contains Duplicate II*.

## Pattern 4 · Growing window with a running minimum (stock pattern)

"Best `later − earlier`": for each day, the best buy is the **minimum so far**. The window is `[0..today]`, and you only track its minimum.

```
prices: 7  1  5  3  6  4
minSoFar 7  1  1  1  1  1
profit   0  0  4  2  5  3   → 5
```
Problem: *Best Time to Buy and Sell Stock*.

## Coming in Level 2 / 3

- Longest Substring Without Repeating Characters (variable + last-seen map)
- Longest Repeating Character Replacement (window with max frequency)
- Permutation in String / Find All Anagrams (fixed window + 26-count compare)
- Minimum Size Subarray Sum (variable, shrink while valid)
- **"Exactly K" = atMost(K) − atMost(K−1)** (Level 3)
- Sliding Window Maximum with a **monotonic deque** (Level 3)
- Minimum Window Substring (Level 3)

## Cheat sheet

```java
// fixed
for (int r = 0; r < n; r++) {
    add(a[r]);
    if (r >= k) remove(a[r - k]);
    if (r >= k - 1) record();
}

// variable (longest valid)
for (int l = 0, r = 0; r < n; r++) {
    add(a[r]);
    while (invalid()) remove(a[l++]);
    best = Math.max(best, r - l + 1);
}

// variable (shortest valid)
for (int l = 0, r = 0; r < n; r++) {
    add(a[r]);
    while (valid()) { best = Math.min(best, r - l + 1); remove(a[l++]); }
}
```

**Common bugs:** off-by-one in the window length (`r - l + 1`) · recording the answer before the first full fixed window · using integer division for averages (use `double`) · trying a sliding window on sums with negative numbers (shrinking no longer makes the sum smaller).
