# Concatenation of Array

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#1929 Concatenation of Array](https://leetcode.com/problems/concatenation-of-array/) &nbsp;·&nbsp; **Topic:** Arrays & Hashing

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-replace-elements-with-greatest-element-on-right-side/README.md)

## Problem

Given an integer array `nums` of length `n`, return an array `ans` of length `2n` where `ans[i] == nums[i]` and `ans[i + n] == nums[i]` for `0 <= i < n`. In other words, `ans` is `nums` followed by `nums` again.

**Example 1**
```
Input:  nums = [1,2,1]
Output: [1,2,1,1,2,1]
```

**Example 2**
```
Input:  nums = [1,3,2,1]
Output: [1,3,2,1,1,3,2,1]
```

**Constraints:** `1 <= n <= 1000`, `1 <= nums[i] <= 1000`

## Your task

1. Open [`ConcatenationOfArray.java`](ConcatenationOfArray.java) and write your code where it says `TODO`.
2. Run it from this folder: `java ConcatenationOfArray.java` (or `./judge.sh ConcatenationOfArray` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Create an array of size `2 * n`. Where does `nums[i]` go? It goes in two places.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Build the output directly with index arithmetic** (`ans[i]` and `ans[i + n]`).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Algorithm**

Allocate `ans = new int[2n]`. For each `i`: `ans[i] = nums[i]` and `ans[i + n] = nums[i]`.

```
nums = [1, 3, 2]          n = 3
ans  = [1, 3, 2, 1, 3, 2]
        i      i+n
```

**Complexity:** Time **O(n)**, Space **O(n)** for the output (required).

**Alternative:** `System.arraycopy(nums, 0, ans, 0, n); System.arraycopy(nums, 0, ans, n, n);` is the same complexity but faster in practice (a native block copy). Knowing the standard library is a plus in interviews.

**Generalisation:** to repeat k times, `ans[j] = nums[j % n]` for `j` in `0..k·n−1`. The modulo trick is also how *circular arrays* are handled (e.g. Next Greater Element II, Level 2).

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class ConcatenationOfArray {

    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int[] ans = new int[2 * n];
        for (int i = 0; i < n; i++) {
            ans[i] = nums[i];
            ans[i + n] = nums[i];
        }
        return ans;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1: [1,2,1]
2. example 2: [1,3,2,1]
3. edge: single element [7]
4. max size n=1000: length
5. max size n=1000: ans[1999]

</details>

---

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-replace-elements-with-greatest-element-on-right-side/README.md)
