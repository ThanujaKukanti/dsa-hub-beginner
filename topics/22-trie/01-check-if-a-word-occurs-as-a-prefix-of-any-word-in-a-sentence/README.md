# Check If a Word Occurs As a Prefix of Any Word in a Sentence

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#1455 Check If a Word Occurs As a Prefix of Any Word in a Sentence](https://leetcode.com/problems/check-if-a-word-occurs-as-a-prefix-of-any-word-in-a-sentence/) &nbsp;·&nbsp; **Topic:** Trie (Prefix Tree)

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-counting-words-with-a-given-prefix/README.md)

## Problem

Given a `sentence` of words separated by single spaces and a `searchWord`, return the **1-indexed** position of the **first** word in the sentence that has `searchWord` as a prefix, or `-1` if there is none.

**Example 1**
```
Input:  sentence = "i love eating burger", searchWord = "burg"
Output: 4
```

**Example 2**
```
Input:  sentence = "this problem is an easy problem", searchWord = "pro"
Output: 2          ("problem" at positions 2 and 6 → the first one)
```

**Example 3**
```
Input:  sentence = "i am tired", searchWord = "you"
Output: -1
```

**Constraints:** `1 <= sentence.length <= 100`, `1 <= searchWord.length <= 10`, lowercase letters and single spaces.

## Your task

1. Open [`PrefixOfWordInSentence.java`](PrefixOfWordInSentence.java) and write your code where it says `TODO`.
2. Run it from this folder: `java PrefixOfWordInSentence.java` (or `./judge.sh PrefixOfWordInSentence` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Split the sentence into words and check each one with `startsWith`.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

No split needed: scan the sentence; at the start of each word, compare characters with searchWord.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Prefix check** (single query → no trie needed).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Approach 1: split**
```
words = sentence.split(" ")
for i: if words[i].startsWith(searchWord): return i + 1
return -1
```

**Approach 2: one scan, no extra strings**
Track the word number; at each word start (index 0 or after a space), compare the next `len(searchWord)` characters.

**Why no trie?** One query against a few words: a trie would cost more to build than the whole scan. A trie pays off with **many** queries against the **same** words (autocomplete). Saying *when* a trie is worth it is part of the answer.

**Complexity:** Time **O(n)** for the sentence length (each word compared up to |searchWord| chars), Space O(n) for the split version, O(1) for the scan.

**Pitfall:** `sentence.indexOf(searchWord)` finds the substring **anywhere** (e.g. "burg" inside "hamburger"), not only at word starts.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class PrefixOfWordInSentence {

    public int isPrefixOfWord(String sentence, String searchWord) {
        String[] words = sentence.split(" ");
        for (int i = 0; i < words.length; i++) {
            if (words[i].startsWith(searchWord)) return i + 1;
        }
        return -1;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: burg
2. example 2: first of two matches
3. example 3: none
4. substring inside a word is NOT a prefix
5. search word longer than the word
6. whole word matches

</details>

---

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-counting-words-with-a-given-prefix/README.md)
