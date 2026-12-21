# Valid Palindrome

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#125 Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) &nbsp;·&nbsp; **Topic:** Two Pointers

[← Previous](../01-reverse-string/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-squares-of-a-sorted-array/README.md)

## Problem

A phrase is a **palindrome** if, after converting all uppercase letters to lowercase and removing all non-alphanumeric characters, it reads the same forward and backward. Letters and digits are alphanumeric.

Given a string `s`, return `true` if it is a palindrome.

**Example 1**
```
Input:  s = "A man, a plan, a canal: Panama"
Output: true       ("amanaplanacanalpanama")
```

**Example 2**
```
Input:  s = "race a car"
Output: false
```

**Example 3**
```
Input:  s = " "
Output: true       (empty after cleaning)
```

**Constraints:** `1 <= s.length <= 2 * 10^5`; printable ASCII characters.

## Your task

1. Open [`ValidPalindrome.java`](ValidPalindrome.java) and write your code where it says `TODO`.
2. Run it from this folder: `java ValidPalindrome.java` (or `./judge.sh ValidPalindrome` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

You could build a cleaned copy and compare it with its reverse (O(n) extra space). Can you compare in place?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Two pointers from both ends; skip non-alphanumeric characters; compare lowercase versions.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Two pointers from opposite ends, skipping junk.**

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Approach 1 (extra space):** build `clean` with only lowercase alphanumerics, then check `clean.equals(reverse(clean))`. O(n) time, O(n) space.

**Approach 2 (O(1) space, optimal)**
```
l = 0, r = n-1
while l < r:
    while l < r and s[l] not alphanumeric: l++
    while l < r and s[r] not alphanumeric: r--
    if lower(s[l]) != lower(s[r]): return false
    l++, r--
return true
```

**Dry run** `"race a car"`: r/r ✓, a/a ✓, c/c ✓, e/**a** ✗ → false.

**Complexity:** Time **O(n)**, Space **O(1)**.

**Pitfalls**
- Digits count as alphanumeric: `"0P"` is **not** a palindrome (`'0' != 'p'`).
- Keep `l < r` inside the skip loops, or a string of only symbols runs out of bounds.

**Follow-up (Level 2):** *Valid Palindrome II*: may delete at most one character. On the first mismatch, try skipping the left char or the right char.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class ValidPalindrome {

    public boolean isPalindrome(String s) {
        int l = 0, r = s.length() - 1;
        while (l < r) {
            while (l < r && !Character.isLetterOrDigit(s.charAt(l))) l++;
            while (l < r && !Character.isLetterOrDigit(s.charAt(r))) r--;
            if (Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))) return false;
            l++;
            r--;
        }
        return true;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 7 tests check</b></summary>

1. example 1: A man, a plan...
2. example 2: race a car
3. example 3: single space
4. digits matter: 0P
5. only symbols: .,!?
6. mixed case + digits: Ab1 1bA
7. [perf] length 192000

</details>

---

[← Previous](../01-reverse-string/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-squares-of-a-sorted-array/README.md)
