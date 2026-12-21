# 02 · Strings — Patterns & Cheat Sheet

**Signals:** letters, words, characters, "anagram", "palindrome", "unique character", "can be formed from", "pattern / mapping".

---

## Pattern 1 · Character frequency array

The workhorse of string problems. For lowercase letters use `int[26]`; for any ASCII use `int[128]`.

```
s = "leetcode"
          a b c d e f g h i j k l m n o p q r s t u v w x y z
freq =   [0 0 1 1 3 0 0 0 0 0 0 1 0 0 1 0 0 0 0 1 0 0 0 0 0 0]
```

```java
int[] freq = new int[26];
for (char c : s.toCharArray()) freq[c - 'a']++;
```
- **Two passes:** pass 1 counts, pass 2 answers (*First Unique Character*).
- **Supply vs demand:** count the supply, then consume it (*Ransom Note*).

## Pattern 2 · One-to-one character mapping (bijection)

"Can `s` be turned into `t` by consistently replacing characters?" needs **two maps**: `s→t` *and* `t→s`. One map alone lets two different letters map to the same letter.

```
s = "badc"   t = "baba"
b→b ✓  a→a ✓  d→b ✗ (b is already the image of b)   → one map alone would miss this
```

```java
int[] sToT = new int[256], tToS = new int[256];   // 0 = unmapped
for (int i = 0; i < s.length(); i++) {
    char a = s.charAt(i), b = t.charAt(i);
    if (sToT[a] == 0 && tToS[b] == 0) { sToT[a] = b; tToS[b] = a; }
    else if (sToT[a] != b || tToS[b] != a) return false;
}
```
Problems: *Isomorphic Strings*. Same idea in Level 2: *Word Pattern*.

## Pattern 3 · Scan from the end

When the answer is at the end (last word, trailing digits), start from the end and skip what you don't need.

```
"fly me   to   the moon  "
                    ↑──↑ skip trailing spaces, then count letters until a space → 4
```
Problems: *Length of Last Word*.

## Pattern 4 · Symbol table + look-ahead rule

Map each symbol to a value, then apply a rule that peeks at the **next** symbol.

```
Roman "MCMXCIV":  M  C  M  X  C  I  V
values:          1000 100 1000 10 100 1 5
rule: if value < next value → subtract, else add
        +1000 −100 +1000 −10 +100 −1 +5 = 1994
```
Problems: *Roman to Integer*.

## Pattern 5 · Two pointers on strings

Palindromes, reversing, comparing from both ends: see topic 03 (Two Pointers).

## Pattern 6 · Build output with StringBuilder

Never use `+=` in a loop. Append to a `StringBuilder`, and `reverse()` at the end if you built it backwards.

## Coming in Level 2 / 3

- Sliding window on strings (longest substring without repeats, permutation in string)
- Expand-around-center for palindromes
- Grouping by signature (group anagrams)
- String parsing / decoding (decode string with a stack)
- Pattern matching: **KMP**, **Rabin-Karp** rolling hash, **Z-function** (Level 3)

## Cheat sheet

| Task | Code |
|---|---|
| letter → index | `c - 'a'` |
| index → letter | `(char) ('a' + i)` |
| digit char → int | `c - '0'` |
| is letter/digit | `Character.isLetterOrDigit(c)` |
| lowercase | `Character.toLowerCase(c)` |
| compare content | `s.equals(t)` (never `==`) |
| build efficiently | `StringBuilder` |
| sorted signature | `char[] a = s.toCharArray(); Arrays.sort(a); new String(a)` |

**Common bugs:** `substring` end index is exclusive · `split` on leading spaces gives an empty first token · mixing `char` and `int` in `+` (`'a' + 1` is `98`, not `"a1"`).
