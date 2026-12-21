# Next Greater Element I

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#496 Next Greater Element I](https://leetcode.com/problems/next-greater-element-i/) &nbsp;·&nbsp; **Topic:** Stack

[← Previous](../05-implement-queue-using-stacks/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)

## Problem

The **next greater element** of `x` in an array is the first element to the **right** of `x` that is greater than `x`.

You're given two arrays of **distinct** integers, `nums1` and `nums2`, where `nums1` is a subset of `nums2`. For each `nums1[i]`, find its position in `nums2` and return its next greater element there, or `-1` if none exists.

**Example 1**
```
Input:  nums1 = [4,1,2], nums2 = [1,3,4,2]
Output: [-1,3,-1]
- 4: nothing greater to its right in nums2 → -1
- 1: next greater is 3
- 2: last element → -1
```

**Example 2**
```
Input:  nums1 = [2,4], nums2 = [1,2,3,4]
Output: [3,-1]
```

**Constraints:** `1 <= nums1.length <= nums2.length <= 1000`, values distinct, `0 <= values <= 10^4`.

**Follow-up:** O(nums1.length + nums2.length).

## Your task

1. Open [`NextGreaterElementI.java`](NextGreaterElementI.java) and write your code where it says `TODO`.
2. Run it from this folder: `java NextGreaterElementI.java` (or `./judge.sh NextGreaterElementI` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

First compute the next greater element for **every** value of nums2 and store it in a map. Then answering nums1 is just lookups.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Monotonic stack over nums2: while the new value is bigger than the stack's top, the top's next greater element is the new value (pop and record).

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Monotonic stack (decreasing)** + HashMap for the lookups.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Brute force:** for each x in nums1, find it in nums2 and scan right → O(n·m).

**Monotonic stack (O(n + m))**
```
nextGreater = {}
stack = []                         // values still waiting, decreasing from bottom to top
for x in nums2:
    while stack not empty and stack.top < x:
        nextGreater[stack.pop()] = x
    stack.push(x)
// leftovers have no next greater → default -1
answer[i] = nextGreater.getOrDefault(nums1[i], -1)
```

**Dry run** nums2 = `[1,3,4,2]`

| x | pops (answer) | stack after |
|---|---|---|
| 1 | - | [1] |
| 3 | 1→3 | [3] |
| 4 | 3→4 | [4] |
| 2 | - | [4,2] |

Map {1:3, 3:4}; 4 and 2 → −1. For nums1 `[4,1,2]` → `[-1,3,-1]` ✓.

**Why the stack stays decreasing:** anything smaller than the new value has just been answered and removed. Each value is pushed and popped at most once → O(m) total.

**Complexity:** Time **O(n + m)**, Space **O(m)**.

**Level 2 sequels:** *Next Greater Element II* (circular array: loop twice with `i % n`), *Daily Temperatures* (store indices to get distances).

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class NextGreaterElementI {

    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Map<Integer, Integer> nextGreater = new HashMap<>();
        Deque<Integer> st = new ArrayDeque<>();
        for (int x : nums2) {
            while (!st.isEmpty() && st.peek() < x) nextGreater.put(st.pop(), x);
            st.push(x);
        }
        int[] ans = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) ans[i] = nextGreater.getOrDefault(nums1[i], -1);
        return ans;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1
2. example 2
3. decreasing nums2: all -1
4. not the max, the FIRST greater
5. edge: single

</details>

---

[← Previous](../05-implement-queue-using-stacks/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)
