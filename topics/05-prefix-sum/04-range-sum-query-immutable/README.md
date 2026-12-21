# Range Sum Query - Immutable

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#303 Range Sum Query - Immutable](https://leetcode.com/problems/range-sum-query-immutable/) &nbsp;·&nbsp; **Topic:** Prefix Sum

[← Previous](../03-find-pivot-index/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)

## Problem

Implement the class `NumArray`:
- `NumArray(int[] nums)` initialises the object with the array `nums`.
- `int sumRange(int left, int right)` returns the sum of `nums[left..right]` (inclusive).

`sumRange` may be called **many** times, so it must be fast.

**Example**
```
NumArray numArray = new NumArray([-2, 0, 3, -5, 2, -1]);
numArray.sumRange(0, 2);  // 1    (-2 + 0 + 3)
numArray.sumRange(2, 5);  // -1   (3 - 5 + 2 - 1)
numArray.sumRange(0, 5);  // -3
```

**Constraints:** `1 <= nums.length <= 10^4`, `-10^5 <= nums[i] <= 10^5`, up to `10^4` calls to `sumRange`.

*(In this file, `NumArray` is a nested class inside `RangeSumQueryImmutable`. Paste just the `NumArray` class into LeetCode.)*

## Your task

1. Open [`RangeSumQueryImmutable.java`](RangeSumQueryImmutable.java) and write your code where it says `TODO`.
2. Run it from this folder: `java RangeSumQueryImmutable.java` (or `./judge.sh RangeSumQueryImmutable` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Summing the range on every call is O(n) per query. What could you precompute in the constructor?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Store `prefix[i] = nums[0] + ... + nums[i-1]` (with `prefix[0] = 0`). Then `sumRange(l, r) = prefix[r+1] - prefix[l]`.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Prefix sum: precompute once, answer many range queries in O(1).**

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Naive:** loop from `left` to `right` on every call → O(n) per query, O(n·q) total = 10⁸ in the worst case.

**Prefix sums**
```
constructor: prefix = new int[n+1]
             for i: prefix[i+1] = prefix[i] + nums[i]
sumRange(l, r) = prefix[r+1] - prefix[l]
```

**Dry run** `[-2,0,3,-5,2,-1]` → prefix `[0,-2,-2,1,-4,-2,-3]`
- `sumRange(0,2) = prefix[3] − prefix[0] = 1 − 0 = 1` ✓
- `sumRange(2,5) = prefix[6] − prefix[2] = −3 − (−2) = −1` ✓

**Complexity:** constructor **O(n)**, each query **O(1)**, Space **O(n)**.

**Follow-ups**
- Values can be **updated** between queries → prefix sums break (an update costs O(n)). Use a Fenwick tree or segment tree: O(log n) for both (Level 3: *Range Sum Query - Mutable*).
- 2-D version → 2-D prefix sums (Level 2: *Range Sum Query 2D - Immutable*).

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class RangeSumQueryImmutable {

    static class NumArray {
        private final int[] prefix;

        public NumArray(int[] nums) {
            prefix = new int[nums.length + 1];
            for (int i = 0; i < nums.length; i++) prefix[i + 1] = prefix[i] + nums[i];
        }

        public int sumRange(int left, int right) {
            return prefix[right + 1] - prefix[left];
        }
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example: sumRange(0,2)
2. example: sumRange(2,5)
3. example: sumRange(0,5)
4. single cell sumRange(3,3)
5. edge: one element array
6. [perf] 5000000 queries on n=10000 (needs O(1) per query)

</details>

---

[← Previous](../03-find-pivot-index/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)
