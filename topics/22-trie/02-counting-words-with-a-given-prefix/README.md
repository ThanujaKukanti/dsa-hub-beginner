# Counting Words With a Given Prefix

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#2185 Counting Words With a Given Prefix](https://leetcode.com/problems/counting-words-with-a-given-prefix/) &nbsp;·&nbsp; **Topic:** Trie (Prefix Tree)

[← Previous](../01-check-if-a-word-occurs-as-a-prefix-of-any-word-in-a-sentence/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-longest-common-prefix/README.md)

## Problem

Given an array of strings `words` and a string `pref`, return the number of strings in `words` that have `pref` as a **prefix**.

**Example 1**
```
Input:  words = ["pay","attention","practice","attend"], pref = "at"
Output: 2          ("attention", "attend")
```

**Example 2**
```
Input:  words = ["leetcode","win","loops","success"], pref = "code"
Output: 0
```

**Constraints:** `1 <= words.length <= 100`, `1 <= words[i].length, pref.length <= 100`, lowercase letters.

**Follow-up (this repo):** what if there were **many** different `pref` queries on the same word list? Build a trie with prefix counts.

## Your task

1. Open [`CountWordsWithPrefix.java`](CountWordsWithPrefix.java) and write your code where it says `TODO`.
2. Run it from this folder: `java CountWordsWithPrefix.java` (or `./judge.sh CountWordsWithPrefix` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

For a single prefix, `startsWith` on every word is all you need.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

For many queries: insert every word into a trie, incrementing a `count` on each node you pass. The answer to a query is the count at the node where the prefix ends.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Prefix check → trie with counts** for repeated queries.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Single query (what LeetCode asks)**
```
count = number of words w with w.startsWith(pref)
```
O(n · |pref|) time, O(1) space.

**Many queries: trie with prefix counts (shown in the solution)**
```
insert(word): walk/create nodes, cur.count++ at every node on the path
query(pref):  walk the prefix; if the path breaks → 0, else → node.count
```
Building costs O(total characters) once; each query then costs **O(|pref|)**, independent of how many words there are.

```
words: pay, attention, practice, attend
root → a(2) → t(2) → t(2) → e(2) → n(2) → t(1)…
     → p(2) → a(1) → y(1)
            → r(1) → …
query "at" → count 2 ✓
```

**Complexity (trie):** build O(total chars), query O(|pref|), Space O(total chars × 26) pointers worst case.

Both approaches are accepted here. Practise the trie version anyway: it's the building block for *Implement Trie* and *Word Search II* in later levels.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class CountWordsWithPrefix {

    public int prefixCount(String[] words, String pref) {
        Node root = new Node();
        for (String w : words) insert(root, w);
        return query(root, pref);
    }

    private static final class Node {
        Node[] next = new Node[26];
        int count;
    }

    private static void insert(Node root, String w) {
        Node cur = root;
        for (char ch : w.toCharArray()) {
            int i = ch - 'a';
            if (cur.next[i] == null) cur.next[i] = new Node();
            cur = cur.next[i];
            cur.count++;
        }
    }

    private static int query(Node root, String p) {
        Node cur = root;
        for (char ch : p.toCharArray()) {
            cur = cur.next[ch - 'a'];
            if (cur == null) return 0;
        }
        return cur.count;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1: at
2. example 2: code
3. prefix equals a whole word
4. prefix longer than every word
5. duplicates count twice

</details>

---

[← Previous](../01-check-if-a-word-occurs-as-a-prefix-of-any-word-in-a-sentence/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-longest-common-prefix/README.md)
