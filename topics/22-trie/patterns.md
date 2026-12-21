# 22 · Trie — Patterns & Cheat Sheet

**Signals:** "prefix", "starts with", "autocomplete", "dictionary of words", "many queries against the same word list", "longest common prefix", "word search with a dictionary".

---

## Pattern 1 · Prefix check (with or without a trie)

For **one** query, `word.startsWith(prefix)` is enough: O(L). A trie pays off when you have **many queries** against the same set of words.
```
sentence "i love eating burger", searchWord "burg" → word 4 starts with it → 4
```
Problems: *Check If a Word Occurs As a Prefix of Any Word in a Sentence*, *Counting Words With a Given Prefix*.

## Pattern 2 · Count words through each node

Add `count` to each node; increment it along the insertion path. `countPrefix(p)` = count at the end of p's path.
```
insert "apple", "app", "apt":
root → a(3) → p(3) → p(2) → l(1) → e(1)
                   ↘ t(1)
countPrefix("ap") = 3
```

## Pattern 3 · Longest common prefix = the single-child path from the root

Insert all words; walk down from the root **while the node has exactly one child and isn't the end of a word**.
```
flower, flow, flight →  f → l → (o | i)  branch → "fl"
```
Problems: *Longest Common Prefix*. (Vertical scanning without a trie is equally good: O(total characters).)

## Pattern 4 · Trie + DFS (Level 2/3)

- Wildcard search: on `.`, try every child (*Design Add and Search Words*)
- Board search: walk the grid and the trie together (*Word Search II*)
- Replace with the shortest root (*Replace Words*)

## Pattern 5 · Bitwise trie (Level 3)

Insert numbers bit by bit (31 levels); greedily take the opposite bit to maximise XOR (*Maximum XOR of Two Numbers*).

## Coming in Level 2 / 3

- Implement Trie ★, Design Add and Search Words ★, Replace Words, Search Suggestions System
- Word Search II ★ (Level 3), Palindrome Pairs, Maximum XOR, Concatenated Words

## Cheat sheet

```java
class Node { Node[] next = new Node[26]; boolean end; int count; }

void insert(String w) {
    Node cur = root;
    for (char c : w.toCharArray()) {
        if (cur.next[c - 'a'] == null) cur.next[c - 'a'] = new Node();
        cur = cur.next[c - 'a'];
        cur.count++;                 // words passing through
    }
    cur.end = true;
}
```

| Want | Look at |
|---|---|
| exact word | end node exists && `end == true` |
| prefix exists | end node of the prefix exists |
| words with prefix | `count` at the prefix node, or DFS below it |
| LCP of all words | walk while exactly one child and not `end` |

**Common bugs:** forgetting the `end` flag ("app" found as a word just because "apple" exists) · `ch - 'a'` with uppercase or non-letters · building a trie for a single query (overkill).
