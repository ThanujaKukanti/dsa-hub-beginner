# Reverse String

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#344 Reverse String](https://leetcode.com/problems/reverse-string/) &nbsp;·&nbsp; **Topic:** Two Pointers

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-valid-palindrome/README.md)

## Problem

Reverse a string given as a character array `s`. Do it **in place** with O(1) extra memory.

**Example 1**
```
Input:  s = ['h','e','l','l','o']
Output: ['o','l','l','e','h']
```

**Example 2**
```
Input:  s = ['H','a','n','n','a','h']
Output: ['h','a','n','n','a','H']
```

**Constraints:** `1 <= s.length <= 10^5`

## Your task

1. Open [`ReverseString.java`](ReverseString.java) and write your code where it says `TODO`.
2. Run it from this folder: `java ReverseString.java` (or `./judge.sh ReverseString` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Which two characters end up swapped with each other? The first and the last, the second and the second-to-last...

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Two pointers from opposite ends**, swapping as they move inward.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Algorithm**
```
l = 0, r = n - 1
while l < r: swap(s[l], s[r]); l++; r--
```

**Dry run** `h e l l o` → swap h/o → `o e l l h` → swap e/l → `o l l e h` → l == r (middle 'l') → stop.

**Complexity:** Time **O(n)** (n/2 swaps), Space **O(1)**.

**Recursive version:** `rev(l, r) { if (l >= r) return; swap; rev(l+1, r-1); }` also works, but uses O(n) call-stack space. Good to mention when discussing recursion vs iteration.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class ReverseString {

    public void reverseString(char[] s) {
        for (int l = 0, r = s.length - 1; l < r; l++, r--) {
            char t = s[l];
            s[l] = s[r];
            s[r] = t;
        }
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1: hello
2. example 2: Hannah
3. edge: single char
4. even length: ab
5. [perf] length 100000

</details>

---

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-valid-palindrome/README.md)
