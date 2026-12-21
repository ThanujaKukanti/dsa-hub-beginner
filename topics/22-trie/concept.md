# 22 · Trie (Prefix Tree) — Concept

A **trie** stores a set of strings as a tree of characters. Words that share a **prefix** share the same path from the root. It answers "is this a word?" and "does any word start with this prefix?" in **O(length of the query)**, however many words are stored.

---

## Picture

Words: `car`, `cat`, `cart`, `dog`

```
              (root)
             /      \
            c        d
            |        |
            a        o
           / \       |
          r*  t*     g*          * = a word ends here (isEnd = true)
          |
          t*
```
- `"ca"` is a **prefix** (the path exists) but not a word (no `*` on `a`).
- `"car"` and `"cart"` are both words: the end marker is needed because one word can be a prefix of another.

## Node structure

```java
class TrieNode {
    TrieNode[] children = new TrieNode[26];   // one slot per letter 'a'..'z'
    boolean isEnd;                             // a word ends at this node
    // optional extras: int count (words passing through), String word, ...
}
```
For bigger alphabets (Unicode, mixed case), use `Map<Character, TrieNode> children` instead of an array.

## Basic implementation: insert, search, startsWith

```java
class Trie {
    private final TrieNode root = new TrieNode();

    void insert(String word) {                       // O(L)
        TrieNode cur = root;
        for (char ch : word.toCharArray()) {
            int i = ch - 'a';
            if (cur.children[i] == null) cur.children[i] = new TrieNode();
            cur = cur.children[i];
        }
        cur.isEnd = true;
    }

    boolean search(String word) {                    // O(L)
        TrieNode node = walk(word);
        return node != null && node.isEnd;
    }

    boolean startsWith(String prefix) {              // O(L)
        return walk(prefix) != null;
    }

    private TrieNode walk(String s) {                // follow the path, null if it breaks
        TrieNode cur = root;
        for (char ch : s.toCharArray()) {
            cur = cur.children[ch - 'a'];
            if (cur == null) return null;
        }
        return cur;
    }
}
```

## Costs

| Operation | Trie | HashSet of words |
|---|---|---|
| insert word of length L | O(L) | O(L) (hashing) |
| exact search | O(L) | O(L) |
| **prefix search** | **O(L)** | O(total characters): check every word |
| list all words with a prefix | O(L + output) | O(total characters) |
| memory | up to 26 pointers per node | compact |

The trie wins whenever **prefixes** matter: autocomplete, spell checking, word games, IP routing (binary tries), and "maximum XOR" (bitwise trie, Level 3).

## Common augmentations

| Field | Enables |
|---|---|
| `int prefixCount` (incremented on insert along the path) | "how many words start with p" in O(L) |
| `String word` at the end node | recover the word directly during DFS (Word Search II) |
| `int endCount` | duplicates / counting exact words |

---

Next: [patterns.md](patterns.md)
