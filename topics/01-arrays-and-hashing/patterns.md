# 01 · Arrays & Hashing — Patterns & Cheat Sheet

**Signals for this topic:** "find duplicates", "count occurrences", "does a pair exist", "group things that are the same", "first unique".
**The core trick:** trade **O(n) memory** for **O(1) lookups**, and turn an O(n²) "compare every pair" into an O(n) single pass.

---

## Pattern 1 · Seen-set (have I met this before?)

```
nums: 1  2  3  1
      │  │  │  └─ 1 in seen? YES → duplicate found
      │  │  └──── add 3   seen = {1,2,3}
      │  └─────── add 2   seen = {1,2}
      └────────── add 1   seen = {1}
```

```java
Set<Integer> seen = new HashSet<>();
for (int x : nums) {
    if (!seen.add(x)) return true;   // add() returns false if x was already there
}
return false;
```
**Time O(n), Space O(n).** Alternative: sort and compare neighbours, O(n log n) time with O(1) extra space.
Problems: *Contains Duplicate*.

## Pattern 2 · Frequency counting

Count everything, then answer from the counts.

```java
int[] freq = new int[26];                 // small fixed alphabet → array
for (char c : s.toCharArray()) freq[c - 'a']++;

Map<Integer, Integer> cnt = new HashMap<>();   // general keys → HashMap
for (int x : nums) cnt.merge(x, 1, Integer::sum);
```
**Anagram trick:** add counts for one string and subtract for the other. Anagrams leave every counter at 0.
Problems: *Valid Anagram*, *Majority Element* (counting version), *First Unique Character* (topic 02).

## Pattern 3 · Complement lookup (pair with a target)

"Is there a pair `a + b = target`?" For each `x`, ask: **have I already seen `target − x`?**

```
target = 9
 i=0  x=2  need 7  map={}            → store 2→0
 i=1  x=7  need 2  map={2:0}  FOUND  → answer [0, 1]
```

```java
Map<Integer, Integer> indexOf = new HashMap<>();
for (int i = 0; i < nums.length; i++) {
    Integer j = indexOf.get(target - nums[i]);
    if (j != null) return new int[]{j, i};
    indexOf.put(nums[i], i);        // store AFTER checking, so an element can't pair with itself
}
```
Problems: *Two Sum*. Same idea later: *Subarray Sum Equals K* (prefix sums + map, Level 2).

## Pattern 4 · Traverse from the right with a running best

When each element's answer depends on **everything to its right**, walk backwards and keep a running max or min.

```
arr:        17  18   5   4   6   1
from right:                      → maxRight = -1
                              1 → answer -1, maxRight = 1
                          6     → answer 1,  maxRight = 6
                      4         → answer 6
                  5             → answer 6
             18                 → answer 6,  maxRight = 18
         17                     → answer 18
result:     18   6   6   6   1  -1
```
Problems: *Replace Elements with Greatest Element on Right Side*. Same idea: *Best Time to Buy and Sell Stock* (topic 04).

## Pattern 5 · Boyer-Moore voting (majority element in O(1) space)

Keep one **candidate** and a **counter**. Same value → +1, different → −1, counter hits 0 → new candidate. The majority element (more than n/2 copies) survives, because every other value can cancel at most one copy of it.

```
nums:      2  2  1  1  1  2  2
candidate: 2  2  2  2  1  1  2
count:     1  2  1  0  1  0  1     → answer 2
```

## Pattern 6 · Build the output directly (index arithmetic)

Many array problems just need careful indexing: `ans[i + n] = nums[i]`, `ans[n - 1 - i] = ...`.
Problems: *Concatenation of Array*.

## Coming in Level 2 / 3

- **Grouping by a canonical key** (Group Anagrams: key = sorted word or count signature)
- **Bucket sort by frequency** (Top K Frequent in O(n))
- **Prefix sum + HashMap** (Subarray Sum Equals K)
- **Index as hash / cyclic sort** (First Missing Positive, in O(1) space)
- **Encode/decode** strings, longest consecutive sequence via set

## Cheat sheet

| Need | Tool | Time |
|---|---|---|
| duplicate check | `HashSet.add` returns false | O(n) |
| count letters | `int[26]` | O(n) |
| count anything | `HashMap.merge(x, 1, Integer::sum)` | O(n) |
| pair sums to target | map value → index | O(n) |
| majority element | Boyer-Moore | O(n), O(1) space |
| answer depends on the right side | iterate right → left with a running max | O(n) |

**Common bugs:** inserting into the map *before* checking (pairs an element with itself) · comparing `Integer` objects with `==` · forgetting that `HashMap` iteration order is random.
