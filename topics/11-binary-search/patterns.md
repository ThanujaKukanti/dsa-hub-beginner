# 11 · Binary Search — Patterns & Cheat Sheet

**Signals:** "sorted", "O(log n)", "find the first / last …", "minimum X such that …", "maximum X such that …", huge ranges (up to 10⁹ or 2³¹).

```mermaid
flowchart TD
    A{What are you searching?} --> B[A value in a sorted array]
    A --> C[A boundary: first index where<br/>a condition becomes true]
    A --> D[A number in a range<br/>answer space, not an array]
    B --> B1["Closed template: lo ≤ hi<br/>Binary Search"]
    C --> C1["Half-open template: lo strictly below hi<br/>Search Insert, Next Letter, First Bad Version"]
    D --> D1[Search on answer with a check<br/>Sqrt x, Valid Perfect Square]
```

---

## Pattern 1 · Exact match

Classic closed template. Return `mid` on a hit, `-1` if the loop ends.
Problems: *Binary Search*.

## Pattern 2 · Lower bound (first index with `a[i] >= target`)

```
a = [1, 3, 5, 6], target = 4
     F  F  T  T     → first T at index 2 = insertion position
```
Problems: *Search Insert Position*. Upper bound (`a[i] > target`): *Find Smallest Letter Greater Than Target* (plus wrap-around).

## Pattern 3 · First true of a black-box predicate

You can't see the array, only ask `isBad(v)`. Same boundary template over `[1, n]`. Minimise the calls → O(log n).
Problems: *First Bad Version*.

## Pattern 4 · Search on the answer (numbers, not indices)

```
sqrt(8):  candidates 0..8
          k*k <= 8 ?   T T T F F F F F F
                           ↑ last true = 2
```
Watch overflow: compute `(long) mid * mid`.
Problems: *Sqrt(x)*, *Valid Perfect Square*.

## Avoiding the classic bugs

| Bug | Fix |
|---|---|
| `(lo + hi) / 2` overflows | `lo + (hi - lo) / 2` or `(lo + hi) >>> 1` |
| infinite loop with `lo < hi` and `lo = mid` | in the half-open template always use `lo = mid + 1` |
| `mid * mid` overflows int | `(long) mid * mid`, or compare `mid > x / mid` |
| off-by-one on the answer | write the predicate as F…F T…T and return the first T (or first T − 1) |
| empty array | closed template handles it (`hi = -1`) |

## Coming in Level 2 / 3

- Search in Rotated Sorted Array, Find Minimum in Rotated Sorted Array
- Search a 2D Matrix (flatten indices)
- Koko Eating Bananas, Capacity to Ship Packages, Split Array Largest Sum (search on answer)
- Find Peak Element (binary search on slope, unsorted array!)
- Time-Based Key-Value Store (floor search on timestamps)
- Median of Two Sorted Arrays (binary search on a partition, Level 3)

## Cheat sheet

```java
// exact
int lo = 0, hi = n - 1;
while (lo <= hi) { int mid = (lo + hi) >>> 1; if (a[mid] == t) return mid; if (a[mid] < t) lo = mid + 1; else hi = mid - 1; }

// first true in [lo, hi)
while (lo < hi) { int mid = (lo + hi) >>> 1; if (ok(mid)) hi = mid; else lo = mid + 1; }
return lo;

// last true = (first false) - 1
```
