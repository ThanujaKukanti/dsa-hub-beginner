# Summary Ranges

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#228 Summary Ranges](https://leetcode.com/problems/summary-ranges/) &nbsp;·&nbsp; **Topic:** Intervals

[← Previous](../01-determine-if-two-events-have-conflict/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-teemo-attacking/README.md)

## Problem

You're given a **sorted** array of **unique** integers `nums`. Return the smallest sorted list of ranges that covers all the numbers exactly. Each range `[a, b]` is written as:
- `"a->b"` if `a != b`,
- `"a"` if `a == b`.

**Example 1**
```
Input:  nums = [0,1,2,4,5,7]
Output: ["0->2","4->5","7"]
```

**Example 2**
```
Input:  nums = [0,2,3,4,6,8,9]
Output: ["0","2->4","6","8->9"]
```

**Constraints:** `0 <= nums.length <= 20`, `-2^31 <= nums[i] <= 2^31 - 1`, sorted, unique.

## Your task

1. Open [`SummaryRanges.java`](SummaryRanges.java) and write your code where it says `TODO`.
2. Run it from this folder: `java SummaryRanges.java` (or `./judge.sh SummaryRanges` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

A range continues while the next number is exactly the current number + 1.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Remember where the current run started; when the run breaks (or the array ends), output it.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Group consecutive runs into ranges** (two pointers).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Algorithm**
```
i = 0
while i < n:
    start = nums[i]
    while i + 1 < n and nums[i+1] == nums[i] + 1: i++
    add start == nums[i] ? "start" : "start->nums[i]"
    i++
```

**Dry run** `[0,1,2,4,5,7]`: run 0,1,2 → "0->2"; run 4,5 → "4->5"; run 7 → "7".

**Overflow trap:** with `nums[i] = Integer.MAX_VALUE`, computing `nums[i] + 1` overflows to `Integer.MIN_VALUE`. Here it can only be compared with a value after it, and there can't be one bigger than MAX_VALUE, so it's safe in Java. Writing `nums[i+1] - nums[i] == 1` instead **does** overflow for `[-2147483648, 2147483647]`. A test checks that.

**Complexity:** Time **O(n)**, Space **O(1)** extra.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class SummaryRanges {

    public List<String> summaryRanges(int[] nums) {
        List<String> res = new ArrayList<>();
        int i = 0, n = nums.length;
        while (i < n) {
            int start = nums[i];
            while (i + 1 < n && nums[i + 1] == nums[i] + 1) i++;
            res.add(start == nums[i] ? String.valueOf(start) : start + "->" + nums[i]);
            i++;
        }
        return res;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: [0,1,2,4,5,7]
2. example 2: [0,2,3,4,6,8,9]
3. empty array
4. single number
5. negatives: [-3,-2,-1,1]
6. overflow trap: [MIN, MAX]

</details>

---

[← Previous](../01-determine-if-two-events-have-conflict/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-teemo-attacking/README.md)
