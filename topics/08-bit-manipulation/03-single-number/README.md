# Single Number

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#136 Single Number](https://leetcode.com/problems/single-number/) &nbsp;·&nbsp; **Topic:** Bit Manipulation

[← Previous](../02-power-of-two/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-missing-number/README.md)

## Problem

Given a non-empty integer array `nums` where every element appears **twice** except for one, find that single one.

You must use **linear time** and **constant extra space**.

**Example 1**
```
Input:  nums = [2,2,1]
Output: 1
```

**Example 2**
```
Input:  nums = [4,1,2,1,2]
Output: 4
```

**Example 3**
```
Input:  nums = [1]
Output: 1
```

**Constraints:** `1 <= nums.length <= 3 * 10^4`, `-3 * 10^4 <= nums[i] <= 3 * 10^4`

## Your task

1. Open [`SingleNumber.java`](SingleNumber.java) and write your code where it says `TODO`.
2. Run it from this folder: `java SingleNumber.java` (or `./judge.sh SingleNumber` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

A HashSet works in O(n) time but uses O(n) space. Which operation makes two equal numbers disappear?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

`x ^ x = 0` and `x ^ 0 = x`. XOR everything.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**XOR cancels pairs.**

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Approaches**

| Approach | Time | Space |
|---|---|---|
| HashSet add/remove | O(n) | O(n) |
| sort and scan pairs | O(n log n) | O(1) |
| `2·sum(set) − sum(nums)` | O(n) | O(n) |
| **XOR all** | **O(n)** | **O(1)** |

**Why XOR works:** XOR is commutative and associative, so you can mentally reorder the elements to put the pairs together: `(a^a) ^ (b^b) ^ … ^ single = 0 ^ … ^ single = single`.

```
4 ^ 1 = 5,  5 ^ 2 = 7,  7 ^ 1 = 6,  6 ^ 2 = 4   → 4
```

**Complexity:** Time **O(n)**, Space **O(1)**.

**Works with negatives too:** XOR is defined on all 32 bits, including the sign bit.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class SingleNumber {

    public int singleNumber(int[] nums) {
        int x = 0;
        for (int v : nums) x ^= v;
        return x;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: [2,2,1]
2. example 2: [4,1,2,1,2]
3. example 3: [1]
4. negatives [-1,-1,-2]
5. single is 0 [7,0,7]
6. [perf] n=30001

</details>

---

[← Previous](../02-power-of-two/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-missing-number/README.md)
