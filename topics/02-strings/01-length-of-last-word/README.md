# Length of Last Word

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#58 Length of Last Word](https://leetcode.com/problems/length-of-last-word/) &nbsp;·&nbsp; **Topic:** Strings

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-first-unique-character-in-a-string/README.md)

## Problem

Given a string `s` of words and spaces, return the length of the **last word**. A word is a maximal run of non-space characters.

**Example 1**
```
Input:  s = "Hello World"
Output: 5
```

**Example 2**
```
Input:  s = "   fly me   to   the moon  "
Output: 4
```

**Example 3**
```
Input:  s = "luffy is still joyboy"
Output: 6
```

**Constraints:** `1 <= s.length <= 10^4`; only English letters and spaces; at least one word.

## Your task

1. Open [`LengthOfLastWord.java`](LengthOfLastWord.java) and write your code where it says `TODO`.
2. Run it from this folder: `java LengthOfLastWord.java` (or `./judge.sh LengthOfLastWord` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

You don't need to look at the whole string. Start from the end.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

First skip trailing spaces, then count characters until you hit a space or the start.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Scan from the end** with an index pointer.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Simple approach:** `s.trim().split(" +")` and take the last word's length. It's O(n) but allocates arrays and strings. Fine to mention; the interviewer usually wants the manual scan.

**Optimal scan from the end**
```
i = n - 1
while i >= 0 and s[i] == ' ': i--        // skip trailing spaces
len = 0
while i >= 0 and s[i] != ' ': len++, i-- // count the last word
return len
```

**Dry run** `"   fly me   to   the moon  "`: skip 2 trailing spaces → at 'n' → count n,o,o,m → space → stop → **4**.

**Complexity:** Time **O(n)** worst case (but only touches the tail in practice), Space **O(1)**.

**Edge cases:** a single word with no spaces (`"a"`) – the second loop stops at `i = -1`; trailing spaces only after the word.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class LengthOfLastWord {

    public int lengthOfLastWord(String s) {
        int i = s.length() - 1;
        while (i >= 0 && s.charAt(i) == ' ') i--;
        int len = 0;
        while (i >= 0 && s.charAt(i) != ' ') {
            len++;
            i--;
        }
        return len;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: \"Hello World\"
2. example 2: spaces everywhere
3. example 3: \"luffy is still joyboy\"
4. edge: single letter \"a\"
5. edge: one word + trailing spaces \"day   \"
6. edge: leading spaces \"   x\"

</details>

---

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-first-unique-character-in-a-string/README.md)
