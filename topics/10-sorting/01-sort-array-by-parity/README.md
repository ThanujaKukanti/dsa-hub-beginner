# Sort Array By Parity

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#905 Sort Array By Parity](https://leetcode.com/problems/sort-array-by-parity/) &nbsp;·&nbsp; **Topic:** Sorting

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-height-checker/README.md)

## Problem

Given an integer array `nums`, move all the **even** integers to the beginning, followed by all the **odd** integers. Return **any** array that satisfies this condition.

**Example 1**
```
Input:  nums = [3,1,2,4]
Output: [2,4,3,1]  ([4,2,3,1], [2,4,1,3] and [4,2,1,3] are also accepted)
```

**Example 2**
```
Input:  nums = [0]
Output: [0]
```

**Constraints:** `1 <= nums.length <= 5000`, `0 <= nums[i] <= 5000`

*(Several answers are valid, so the tests check the property, not one exact array.)*

## Your task

1. Open [`SortArrayByParity.java`](SortArrayByParity.java) and write your code where it says `TODO`.
2. Run it from this folder: `java SortArrayByParity.java` (or `./judge.sh SortArrayByParity` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

You don't need a full sort, just a partition: evens left, odds right.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Two pointers from both ends: if the left one is odd and the right one is even, swap them.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Partition in place with two pointers** (no full sort needed).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Approach 1:** sort with a comparator by parity → O(n log n). Works, but overkill.

**Approach 2: two-pass copy** → evens into a new array, then odds. O(n) time, O(n) space, and stable.

**Approach 3: in-place partition (optimal space)**
```
l = 0, r = n-1
while l < r:
    if nums[l] is even: l++
    else if nums[r] is odd: r--
    else: swap(nums[l], nums[r]); l++; r--
```

**Dry run** `[3,1,2,4]`: l=0 (3 odd), r=3 (4 even) → swap → `[4,1,2,3]` → l=1 (1 odd), r=2 (2 even) → swap → `[4,2,1,3]` → done.

**Complexity:** Time **O(n)**, Space **O(1)**.

**Same idea, Level 2:** *Sort Colors* (3 groups) uses a 3-pointer partition. This is also quicksort's partition step.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class SortArrayByParity {

    public int[] sortArrayByParity(int[] nums) {
        int l = 0, r = nums.length - 1;
        while (l < r) {
            if (nums[l] % 2 == 0) {
                l++;
            } else if (nums[r] % 2 == 1) {
                r--;
            } else {
                int t = nums[l];
                nums[l++] = nums[r];
                nums[r--] = t;
            }
        }
        return nums;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1: [3,1,2,4]
2. example 2: [0]
3. all odd [1,3,5]
4. all even [2,4,6]
5. odds then evens [1,1,2,2]

</details>

---

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-height-checker/README.md)
