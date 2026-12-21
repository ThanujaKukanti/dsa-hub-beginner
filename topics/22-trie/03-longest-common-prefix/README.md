# Longest Common Prefix

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#14 Longest Common Prefix](https://leetcode.com/problems/longest-common-prefix/) &nbsp;·&nbsp; **Topic:** Trie (Prefix Tree)

[← Previous](../02-counting-words-with-a-given-prefix/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)

## Problem

Write a function to find the **longest common prefix** string among an array of strings. If there is none, return `""`.

**Example 1**
```
Input:  strs = ["flower","flow","flight"]
Output: "fl"
```

**Example 2**
```
Input:  strs = ["dog","racecar","car"]
Output: ""
```

**Constraints:** `1 <= strs.length <= 200`, `0 <= strs[i].length <= 200`, lowercase letters.

## Your task

1. Open [`LongestCommonPrefix.java`](LongestCommonPrefix.java) and write your code where it says `TODO`.
2. Run it from this folder: `java LongestCommonPrefix.java` (or `./judge.sh LongestCommonPrefix` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Compare column by column: is character `j` the same in every string? Stop at the first mismatch or at the end of the shortest string.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Trie view: insert all words; the answer is the path from the root while each node has exactly one child and no word ends there.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Vertical scanning**, or a **trie: single-child path from the root**.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Approach 1: vertical scanning (simple, optimal)**
```
for j in 0..len(strs[0])-1:
    c = strs[0][j]
    for each other string s:
        if j == len(s) or s[j] != c: return strs[0][0..j)
return strs[0]
```
It stops as soon as any string differs or ends: O(S) where S = total characters (worst case all equal).

**Approach 2: trie**
Insert all strings, then from the root follow the path while the current node has **exactly one child** and is **not the end of a word** (`["ab","abc"]` → stop at "ab", because "ab" ends there).

**Approach 3: sort, then compare only the first and last strings.** They are the most different, so their common prefix is everyone's. O(S log n).

**Dry run (vertical)** `["flower","flow","flight"]`: col 0 'f' ✓, col 1 'l' ✓, col 2 'o' vs 'i' ✗ → **"fl"**.

**Complexity:** vertical **O(S)** time, O(1) space. Trie: O(S) time and space, but it shines when the word list is reused for many LCP-with-query questions.

**Edge cases:** an empty string in the list → `""`; a single string → itself.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class LongestCommonPrefix {

    public String longestCommonPrefix(String[] strs) {
        String first = strs[0];
        for (int j = 0; j < first.length(); j++) {
            char c = first.charAt(j);
            for (int k = 1; k < strs.length; k++) {
                if (j == strs[k].length() || strs[k].charAt(j) != c) return first.substring(0, j);
            }
        }
        return first;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: flower, flow, flight
2. example 2: no common prefix
3. single string
4. contains an empty string
5. one word is a prefix of another
6. all identical

</details>

---

[← Previous](../02-counting-words-with-a-given-prefix/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)
