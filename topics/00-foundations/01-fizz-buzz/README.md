# Fizz Buzz

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#412 Fizz Buzz](https://leetcode.com/problems/fizz-buzz/) &nbsp;·&nbsp; **Topic:** Foundations: Big-O and the Java Toolkit

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-number-of-steps-to-reduce-a-number-to-zero/README.md)

## Problem

Given an integer `n`, return a list of strings `answer` (**1-indexed**) where:

- `answer[i] == "FizzBuzz"` if `i` is divisible by both 3 and 5,
- `answer[i] == "Fizz"` if `i` is divisible by 3,
- `answer[i] == "Buzz"` if `i` is divisible by 5,
- `answer[i] == i` (as a string) otherwise.

**Example 1**
```
Input:  n = 3
Output: ["1","2","Fizz"]
```

**Example 2**
```
Input:  n = 15
Output: ["1","2","Fizz","4","Buzz","Fizz","7","8","Fizz","Buzz","11","Fizz","13","14","FizzBuzz"]
```

**Constraints:** `1 <= n <= 10^4`

## Your task

1. Open [`FizzBuzz.java`](FizzBuzz.java) and write your code where it says `TODO`.
2. Run it from this folder: `java FizzBuzz.java` (or `./judge.sh FizzBuzz` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

The order of the checks matters. What happens to 15 if you check "divisible by 3" first?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

"Divisible by both 3 and 5" is the same as "divisible by 15".

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Simulation**: loop from 1 to n and apply the rules in the right order.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Intuition**

Just follow the rules, but check the *most specific* rule first. 15 is divisible by 3, by 5 and by 15. If you test `% 3` first you'd output "Fizz" and never reach "FizzBuzz".

**Algorithm**
1. For `i` from 1 to `n`:
   - `i % 15 == 0` → "FizzBuzz"
   - else `i % 3 == 0` → "Fizz"
   - else `i % 5 == 0` → "Buzz"
   - else `String.valueOf(i)`

**Complexity**
- Time **O(n)**: one constant-time check per number.
- Space **O(1)** extra (the output list itself is required).

**Edge cases:** `n = 1` → `["1"]`.

**Interview follow-up:** "What if they add 7 → Jazz?" Build the string by concatenating each matching word (`if (i%3==0) sb.append("Fizz"); if (i%5==0) sb.append("Buzz"); ...`, then use the number if the builder is still empty). That scales to any number of rules without an explosion of combined cases.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class FizzBuzz {

    public List<String> fizzBuzz(int n) {
        List<String> ans = new ArrayList<>(n);
        for (int i = 1; i <= n; i++) {
            if (i % 15 == 0) ans.add("FizzBuzz");
            else if (i % 3 == 0) ans.add("Fizz");
            else if (i % 5 == 0) ans.add("Buzz");
            else ans.add(String.valueOf(i));
        }
        return ans;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 7 tests check</b></summary>

1. example 1: n=3
2. n=5
3. example 2: n=15
4. edge: n=1
5. n=10000: last item
6. n=10000: size
7. n=10000: item 9990 is FizzBuzz

</details>

---

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-number-of-steps-to-reduce-a-number-to-zero/README.md)
