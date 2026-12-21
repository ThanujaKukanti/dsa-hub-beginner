# Remove All Adjacent Duplicates In String

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#1047 Remove All Adjacent Duplicates In String](https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string/) &nbsp;·&nbsp; **Topic:** Stack

[← Previous](../02-valid-parentheses/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-backspace-string-compare/README.md)

## Problem

Given a string `s` of lowercase letters, repeatedly remove **two adjacent equal letters** until no more removals are possible. Return the final string (it's unique).

**Example 1**
```
Input:  s = "abbaca"
Output: "ca"
"abbaca" → remove "bb" → "aaca" → remove "aa" → "ca"
```

**Example 2**
```
Input:  s = "azxxzy"
Output: "ay"
```

**Constraints:** `1 <= s.length <= 10^5`

## Your task

1. Open [`RemoveAdjacentDuplicates.java`](RemoveAdjacentDuplicates.java) and write your code where it says `TODO`.
2. Run it from this folder: `java RemoveAdjacentDuplicates.java` (or `./judge.sh RemoveAdjacentDuplicates` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Rescanning the string after every removal is O(n²). After removing a pair, which two characters become neighbours?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Use the result itself as a stack: if the new char equals the top, pop; otherwise push. A StringBuilder works as the stack.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Cancel adjacent pairs with a stack** (StringBuilder as the stack).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Naive:** repeatedly search for a pair and delete it → O(n²) (each delete shifts the string).

**Stack (one pass)**
```
sb = ""
for c in s:
    if sb not empty and last char of sb == c: delete last char     // the pair cancels
    else: append c
return sb
```
After a removal, the char before the pair becomes the new top, which is exactly the "new neighbour".

**Dry run** `"abbaca"`

| c | stack |
|---|---|
| a | a |
| b | ab |
| b | a (bb cancelled) |
| a | (empty, aa cancelled) |
| c | c |
| a | ca |

**Complexity:** Time **O(n)**, Space **O(n)**.

**Follow-up (Level 2):** *Remove All Adjacent Duplicates II* removes **k** equal adjacent chars. Store `(char, count)` on the stack.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class RemoveAdjacentDuplicates {

    public String removeDuplicates(String s) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            int len = sb.length();
            if (len > 0 && sb.charAt(len - 1) == c) sb.deleteCharAt(len - 1);
            else sb.append(c);
        }
        return sb.toString();
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: abbaca
2. example 2: azxxzy
3. everything cancels: abba
4. odd run: aaa -> a
5. nothing to remove: abc
6. [perf] 100000 chars, cascading cancel (needs O(n))

</details>

---

[← Previous](../02-valid-parentheses/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-backspace-string-compare/README.md)
