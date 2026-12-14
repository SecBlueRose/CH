# Algorithms and Data Structures — Assignment 1: Recursion

## 1. Student information

- **Student:** Konstantin Khan, group CS-2624
- **Barcode (student ID):** 262268
- **GitHub repository:** https://github.com/SecBlueRose/CH (code in `assignment-1/`)

## 2. Idea of the assignment

The assignment is about recursion: a function solves a problem by calling itself on a smaller version of the same problem until it reaches a base case that is answered directly. Every task is solved without loops, and every function counts how many times it was called, so we can see how the amount of work grows with the input. We also compare recursive solutions with very different numbers of calls (linear vs. logarithmic power, exponential Fibonacci-like recursion) and check that bad inputs give a clear message instead of a crash.

## 3. Parameters

Barcode 262268 → last four digits 2268 → **x = 2268**, **v = 8**.

## 4. Tasks

### Task 1 — Sum of digits in base b (`BaseDigitSum.java`)

`digitSum(n, b)` takes the last digit `n % b` and adds the digit sum of the rest `n / b`. Base case: `n == 0` → 0 (no digits left). Inputs with `b < 2` or `n < 0` print `Wrong input` (b = 1 would never make n smaller, b = 0 would divide by zero).

| Input | Result | Calls |
|---|---|---|
| 2268 10 | **18** | 5 |
| 2268 2 | **6** | 13 |
| 9045 10 (example) | 18 | 5 |
| 9045 2 (example) | 7 | 15 |

Number of calls = number of digits of n in base b + 1 (the last call is the base case n = 0).

![Task 1 output: 2268 10](images/Task%201/task1.png)

![Task 1 output: 2268 2](images/Task%201/task1%281%29.png)

### Task 2 — Maximum of an array (`ArrayMax.java`)

`findMax(arr, i)` returns the maximum of `arr[i..end]`. Base case: `i` is the last index → the answer is `arr[i]`. Otherwise it compares `arr[i]` with the maximum of the rest, `findMax(arr, i + 1)`, using `Math.max`. The array is also read recursively (`readArray`), so there are no loops. `n <= 0` prints a message because an empty array has no maximum.

| Input | Result | Calls of findMax |
|---|---|---|
| 6 / 3 -7 12 5 12 0 | 12 | 6 |
| 3 / -5 -2 -9 | -2 | 3 |
| 1 / 42 | 42 | 1 |
| 0 | Wrong input | – |

![Task 2 output: 6 / 3 -7 12 5 12 0](images/Task%202/task2.png)

![Task 2 output: 3 / -5 -2 -9](images/Task%202/task2%281%29.png)

![Task 2 output: 1 / 42](images/Task%202/task2%282%29.png)

![Task 2 output: 0 (wrong input)](images/Task%202/task2%283%29.png)

### Task 3 — aⁿ mod m (`PowerMod.java`)

- `powSlow` uses aⁿ = a · aⁿ⁻¹, so every call makes n smaller by 1.
- `powFast` uses aⁿ = (aⁿᐟ²)² (one more · a if n is odd), so every call halves n.

Base case for both: `n == 0` → `1 % m` (this also gives 0 when m = 1). Values are reduced mod m after every multiplication and `long` is used, so there is no overflow. A negative `a` is converted to a value from 0 to m − 1.

Example `3 13 1000` → 323. **My value: 3²²⁶⁸ mod 1000 = 761** (fast: 13 calls, slow: 2269 calls).

Prediction: `powSlow` needs n + 1 calls, `powFast` needs ⌊log₂ n⌋ + 2 calls.

| n | powSlow predicted | powSlow measured | powFast predicted | powFast measured |
|---|---|---|---|---|
| 10 | 11 | 11 | 5 | 5 |
| 100 | 101 | 101 | 8 | 8 |
| 1000 | 1001 | 1001 | 11 | 11 |

**Difference:** the slow version removes only 1 from n per call (linear, O(n)); the fast version halves n per call (logarithmic, O(log n)). For n = 1000 it is 1001 vs 11 calls.

**n = 1 000 000:** `powSlow` would need 1 000 001 nested calls. Every call stays on the call stack until the deeper call returns, and the stack is limited, so Java throws `StackOverflowError` (in my run after 9 424 calls; the program catches it and prints a message). `powFast` needs only 21 calls and works fine.

![Task 3 output: 3 13 1000](images/Task%203/task3.png)

![Task 3 output: 3 2268 1000](images/Task%203/task3%281%29.png)

![Task 3 output: n = 10](images/Task%203/task3%282%29.png)

![Task 3 output: n = 100](images/Task%203/task3%283%29.png)

![Task 3 output: n = 1000](images/Task%203/task3%284%29.png)

![Task 3 output: n = 1 000 000](images/Task%203/task3%285%29.png)

### Task 4 — G(n) = G(n−1) + G(n−2) (`FibonacciLike.java`)

Base cases G(0) = p and G(1) = q, otherwise two recursive calls. Results are not stored, so the same values are computed many times. `n < 0` prints a message; `n > 45` is refused because it would take too long.

