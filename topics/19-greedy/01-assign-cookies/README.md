# Assign Cookies

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#455 Assign Cookies](https://leetcode.com/problems/assign-cookies/) &nbsp;·&nbsp; **Topic:** Greedy

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-lemonade-change/README.md)

## Problem

Each child `i` has a greed factor `g[i]`: the minimum cookie size they'll be content with. Each cookie `j` has size `s[j]`. Each child gets **at most one** cookie, and child `i` is content if they get a cookie with `s[j] >= g[i]`. Maximise the number of content children.

**Example 1**
```
Input:  g = [1,2,3], s = [1,1]
Output: 1
```

**Example 2**
```
Input:  g = [1,2], s = [1,2,3]
Output: 2
```

**Constraints:** `1 <= g.length <= 3 * 10^4`, `0 <= s.length <= 3 * 10^4`, `1 <= g[i], s[j] <= 2^31 - 1`

## Your task

1. Open [`AssignCookies.java`](AssignCookies.java) and write your code where it says `TODO`.
2. Run it from this folder: `java AssignCookies.java` (or `./judge.sh AssignCookies` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Would you rather give a big cookie to a not-very-greedy child, or save it?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Sort both arrays. Walk through the cookies from smallest; whenever a cookie satisfies the least greedy unsatisfied child, give it to them.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Greedy: sort both sides, match the smallest fit** (two pointers).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Algorithm**
```
sort(g); sort(s)
child = 0
for cookie in s (ascending):
    if child < len(g) and cookie >= g[child]: child++     // this child is content
return child
```
A cookie too small for the least greedy remaining child is too small for everyone, so skip it.

**Why it's optimal (exchange argument):** suppose an optimal assignment gives the least greedy child a cookie bigger than necessary. Swap in the smallest sufficient cookie: the child is still content, and the bigger cookie is now free for someone greedier. It's never worse, so the greedy choice is safe.

**Dry run** g=[1,2,3], s=[1,1]: cookie 1 → child(1) content → cookie 1 < 2 → skip → **1**.

**Complexity:** Time **O(n log n + m log m)** (sorting), Space O(log) for sorting.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class AssignCookies {

    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int child = 0;
        for (int j = 0; j < s.length && child < g.length; j++) {
            if (s[j] >= g[child]) child++;
        }
        return child;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1
2. example 2
3. no cookies
4. unsorted input
5. big values
6. [perf] 300000 each (needs sorting, not O(n*m))

</details>

---

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-lemonade-change/README.md)
