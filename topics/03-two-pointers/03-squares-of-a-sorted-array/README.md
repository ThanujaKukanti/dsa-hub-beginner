# Squares of a Sorted Array

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#977 Squares of a Sorted Array](https://leetcode.com/problems/squares-of-a-sorted-array/) &nbsp;·&nbsp; **Topic:** Two Pointers

[← Previous](../02-valid-palindrome/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-move-zeroes/README.md)

## Problem

Given an integer array `nums` sorted in **non-decreasing** order, return an array of the **squares** of each number, also sorted in non-decreasing order.

**Example 1**
```
Input:  nums = [-4,-1,0,3,10]
Output: [0,1,9,16,100]
```

**Example 2**
```
Input:  nums = [-7,-3,2,3,11]
Output: [4,9,9,49,121]
```

**Constraints:** `1 <= nums.length <= 10^4`, `-10^4 <= nums[i] <= 10^4`, sorted.

**Follow-up:** squaring then sorting is O(n log n). Can you do O(n)?

## Your task

1. Open [`SquaresOfSortedArray.java`](SquaresOfSortedArray.java) and write your code where it says `TODO`.
2. Run it from this folder: `java SquaresOfSortedArray.java` (or `./judge.sh SquaresOfSortedArray` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Where is the largest square? It must be at one of the two ends of the array.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Compare the absolute values at both ends, put the bigger square at the **back** of the result, and move that pointer inward.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Two pointers from opposite ends, filling the result from the back.**

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Approach 1:** square everything, then `Arrays.sort` → **O(n log n)**.

**Approach 2 (O(n))**

Squares get bigger as you move **away from zero**. Negative numbers on the left produce big squares too, so the largest square is always at the left end or the right end. Take the bigger one, write it at the last free slot of the result, and move that pointer.

```
nums = [-4, -1, 0, 3, 10]
l=0 (-4→16), r=4 (10→100) → res[4]=100, r=3
l=0 (16),    r=3 (9)      → res[3]=16,  l=1
l=1 (1),     r=3 (9)      → res[2]=9,   r=2
l=1 (1),     r=2 (0)      → res[1]=1,   l=2
l=2 (0),     r=2          → res[0]=0
result = [0, 1, 9, 16, 100]
```

**Complexity:** Time **O(n)**, Space **O(n)** for the output (O(1) extra).

**Pitfall:** filling from the front doesn't work, because the *smallest* square is somewhere in the middle and you don't know where.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class SquaresOfSortedArray {

    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        int l = 0, r = n - 1;
        for (int k = n - 1; k >= 0; k--) {
            int left = nums[l] * nums[l], right = nums[r] * nums[r];
            if (left > right) {
                res[k] = left;
                l++;
            } else {
                res[k] = right;
                r--;
            }
        }
        return res;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: [-4,-1,0,3,10]
2. example 2: [-7,-3,2,3,11]
3. all negative [-5,-3,-1]
4. all positive [1,2,3]
5. edge: single [-3]
6. extremes [-10000,10000]

</details>

---

[← Previous](../02-valid-palindrome/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-move-zeroes/README.md)
