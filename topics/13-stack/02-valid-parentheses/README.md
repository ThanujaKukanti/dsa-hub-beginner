# Valid Parentheses

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#20 Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) &nbsp;·&nbsp; **Topic:** Stack

[← Previous](../01-baseball-game/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-remove-all-adjacent-duplicates-in-string/README.md)

## Problem

Given a string `s` containing only `'('`, `')'`, `'{'`, `'}'`, `'['` and `']'`, determine whether it is **valid**:
1. Open brackets are closed by the **same type** of bracket.
2. Open brackets are closed in the **correct order**.
3. Every close bracket has a matching open bracket.

**Example 1**
```
Input:  s = "()[]{}"
Output: true
```

**Example 2**
```
Input:  s = "(]"
Output: false
```

**Example 3**
```
Input:  s = "([)]"
Output: false      (the [ must close before the ))
```

**Example 4**
```
Input:  s = "{[]}"
Output: true
```

**Constraints:** `1 <= s.length <= 10^4`

## Your task

1. Open [`ValidParentheses.java`](ValidParentheses.java) and write your code where it says `TODO`.
2. Run it from this folder: `java ValidParentheses.java` (or `./judge.sh ValidParentheses` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

When you see a closing bracket, which opening bracket must it match? The most recent unmatched one.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Push openers onto a stack. On a closer, the stack must be non-empty and its top must be the matching opener. At the end, the stack must be empty.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Matching pairs with a stack.**

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Algorithm (push the expected closer)**
```
stack = []
for c in s:
    if c == '(': push(')')
    elif c == '[': push(']')
    elif c == '{': push('}')
    else:                                   // a closer
        if stack empty or pop() != c: return false
return stack is empty
```

**Dry run** `"([)]"`: push `)`, push `]`, see `)` → pop gives `]` ≠ `)` → **false**.

**Three ways to fail (test them all):**
| Input | Reason |
|---|---|
| `"(]"` | wrong type |
| `"]"` | closer with an empty stack |
| `"(("` | openers left at the end |

**Complexity:** Time **O(n)**, Space **O(n)**.

**Quick check:** an odd-length string can never be valid → return false immediately.

**Why a counter isn't enough:** with one type of bracket, a counter works (`+1` / `−1`, never negative, ends at 0). With several types, `"([)]"` has balanced counts but is invalid. Only a stack remembers the **order**.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class ValidParentheses {

    public boolean isValid(String s) {
        if (s.length() % 2 == 1) return false;
        Deque<Character> st = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(') st.push(')');
            else if (c == '[') st.push(']');
            else if (c == '{') st.push('}');
            else if (st.isEmpty() || st.pop() != c) return false;
        }
        return st.isEmpty();
    }
}
```

</details>

<details>
<summary><b>🧪 What the 8 tests check</b></summary>

1. example 1: ()[]{}
2. example 2: (]
3. example 3: ([)]
4. example 4: {[]}
5. closer first: ]
6. unclosed: ((
7. closers only: ))
8. deep nesting 10000 chars

</details>

---

[← Previous](../01-baseball-game/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-remove-all-adjacent-duplicates-in-string/README.md)
