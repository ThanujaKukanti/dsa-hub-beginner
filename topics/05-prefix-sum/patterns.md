# 05 · Prefix Sum — Patterns & Cheat Sheet

**Signals:** "sum of a range", "many queries on a fixed array", "left sum equals right sum", "running total", "cumulative", "number of subarrays with sum…".

---

## Pattern 1 · Running sum (in place)

```
nums:   [1, 2, 3, 4]
after:  [1, 3, 6, 10]        nums[i] += nums[i-1]
```
Problems: *Running Sum of 1d Array*.

## Pattern 2 · Running total with a running max (net change → level)

Heights from height changes: start at 0, add each gain, track the max.
```
gain:      -5   1   5   0  -7
altitude: 0 -5  -4   1   1  -6      max = 1
```
Problems: *Find the Highest Altitude*.

## Pattern 3 · Left sum vs right sum (balance point)

You don't need two arrays: `rightSum = total − leftSum − nums[i]`.
```
nums:      1   7   3   6   5   6        total = 28
leftSum:   0   1   8  11  17  22
right:    27  20  17  11   6   0
                       ↑ left 11 == right 11 → pivot index 3
```
Problems: *Find Pivot Index*.

## Pattern 4 · Precompute once, answer many range queries

```java
prefix[i+1] = prefix[i] + nums[i];        // build O(n)
sum(l, r)   = prefix[r+1] - prefix[l];     // each query O(1)
```
Problems: *Range Sum Query - Immutable*.

## Coming in Level 2 / 3

| Pattern | Idea | Example |
|---|---|---|
| Prefix sum + HashMap | subarray `(j, i]` has sum k ⇔ `prefix[i] − prefix[j] = k` | Subarray Sum Equals K, Contiguous Array |
| Prefix modulo | equal `prefix % k` ⇒ the subarray between is divisible by k | Continuous Subarray Sum |
| Prefix products | product except self = prefix × suffix | Product of Array Except Self |
| 2-D prefix sums | O(1) sum of any rectangle | Range Sum Query 2D |
| Difference array | many range additions, then one rebuild | Corporate Flight Bookings, Car Pooling |
| Prefix + monotonic deque | shortest subarray with sum ≥ K (negatives allowed) | Level 3 |

## Cheat sheet

```java
long[] p = new long[n + 1];
for (int i = 0; i < n; i++) p[i + 1] = p[i] + a[i];
long rangeSum = p[r + 1] - p[l];                 // inclusive [l, r]
long total = p[n];
long leftOf_i = p[i], rightOf_i = p[n] - p[i + 1];
```

**Common bugs:** off-by-one between `prefix[r]` and `prefix[r+1]` (draw the array!) · int overflow on big sums · recomputing the total inside a loop (that makes it O(n²)).
