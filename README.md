# DSA in Java

Data Structures & Algorithms practice in **Java**, worked through day by day (Day 1 to Day 37) and organized by topic. Every problem has its own folder with a single runnable `Main.java`.

![Java](https://img.shields.io/badge/Java-25-orange) ![Problems](https://img.shields.io/badge/problems-95-blue) ![Topics](https://img.shields.io/badge/topics-14-green)

## Topics at a glance

| # | Topic | Problems | Core concepts |
|---|-------|:--------:|---------------|
| 01 | [Arrays, Sorting & Searching](#01-arrays-sorting--searching) | 7 | Bubble / selection / insertion / counting sort, linear & binary search, 2D arrays |
| 02 | [Strings](#02-strings) | 7 | Palindromes, anagrams, compression, character traversal |
| 03 | [Bit Manipulation](#03-bit-manipulation) | 2 | Bitwise AND, shifts, masks |
| 04 | [OOP](#04-object-oriented-programming) | 1 | Classes, inheritance, interfaces, encapsulation, static |
| 05 | [Recursion](#05-recursion) | 10 | Base case, recursive case, call stack, string recursion |
| 06 | [Divide & Conquer](#06-divide--conquer) | 6 | Merge sort, quick sort, binary search variants |
| 07 | [Backtracking](#07-backtracking) | 9 | Choose, explore, un-choose, board problems |
| 08 | [ArrayList & Two Pointers](#08-arraylist--two-pointers) | 4 | `ArrayList` API, nested lists, two-pointer technique |
| 09 | [Linked List](#09-linked-list) | 8 | Singly & doubly linked list, fast/slow pointers, reversal |
| 10 | [Stacks](#10-stacks) | 10 | LIFO, monotonic stack, parentheses problems |
| 11 | [Queues & Deque](#11-queues--deque) | 9 | FIFO, circular queue, queue/stack conversions, deque |
| 12 | [Greedy Algorithms](#12-greedy-algorithms) | 7 | Sorting + greedy choice, interval scheduling |
| 13 | [Binary Trees](#13-binary-trees) | 10 | Traversals, height, diameter, LCA, top view |
| 14 | [Binary Search Trees](#14-binary-search-trees) | 5 | BST insert / search / delete, range queries |
| - | [Projects](#projects) | 1 | OOP application: Airline Management System |

## Repository structure

```
dsa-java/
├── 01-arrays-and-sorting/
├── 02-strings/
├── 03-bit-manipulation/
├── 04-oop/
├── 05-recursion/
├── 06-divide-and-conquer/
├── 07-backtracking/
├── 08-arraylist-and-two-pointers/
├── 09-linked-list/
├── 10-stacks/
├── 11-queues/
├── 12-greedy/
├── 13-binary-trees/
├── 14-binary-search-trees/
└── projects/airline-management-system/
```

Each problem looks like `09-linked-list/detect-cycle/Main.java`.

## How to run

Use **JDK 25** (some files use the simplified `void main()` entry point).

```bash
cd 09-linked-list/detect-cycle
java Main.java
```

Or open the folder in IntelliJ IDEA and run `Main.java`.

---

## 01 Arrays, Sorting & Searching

| Day | Problem | What it covers |
|:---:|---------|----------------|
| 1 | [Bubble, optimised bubble & selection sort](01-arrays-and-sorting/insertion-and-bubble-sort) | Comparison sorts, early-exit optimisation |
| 2 | [Insertion sort & counting sort](01-arrays-and-sorting/insertion-sort-and-index-sort) | Shifting elements, counting array indexed by value |
| 2 | [Frequency count](01-arrays-and-sorting/frequency-count) | Brute force vs optimised counting |
| 3 | [Linear & binary search](01-arrays-and-sorting/binary-and-linear-search) | Search on sorted data, O(log n) |
| 3 | [Diagonal sum](01-arrays-and-sorting/diagonal-sum-2d) | 2D array traversal |
| 3 | [Spiral matrix](01-arrays-and-sorting/spiral-matrix) | Boundary shrinking on a matrix |
| 3 | [Staircase search](01-arrays-and-sorting/staircase-search-sorted-2d) | Search in a row/column sorted matrix |

## 02 Strings

| Day | Problem | What it covers |
|:---:|---------|----------------|
| 3 | [Capitalize string](02-strings/capitalize-string) | Character handling, `StringBuilder` |
| 3 | [Palindrome check](02-strings/palindrome-check) | Two-end comparison |
| 3 | [Direction problem](02-strings/direction-problem) | Shortest displacement from N/S/E/W moves |
| 4 | [Anagrams](02-strings/anagrams) | Comparing character frequencies |
| 4 | [String compression](02-strings/string-compression) | Run-length encoding |
| 7 | [String chaining](02-strings/string-chaining) | Counting words that occur as substrings |
| - | [Palindrome (scratch)](02-strings/palindrome-scratch) | Practice file |

## 03 Bit Manipulation

| Day | Problem | What it covers |
|:---:|---------|----------------|
| 5 | [Bit manipulation basics](03-bit-manipulation/bit-manipulation-basics) | Even/odd check using `n & 1` |
| 6 | [Clear bits in range](03-bit-manipulation/clear-bit-range) | Building masks with shifts |

## 04 Object-Oriented Programming

| Day | Problem | What it covers |
|:---:|---------|----------------|
| 7 | [OOP basics](04-oop/oop-basics) | Classes, getters/setters, inheritance (`Student` → `EngineeringStudent`), `interface Printable`, overriding, static methods |

## 05 Recursion

| Day | Problem | What it covers |
|:---:|---------|----------------|
| 8 | [Sum of n numbers](05-recursion/sum-of-n-numbers) | Base case + recursive case |
| 8 | [Factorial](05-recursion/factorial) | Linear recursion |
| 8 | [Fibonacci](05-recursion/fibonacci) | Multiple recursive calls |
| 8 | [Array is sorted](05-recursion/array-is-sorted) | Recursion on array index |
| 9 | [Tiling problem](05-recursion/tiling-problem) | Counting ways, Fibonacci pattern |
| 10 | [Remove string duplicates](05-recursion/remove-string-duplicates) | Recursion with a visited boolean array |
| 11 | Friends pairing | Work in progress |
| 12 | [Binary strings without consecutive 1s](05-recursion/binary-strings-no-consecutive-ones) | Generating strings with a constraint |
| 12 | [Digits to English words](05-recursion/digits-to-english-words) | Recursive digit processing |
| 12 | [Find occurrences](05-recursion/find-occurrences) | All matching indices via recursion |

## 06 Divide & Conquer

| Day | Problem | What it covers |
|:---:|---------|----------------|
| 13 | [Merge sort](06-divide-and-conquer/merge-sort) | Split, sort halves, merge, O(n log n) |
| 14 | [Quick sort](06-divide-and-conquer/quick-sort) | Pivot and partition |
| 14 | [Search in rotated sorted array](06-divide-and-conquer/search-in-rotated-sorted-array) | Modified binary search |
| 15 | [Majority element](06-divide-and-conquer/majority-element) | Brute force vs divide and conquer |
| 16 | [Inversion pair count](06-divide-and-conquer/inversion-pair-count) | Counting inside merge sort |
| 16 | [Merge sort for strings](06-divide-and-conquer/merge-sort-strings) | Merge sort on `String[]` |

## 07 Backtracking

| Day | Problem | What it covers |
|:---:|---------|----------------|
| 17 | [Subsets](07-backtracking/subsets) | Include / exclude decision tree |
| - | [Print subsets](07-backtracking/print-subsets) | Same pattern, string input |
| 17 | [Permutations](07-backtracking/permutations) | Choose each unused character |
| 17 | [Grid ways](07-backtracking/grid-ways) | Path counting, plus a combinatorics formula |
| 17 | [N-Queens](07-backtracking/n-queens) | Safety check on rows, columns, diagonals |
| 18 | [Sudoku solver](07-backtracking/sudoku) | Place digit, recurse, undo |
| 19 | [Rat in a maze](07-backtracking/rat-in-a-maze) | Path finding with a visited matrix |
| 19 | [Knight's tour](07-backtracking/knights-tour) | Move arrays, board backtracking |
| 21 | [Sudoku (optimised)](07-backtracking/sudoku-optimised) | Cleaner solver with validity check |

## 08 ArrayList & Two Pointers

| Day | Problem | What it covers |
|:---:|---------|----------------|
| 20 | [ArrayList basics](08-arraylist-and-two-pointers/arraylist-basics) | `add`, `get`, `set`, `remove`, `contains` and their complexities |
| 21 | [2D ArrayList](08-arraylist-and-two-pointers/2d-arraylist) | Nested `ArrayList<ArrayList<Integer>>` |
| 22 | [Pair sum (sorted)](08-arraylist-and-two-pointers/pair-sum-sorted-array) | Two pointers, O(n) |
| 22 | [Pair sum (rotated)](08-arraylist-and-two-pointers/pair-sum-rotated-array) | Two pointers with modular index |

## 09 Linked List

| Day | Problem | What it covers |
|:---:|---------|----------------|
| 23 | [Linked list basics](09-linked-list/linked-list-basics) | add first/last/middle, remove, search, reverse |
| 24 | [Delete nth node from end](09-linked-list/delete-nth-node-from-end) | Size-based and one-pass approach |
| 25 | [Palindrome linked list](09-linked-list/palindrome-linked-list) | Find middle, reverse second half, compare |
| 25 | [Detect a cycle](09-linked-list/detect-cycle) | Floyd's slow/fast pointers |
| 26 | [Remove cycle](09-linked-list/remove-cycle) | Cycle detection + unlinking |
| 26 | [Merge sort on linked list](09-linked-list/merge-sort-linked-list) | Mid finding, merge two lists |
| 26 | [Zig-zag linked list](09-linked-list/zigzag-linked-list) | Split, reverse, interleave |
| 26 | [Doubly linked list](09-linked-list/doubly-linked-list) | `prev`/`next`, add/remove at both ends, reverse |

## 10 Stacks

| Day | Problem | What it covers |
|:---:|---------|----------------|
| 27 | [Stack using ArrayList](10-stacks/stack-using-arraylist) | push, pop, peek, isEmpty |
| 27 | [Stack using linked list](10-stacks/stack-using-linked-list) | Same ADT, node-based |
| 28 | [Push at bottom](10-stacks/push-at-bottom) | Recursion with a stack |
| 28 | [Reverse a stack](10-stacks/reverse-a-stack) | Push-at-bottom + recursion |
| 28 | [Reverse string using stack](10-stacks/reverse-string-using-stack) | LIFO property |
| 28 | [Stock span](10-stacks/stock-span) | Monotonic stack of indices |
| 28 | [Next greater element](10-stacks/next-greater-element) | Monotonic stack |
| 29 | [Valid parentheses](10-stacks/valid-parentheses) | Matching brackets |
| 29 | [Duplicate parentheses](10-stacks/duplicate-parentheses) | Detecting redundant brackets |
| 29 | [Max area in histogram](10-stacks/max-area-in-histogram) | Next smaller left/right with a stack |

## 11 Queues & Deque

| Day | Problem | What it covers |
|:---:|---------|----------------|
| 30 | [Queue using array](11-queues/queue-using-array) | Fixed-size array queue |
| 30 | [Circular queue](11-queues/circular-queue-using-array) | Wrap-around indices, full/empty check |
| 30 | [Queue using linked list](11-queues/queue-using-linked-list) | Head and tail pointers |
| 30 | [Stack using two queues](11-queues/stack-using-two-queues) | Simulating LIFO with FIFO |
| 30 | [Queue using two stacks](11-queues/queue-using-two-stacks) | Simulating FIFO with LIFO |
| 30 | [Queue reversal](11-queues/queue-reversal) | Queue + stack |
| 30 | [Interleave two halves](11-queues/interleave-two-halves) | Splitting and merging a queue |
| 30 | [First non-repeating letter in a stream](11-queues/first-non-repeating-letter-in-stream) | Queue + frequency array |
| 31 | [Stack and queue using Deque](11-queues/stack-and-queue-using-deque) | `Deque` API |

## 12 Greedy Algorithms

| Day | Problem | What it covers |
|:---:|---------|----------------|
| 31 | [Fractional knapsack](12-greedy/fractional-knapsack) | Sort by value/weight ratio |
| 31 | [Indian coins](12-greedy/indian-coins) | Largest denomination first |
| 32 | [Min absolute difference pairs](12-greedy/min-absolute-difference-pairs) | Sort both arrays, pair by index |
| 32 | [Activity selection](12-greedy/activity-selection) | Sort by end time |
| 32 | [Max length chain of pairs](12-greedy/max-length-chain-of-pairs) | Sort pairs by second value |
| 32 | [Job sequencing](12-greedy/job-sequencing) | `Job` class, sort by profit, deadline slots |
| 32 | [Chocola problem](12-greedy/chocola-problem) | Cut costs in descending order, piece counters |

## 13 Binary Trees

| Day | Problem | What it covers |
|:---:|---------|----------------|
| 33 | [Build tree & traversals](13-binary-trees/build-tree-and-traversals) | Preorder build, preorder / inorder / postorder / level order |
| 33 | [Height, count & sum](13-binary-trees/height-count-and-sum-of-nodes) | Recursive tree metrics |
| 34 | [Diameter](13-binary-trees/diameter) | O(n) with an `info` class (height + diameter) |
| 34 | [Subtree of another tree](13-binary-trees/subtree-of-another-tree) | Identical-tree check |
| 34 | [Top view](13-binary-trees/top-view) | Horizontal distance, level order |
| 35 | [K-th level](13-binary-trees/kth-level) | Level-wise recursion |
| 35 | [Lowest common ancestor](13-binary-trees/lowest-common-ancestor) | Path method and recursive method |
| 35 | [Min distance between nodes](13-binary-trees/min-distance-between-nodes) | LCA + distance to each node |
| 35 | [K-th ancestor](13-binary-trees/kth-ancestor) | Return-value propagation |
| 36 | [Transform to sum tree](13-binary-trees/transform-to-sum-tree) | Post-order accumulation |

## 14 Binary Search Trees

| Day | Problem | What it covers |
|:---:|---------|----------------|
| 36 | [Build a BST](14-binary-search-trees/build-bst) | Insert, inorder gives sorted order |
| 36 | [Delete a node](14-binary-search-trees/delete-node) | Leaf, one child, two children (inorder successor) |
| 37 | [Search in a BST](14-binary-search-trees/search) | Left/right decision, O(h) |
| 37 | [Print in range](14-binary-search-trees/print-in-range) | Pruned inorder traversal |
| 37 | [Root to leaf paths](14-binary-search-trees/root-to-leaf-paths) | Path list with backtracking |

## Projects

| Project | What it covers |
|---------|----------------|
| [Airline Management System](projects/airline-management-system) | `Flight`, `Passenger`, `AirlineSystem` classes: add flights, add passengers, book / cancel seats, display details |

---

## Author

**Harshad Jadhav** · [GitHub](https://github.com/Harshad071) · [Portfolio](https://harshad-portfolio-psi.vercel.app)