**G(20) for p = 0, q = 1: 6765. G(20) for p = 2, q = 5: 42187** (both 21 891 calls).

| n | 5 | 10 | 15 | 20 |
|---|---|---|---|---|
| calls | 15 | 177 | 1973 | 21891 |

**Growth:** every +5 to n multiplies the number of calls by about 11, i.e. about 1.618 (golden ratio) per +1. calls(n) = calls(n−1) + calls(n−2) + 1 = 2·F(n+1) − 1, so the number of calls grows exponentially like the Fibonacci numbers themselves: each call splits into two, and the same subproblems (e.g. G(3)) are recomputed many times.

**How to make it faster:** store already computed values (memoization), so each G(k) is computed only once — about n calls; or pass the two previous values as parameters and make only one recursive call per step — O(n).

Tree of calls for G(5) (hand-drawn):

![G(5) call tree](images/Task%205/task5.jpg)

![Task 4 output: G(20), p = 0, q = 1](images/Task%204/task4.png)

![Task 4 output: G(20), p = 2, q = 5](images/Task%204/task4%281%29.png)

![Task 4 output: n = 5](images/Task%204/task4%282%29.png)

![Task 4 output: n = 10](images/Task%204/task4%283%29.png)

![Task 4 output: n = 15](images/Task%204/task4%284%29.png)

### Task 5 — Work by hand

Call stack of `digitSum(2268, 10)`:
`digitSum(2268) → 8 + digitSum(226) → 6 + digitSum(22) → 2 + digitSum(2) → 2 + digitSum(0) = 0`.
Returning back: 0 → 2 → 4 → 10 → 18. Result 18, 5 calls.

**mystery(v + 3) = mystery(11). Output: `11 9 7 5 3 1 1 3 5 7 9 11`**

Each call prints n before the recursive call and again after it. On the way down the calls print 11, 9, 7, 5, 3, 1; `mystery(-1)` stops immediately. On the way back the calls finish in reverse order (last in, first out on the stack), and each prints its n again: 1, 3, 5, 7, 9, 11. That is why the output is symmetric.

![Hand trace](images/Task%205/task5%281%29.jpg)

### Task 6 — Tower of Hanoi (`Hanoi.java`)

`hanoi(n, from, to, via)`: move n − 1 disks from `from` to `via`, move disk n to `to`, then move the n − 1 disks from `via` to `to`. Base case `n == 0`: nothing to move. `n < 0` or `n > 20` prints a message (n = 20 already prints over a million moves).

| n | 1 | 2 | 3 | 4 | 5 | 6 |
|---|---|---|---|---|---|---|
| moves | 1 | 3 | 7 | 15 | 31 | 63 |

**Formula: moves(n) = 2ⁿ − 1.**

**Why:** moves(n) = moves(n−1) + 1 + moves(n−1) = 2·moves(n−1) + 1 with moves(0) = 0, which gives 2ⁿ − 1. The biggest disk can move only when all smaller disks are on the third peg, so the tower of n − 1 disks has to be moved twice.

**n = 10, disk 3:** disk k moves 2ⁿ⁻ᵏ times, so disk 3 moves 2⁷ = **128** times (confirmed by counting the lines `disk 3:` in the output).

![Task 6 output, n = 4](images/Task%206/task6.png)

### Task 7 — Variant 8: partitions of n into non-increasing parts (`Partitions.java`)

`partition(remaining, maxPart, prefix)` builds the sum part by part. `maxPart` is the largest part still allowed, which keeps the parts non-increasing. Every call has two choices: use `maxPart` (remaining − maxPart, maxPart stays) or never use it again (maxPart − 1). Base cases: `remaining == 0` → print the prefix; `maxPart == 0` → dead end. `n < 1` or `n > 60` prints a message.

Example: 5 → `5 | 4 1 | 3 2 | 3 1 1 | 2 2 1 | 2 1 1 1 | 1 1 1 1 1` (7 partitions).

| n | partitions | calls | calls / partitions |
|---|---|---|---|
| 5 | 7 | 40 | 5.7 |
| 10 | 42 | 290 | 6.9 |
| 15 | 176 | 1421 | 8.1 |
| 20 | 627 | 5591 | 8.9 |

**Growth:** the number of calls follows the number of partitions p(n): every answer is a leaf of the call tree, and each answer costs only a few extra calls (about n/2). p(n) grows faster than any polynomial but slower than 2ⁿ (≈ e^(π√(2n/3)) / (4n√3)): from n = 10 to n = 20 the calls grow about 19 times, while 2ⁿ would grow 1024 times.

![Task 7 output: n = 5](images/Task%207/task7.png)

![Task 7 output: n = 10](images/Task%207/task7%281%29.png)

## 5. AI usage

- **Tool:** Claude (Anthropic), in Claude Code.
- **Purpose:** explanations of Java syntax (methods, arrays, `Scanner`, `static`) and of how recursion replaces loops; reviewing my code for Tasks (I wrote it myself and fixed the errors it pointed out); helping to format this report (structure, tables, screenshot layout) and checking my screenshots and hand-written work for mistakes.
