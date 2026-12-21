# Baseball Game

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#682 Baseball Game](https://leetcode.com/problems/baseball-game/) &nbsp;·&nbsp; **Topic:** Stack

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-valid-parentheses/README.md)

## Problem

You keep score for a game with strange rules. Start with an empty record. `operations[i]` is one of:
- an integer `x`: record a new score `x`,
- `"+"`: record a new score that is the **sum of the previous two** scores,
- `"D"`: record a new score that is **double the previous** score,
- `"C"`: **invalidate** the previous score (remove it).

Return the sum of all scores in the record after all operations. All operations are valid.

**Example 1**
```
Input:  ops = ["5","2","C","D","+"]
Output: 30
record: [5] → [5,2] → [5] → [5,10] → [5,10,15]  → 5 + 10 + 15 = 30
```

**Example 2**
```
Input:  ops = ["5","-2","4","C","D","9","+","+"]
Output: 27
record: [5,-2,-4,9,5,14]
```

**Constraints:** `1 <= operations.length <= 1000`; integers are in `[-3 * 10^4, 3 * 10^4]`.

## Your task

1. Open [`BaseballGame.java`](BaseballGame.java) and write your code where it says `TODO`.
2. Run it from this folder: `java BaseballGame.java` (or `./judge.sh BaseballGame` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Every operation only looks at the **most recent** scores. Which data structure gives you the latest item?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Stack. For "+", pop the top, peek the next, push the top back, then push the sum.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Simulate a history of operations with a stack.**

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Algorithm**
```
stack = []
for op in ops:
    "+": top = pop(); newScore = top + peek(); push(top); push(newScore)
    "D": push(2 * peek())
    "C": pop()
    else: push(parseInt(op))
return sum(stack)
```

**Dry run (example 1):** push 5, push 2, C → pop 2, D → push 10, + → 10 + 5 = 15 → stack [5,10,15] → **30**.

**Complexity:** Time **O(n)**, Space **O(n)**.

**Alternative:** an `int[]` with a size pointer works the same way (you need random access to the last two, and an array gives that directly).

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class BaseballGame {

    public int calPoints(String[] operations) {
        Deque<Integer> st = new ArrayDeque<>();
        for (String op : operations) {
            switch (op) {
                case "+": {
                    int top = st.pop();
                    int sum = top + st.peek();
                    st.push(top);
                    st.push(sum);
                    break;
                }
                case "D": st.push(2 * st.peek()); break;
                case "C": st.pop(); break;
                default: st.push(Integer.parseInt(op));
            }
        }
        int total = 0;
        for (int s : st) total += s;
        return total;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1
2. example 2
3. cancel everything
4. single score
5. chain of doubles

</details>

---

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-valid-parentheses/README.md)
