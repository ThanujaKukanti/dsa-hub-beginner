# 02 · Strings — Concept

A string is an **array of characters** with extra rules. Most string problems are array problems wearing a costume.

---

## 1. Strings in Java are immutable

```java
String s = "cat";
s = s + "s";        // creates a NEW string "cats"; "cat" is unchanged
```

```
before:  s ──► "cat"
after:   s ──► "cats"      "cat" (still in memory, now garbage)
```

**Consequence:** building a string with `+` inside a loop copies everything each time → **O(n²)**.

```java
// ❌ O(n²): each += copies the whole string built so far
String out = "";
for (int i = 0; i < n; i++) out += i;

// ✅ O(n): StringBuilder is a growable char array (like ArrayList)
StringBuilder sb = new StringBuilder();
for (int i = 0; i < n; i++) sb.append(i);
String result = sb.toString();
```

## 2. Characters are small integers

Every `char` has a numeric code (ASCII / Unicode). That makes letters usable as array indices.

```
'a' = 97   'b' = 98   ...   'z' = 122
'A' = 65   ...              'Z' = 90
'0' = 48   ...              '9' = 57
```

```java
int idx = c - 'a';              // 'a'→0, 'b'→1, ... 'z'→25
char c2 = (char) ('a' + 2);      // 'c'
int digit = '7' - '0';           // 7
boolean lower = c >= 'a' && c <= 'z';
Character.isLetterOrDigit(c);  Character.isDigit(c);  Character.isLetter(c);
Character.toLowerCase(c);      Character.toUpperCase(c);
```

## 3. Essential String API and costs

| Call | Result | Cost |
|---|---|---|
| `s.length()` | number of chars | O(1) |
| `s.charAt(i)` | char at i | O(1) |
| `s.substring(i, j)` | chars `[i, j)` (j exclusive!) | O(j − i) |
| `s.indexOf("ab")` | first position or −1 | O(n·m) worst |
| `s.equals(t)` | content equality | O(n) |
| `s.compareTo(t)` | lexicographic order (<0, 0, >0) | O(n) |
| `s.toCharArray()` | `char[]` copy | O(n) |
| `s.split(" +")` | words (regex) | O(n) |
| `s.trim()` / `s.strip()` | remove outer spaces | O(n) |
| `String.valueOf(x)` / `Integer.parseInt(s)` | convert | O(digits) |

> ⚠️ **Never compare strings with `==`.** It compares references (memory addresses), not content. Always use `.equals()`.

## 4. StringBuilder API

```java
StringBuilder sb = new StringBuilder("abc");
sb.append('d');            // "abcd"
sb.insert(0, 'z');         // "zabcd"   (O(n), shifts)
sb.deleteCharAt(sb.length() - 1);   // remove last: O(1)
sb.setCharAt(0, 'y');
sb.reverse();              // in place, O(n)
sb.length();  sb.charAt(i);  sb.toString();
```

## 5. Basic implementation: reverse and palindrome check by hand

```java
static String reverse(String s) {
    char[] a = s.toCharArray();
    for (int i = 0, j = a.length - 1; i < j; i++, j--) {
        char t = a[i]; a[i] = a[j]; a[j] = t;
    }
    return new String(a);
}

static boolean isPalindrome(String s) {
    for (int i = 0, j = s.length() - 1; i < j; i++, j--)
        if (s.charAt(i) != s.charAt(j)) return false;
    return true;
}
```

## 6. Words and sentences

```
"  the sky  is blue "
   ↑ leading spaces, multiple spaces between words, trailing space
```
- `s.trim().split("\\s+")` gives the words (watch out: on an empty string it returns `[""]`).
- Manual parsing with an index pointer is often safer and faster.

---

Next: [patterns.md](patterns.md)
