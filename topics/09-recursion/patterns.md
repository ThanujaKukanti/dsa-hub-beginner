# 09 · Recursion — Patterns & Cheat Sheet

**Signals:** the problem is defined in terms of itself ("f(n) depends on f(n−1)"), nested structures (trees, nested lists), "all ways / all combinations", divide in halves.

---

## Pattern 1 · Shrink by one (linear recursion)

```
f(n) = combine(n, f(n − 1)),   base: f(0) or f(1)
```
```java
boolean isPowerOfThree(int n) {
    if (n == 1) return true;                  // 3^0
    if (n <= 0 || n % 3 != 0) return false;
    return isPowerOfThree(n / 3);
}
```
Problems: *Power of Three*, *Add Digits* (recursive version).

## Pattern 2 · Branching recursion + memo

```
f(n) = f(n−1) + f(n−2)        → without memo O(2ⁿ), with memo O(n)
```
```java
int[] memo = new int[n + 1];   Arrays.fill(memo, -1);
int f(int n) { if (n < 2) return n; if (memo[n] != -1) return memo[n]; return memo[n] = f(n-1) + f(n-2); }
```
Problems: *Fibonacci Number*. Then DP: *Climbing Stairs*, *Tribonacci* (topic 25).

## Pattern 3 · Recursion → loop

Tail-recursive or linear recursion converts easily into a loop: same logic, O(1) space instead of O(depth).

```
recursive:  addDigits(n) = n < 10 ? n : addDigits(sumOfDigits(n))
loop:       while (n >= 10) n = sumOfDigits(n);
```

## Pattern 4 · Math shortcut after understanding the recursion

Once you see the pattern, a closed form sometimes exists:
- Add Digits → digital root `1 + (n − 1) % 9`
- Power of Three → `1162261467 % n == 0` (the largest power of 3 in an int)
- Fibonacci → matrix power in O(log n), or Binet's formula (floating point, risky)

Mention these as follow-ups **after** the clear recursive or iterative answer.

## Pattern 5 · Divide & conquer (preview)

Split into halves, solve each, combine: binary search (topic 11), merge sort (topic 10), tree height (topic 16).

## Recursion template

```java
ReturnType solve(State s) {
    if (isBase(s)) return baseAnswer(s);               // 1. base case(s) first
    if (memo.containsKey(s)) return memo.get(s);       // 2. (optional) memo
    ReturnType ans = combine(solve(smaller(s)) ...);   // 3. recurse on smaller inputs
    memo.put(s, ans);
    return ans;
}
```

## Checklist before you trust a recursive solution

- [ ] Does every call make the problem **strictly smaller**?
- [ ] Is every possible input eventually caught by a base case (including 0 and negatives)?
- [ ] What's the **max depth**? (Stack overflow risk beyond ~10⁴ in Java)
- [ ] Are subproblems repeated? → add memo
- [ ] Complexity = (number of distinct calls) × (work per call)

## Coming in Level 2 / 3

- Pow(x, n) (fast power, negative exponents), recursion on linked lists (reverse, merge)
- Backtracking (topic 21 here, then Level 2): subsets, permutations, combination sum
- Divide and conquer on arrays: merge sort counting, quickselect
- Memoised recursion → full DP

**Common bugs:** missing base case for 0 or negative input · mutating shared state without undoing it (backtracking) · exponential blow-up without memo · deep recursion on 10⁵-length input (use a loop instead).
