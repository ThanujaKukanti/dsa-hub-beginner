# Sum of All Subset XOR Totals

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#1863 Sum of All Subset XOR Totals](https://leetcode.com/problems/sum-of-all-subset-xor-totals/) &nbsp;·&nbsp; **Topic:** Backtracking

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-binary-tree-paths/README.md)

## Problem

The **XOR total** of an array is the XOR of all its elements (`0` for an empty array). Given `nums`, return the **sum** of the XOR totals of **every subset** of `nums`. Subsets with the same elements at different positions count separately.

**Example 1**
```
Input:  nums = [1,3]
Output: 6
Subsets: [] → 0, [1] → 1, [3] → 3, [1,3] → 1 XOR 3 = 2.   0 + 1 + 3 + 2 = 6
```

**Example 2**
```
Input:  nums = [5,1,6]
Output: 28
```

**Example 3**
```
Input:  nums = [3,4,5,6,7,8]
Output: 480
```

**Constraints:** `1 <= nums.length <= 12`, `1 <= nums[i] <= 20`

## Your task

1. Open [`SubsetXorSum.java`](SubsetXorSum.java) and write your code where it says `TODO`.
2. Run it from this folder: `java SubsetXorSum.java` (or `./judge.sh SubsetXorSum` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

n ≤ 12 → there are at most 2¹² = 4096 subsets. Generate them all.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

DFS over indices: at each element, either include it (XOR it into the running value) or skip it. At the end, add the running XOR to the total.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Subsets: take or skip** (backtracking with the state passed as a parameter).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Backtracking**
```
dfs(i, xor):
    if i == n: return xor                  // one complete subset
    return dfs(i + 1, xor ^ nums[i])       // take nums[i]
         + dfs(i + 1, xor)                 // skip nums[i]
answer = dfs(0, 0)
```
The state is a single int passed by value, so there's nothing to undo.

**Dry run** `[1,3]`: leaves: take-take → 2, take-skip → 1, skip-take → 3, skip-skip → 0 → **6**.

**Complexity:** Time **O(2ⁿ)** (each leaf costs O(1)), Space **O(n)** recursion depth.

**Bitmask alternative:** loop `mask` from 0 to 2ⁿ − 1 and XOR the elements whose bits are set → O(n · 2ⁿ).

**O(n) math trick (great follow-up):** every bit that appears in **any** number is set in exactly half of all subset XORs. So the answer is `(OR of all nums) × 2^(n−1)`. For `[1,3]`: OR = 3, 3 × 2 = 6 ✓.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class SubsetXorSum {

    public int subsetXORSum(int[] nums) {
        return dfs(nums, 0, 0);
    }

    private int dfs(int[] nums, int i, int xor) {
        if (i == nums.length) return xor;
        return dfs(nums, i + 1, xor ^ nums[i]) + dfs(nums, i + 1, xor);
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: [1,3]
2. example 2: [5,1,6]
3. example 3: [3,4,5,6,7,8]
4. single [7]
5. duplicates [2,2]
6. max n=12 of 20s

</details>

---

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-binary-tree-paths/README.md)
