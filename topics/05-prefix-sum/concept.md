# 05 · Prefix Sum — Concept

A **prefix sum** array stores, at each position, the total of everything before it. After one O(n) pass, the sum of **any** range takes O(1).

---

## Building it

Use the "one extra slot" convention: `prefix[i]` = sum of the first `i` elements, so `prefix[0] = 0`.

```
index:      0    1    2    3    4
nums:     [ 3,   1,   4,   1,   5 ]

prefix: [ 0,  3,   4,   8,   9,  14 ]
          ↑   ↑
          p0  p1 = 3      p5 = 3+1+4+1+5 = 14
```

```java
int[] prefix = new int[n + 1];
for (int i = 0; i < n; i++) prefix[i + 1] = prefix[i] + nums[i];
```

## Range sum in O(1)

```
sum(nums[l..r]) = prefix[r + 1] − prefix[l]

sum(nums[1..3]) = prefix[4] − prefix[1] = 9 − 3 = 6     (1 + 4 + 1 ✓)

prefix: [0, 3, 4, 8, 9, 14]
            └──────────┘
          everything up to index 3, minus everything before index 1
```

**Why the extra slot?** Without it, a range starting at index 0 needs a special case (`prefix[r] − prefix[−1]`). With it, one formula works for every range.

## Cost

| | Without prefix sums | With prefix sums |
|---|---|---|
| build | - | O(n) once |
| one range query | O(n) | **O(1)** |
| q queries | O(n·q) | **O(n + q)** |

## Variations you'll meet

```
left sum + nums[i] + right sum = total        →  rightSum = total − leftSum − nums[i]
running sum (in place):   nums[i] += nums[i − 1]
prefix of altitudes:      altitude[i] = altitude[i−1] + gain[i−1]
2-D prefix sums:          P[r+1][c+1] = grid[r][c] + P[r][c+1] + P[r+1][c] − P[r][c]      (Level 2)
difference array:         add v to [l..r] in O(1): diff[l] += v, diff[r+1] −= v           (Level 2)
prefix sum + HashMap:     count subarrays with sum k: look up prefix − k                  (Level 2)
```

## Basic implementation: a reusable range-sum class

```java
class RangeSum {
    private final long[] prefix;            // long: sums of many ints can overflow int
    RangeSum(int[] nums) {
        prefix = new long[nums.length + 1];
        for (int i = 0; i < nums.length; i++) prefix[i + 1] = prefix[i] + nums[i];
    }
    long sum(int l, int r) { return prefix[r + 1] - prefix[l]; }   // inclusive l..r
}
```

> ⚠️ **Overflow:** 10⁵ values of 10⁹ sum to 10¹⁴, which doesn't fit in an `int` (max ≈ 2.1·10⁹). Use `long` when the constraints are large.

---

Next: [patterns.md](patterns.md)
