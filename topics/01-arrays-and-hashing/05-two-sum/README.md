# Two Sum

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#1 Two Sum](https://leetcode.com/problems/two-sum/) &nbsp;·&nbsp; **Topic:** Arrays & Hashing

[← Previous](../04-valid-anagram/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../06-majority-element/README.md)

## Problem

Given an array of integers `nums` and an integer `target`, return the **indices** of the two numbers that add up to `target`. Exactly one solution exists, and you may not use the same element twice. Return the two indices in increasing order (LeetCode accepts any order; the tests here expect `[smaller, larger]`).

**Example 1**
```
Input:  nums = [2,7,11,15], target = 9
Output: [0,1]          (nums[0] + nums[1] == 9)
```

**Example 2**
```
Input:  nums = [3,2,4], target = 6
Output: [1,2]
```

**Example 3**
```
Input:  nums = [3,3], target = 6
Output: [0,1]
```

**Constraints:** `2 <= nums.length <= 10^4`, `-10^9 <= nums[i], target <= 10^9`, exactly one valid answer.

**Follow-up:** can you do better than O(n²)?

## Your task

1. Open [`TwoSum.java`](TwoSum.java) and write your code where it says `TODO`.
2. Run it from this folder: `java TwoSum.java` (or `./judge.sh TwoSum` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

For a number `x`, which other number do you need? Can you find out in O(1) whether you've already seen it?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Store each value's index in a HashMap. Check for `target - x` **before** inserting `x`.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Complement lookup**: a HashMap from value to index, one pass.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Brute force:** two nested loops checking every pair → **O(n²)** time, O(1) space.

**Sorting + two pointers** would be O(n log n), but sorting loses the original indices (you'd need to sort index pairs). Mention it, but it isn't the best here.

**One-pass HashMap (optimal)**

For each `nums[i]`, the partner must be `target − nums[i]`. If that value is already in the map, we're done; otherwise store `nums[i] → i`.

```
nums = [3, 2, 4], target = 6
i=0: need 3, map {}          → put 3→0
i=1: need 4, map {3:0}       → put 2→1
i=2: need 2, map {3:0, 2:1}  → found at 1 → return [1, 2]
```

Checking *before* inserting means an element can never pair with itself (e.g. `[3]` with target 6), yet `[3,3]` still works because the first 3 is in the map when the second arrives.

**Complexity:** Time **O(n)** average, Space **O(n)**.

**Follow-ups you may get**
- Input sorted? → two pointers in O(1) space (*Two Sum II*, Level 2).
- Return all pairs / count pairs → frequency map.
- Many queries on the same array → build the map once.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class TwoSum {

    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> indexOf = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            Integer j = indexOf.get(target - nums[i]);
            if (j != null) return new int[]{j, i};
            indexOf.put(nums[i], i);
        }
        return new int[0];
    }
}
```

</details>

<details>
<summary><b>🧪 What the 7 tests check</b></summary>

1. example 1: [2,7,11,15], t=9
2. example 2: [3,2,4], t=6
3. example 3: [3,3], t=6
4. negatives: [-3,4,3,90], t=0
5. can't reuse one element: [5,1,5], t=10
6. large values: [1e9,5,-1e9,2], t=7
7. [perf] n=1000000, answer at the end (needs O(n))

</details>

---

[← Previous](../04-valid-anagram/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../06-majority-element/README.md)
