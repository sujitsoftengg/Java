# Java DSA Complete Roadmap — Beginner to Advanced

> **Goal:** Java mein Data Structures & Algorithms ko systematically zero se advanced/interview level tak learn, implement, practice aur revise karna.  
> **How to use:** Har topic ke lecture/reading ke baad notes banayein, Java mein implementation likhein, dry run karein, aur Easy → Medium → Hard problems practice karein.  
> **Suggested pace:** 2–3 hours/day; timeline apni availability aur pace ke hisaab se adjust karein.

---

## Table of Contents

- [Learning Workflow](#learning-workflow)
- [Phase 1 — Java Foundations](#phase-1--java-foundations)
  - [1. Java Fundamentals](#1-java-fundamentals)
  - [2. Object-Oriented Programming](#2-object-oriented-programming)
  - [3. Complexity Analysis](#3-complexity-analysis)
- [Phase 2 — Core Data Structures](#phase-2--core-data-structures)
  - [4. Arrays](#4-arrays)
  - [5. Strings](#5-strings)
  - [6. Searching](#6-searching)
  - [7. Sorting](#7-sorting)
  - [8. Recursion](#8-recursion)
  - [9. Backtracking](#9-backtracking)
- [Phase 3 — Problem-Solving Patterns](#phase-3--problem-solving-patterns)
  - [10. Two Pointers](#10-two-pointers)
  - [11. Sliding Window](#11-sliding-window)
  - [12. Prefix Sum and Range Queries](#12-prefix-sum-and-range-queries)
  - [13. Hashing](#13-hashing)
- [Phase 4 — Java Collections and Linear Structures](#phase-4--java-collections-and-linear-structures)
  - [14. Java Collections Framework](#14-java-collections-framework)
  - [15. Linked List](#15-linked-list)
  - [16. Stack](#16-stack)
  - [17. Queue and Deque](#17-queue-and-deque)
- [Phase 5 — Trees and Advanced Structures](#phase-5--trees-and-advanced-structures)
  - [18. Binary Trees](#18-binary-trees)
  - [19. Binary Search Tree](#19-binary-search-tree)
  - [20. Heap and Priority Queue](#20-heap-and-priority-queue)
  - [21. Trie](#21-trie)
  - [22. Graphs](#22-graphs)
  - [23. DSU and Range Structures](#23-dsu-and-range-structures)
- [Phase 6 — Algorithmic Techniques](#phase-6--algorithmic-techniques)
  - [24. Greedy](#24-greedy)
  - [25. Dynamic Programming](#25-dynamic-programming)
  - [26. Bit Manipulation](#26-bit-manipulation)
  - [27. Mathematics for DSA](#27-mathematics-for-dsa)
  - [28. Divide and Conquer](#28-divide-and-conquer)
  - [29. Advanced Topics](#29-advanced-topics)
- [Practice Platforms](#practice-platforms)
- [Daily Routine](#daily-routine)
- [Problem-Solving Checklist](#problem-solving-checklist)
- [Topic Notes Template](#topic-notes-template)
- [Progress Tracker](#progress-tracker)

---

## Learning Workflow

Use this cycle for **every topic**:

1. **Concept:** What is it, why is it needed, and where is it used?
2. **Lecture/reading:** Watch a focused lecture or read a tutorial.
3. **Notes:** Write the definition, diagram, key rules and examples.
4. **Implementation:** Implement the structure/algorithm in Java without copying.
5. **Dry run:** Trace the code by hand with sample and edge-case inputs.
6. **Easy practice:** Solve foundational problems.
7. **Medium practice:** Solve pattern-based problems.
8. **Hard practice:** Try advanced variations after the patterns are clear.
9. **Review:** Re-solve missed questions; review after 1 day, 7 days and about 30 days.

### Notes checklist for every topic

- [ ] Definition and purpose
- [ ] Working / step-by-step explanation
- [ ] Diagram or visual
- [ ] Java syntax and implementation
- [ ] Important methods / API
- [ ] Operations and variations
- [ ] Time and space complexity
- [ ] Problem-solving patterns
- [ ] Easy problems
- [ ] Medium problems
- [ ] Hard problems
- [ ] Edge cases and common mistakes
- [ ] Short revision notes

---

# Phase 1 — Java Foundations

## 1. Java Fundamentals

**Priority:** Essential | **Level:** Beginner

### 1.1 Java and Execution

- [ ] What is Java?
- [ ] Java features and use cases
- [ ] JDK, JRE and JVM
- [ ] Java compilation and execution
- [ ] Bytecode
- [ ] Platform independence
- [ ] Program structure and `main()`
- [ ] Packages and class basics

### 1.2 Variables and Data Types

- [ ] Variable declaration and initialization
- [ ] Local, instance and static variables
- [ ] Primitive types: `byte`, `short`, `int`, `long`, `float`, `double`, `char`, `boolean`
- [ ] Reference types
- [ ] Type casting: implicit and explicit
- [ ] Overflow and underflow
- [ ] Wrapper classes
- [ ] Autoboxing and unboxing

### 1.3 Operators

- [ ] Arithmetic
- [ ] Unary
- [ ] Relational
- [ ] Logical
- [ ] Assignment and compound assignment
- [ ] Bitwise
- [ ] Shift (`<<`, `>>`, `>>>`)
- [ ] Ternary
- [ ] Precedence and associativity

### 1.4 Input and Output

- [ ] `print()`, `println()`, `printf()`
- [ ] `Scanner`
- [ ] `BufferedReader`
- [ ] `InputStreamReader`
- [ ] `StringTokenizer`
- [ ] Fast input patterns for coding platforms
- [ ] Common input parsing pitfalls

### 1.5 Conditions

- [ ] `if`
- [ ] `if-else`
- [ ] `else-if`
- [ ] Nested conditions
- [ ] `switch`
- [ ] Switch expression basics

### 1.6 Loops

- [ ] `for`
- [ ] `while`
- [ ] `do-while`
- [ ] Nested loops
- [ ] `break`
- [ ] `continue`
- [ ] Loop invariants (introductory)
- [ ] Avoiding accidental infinite loops

### 1.7 Methods

- [ ] Method declaration and invocation
- [ ] Parameters and arguments
- [ ] Return values and `void`
- [ ] Method overloading
- [ ] Static and instance methods
- [ ] Scope
- [ ] Pass-by-value
- [ ] Recursion introduction

### 1.8 Beginner Problem Types

- [ ] Print patterns (stars, numbers, pyramids)
- [ ] Sum of digits
- [ ] Count digits
- [ ] Reverse a number
- [ ] Palindrome number
- [ ] Armstrong number
- [ ] Prime check
- [ ] Print primes in a range
- [ ] Factorial
- [ ] Fibonacci
- [ ] GCD and LCM
- [ ] Divisors / factors
- [ ] Perfect number
- [ ] Even / odd
- [ ] Basic arithmetic word problems

---

## 2. Object-Oriented Programming (OOP)

**Priority:** Essential | **Level:** Beginner–Intermediate

### 2.1 Classes and Objects

- [ ] Class and object
- [ ] Fields and methods
- [ ] Object creation
- [ ] Instance members
- [ ] Static members
- [ ] Object references

### 2.2 Constructors

- [ ] Default constructor
- [ ] Parameterized constructor
- [ ] Constructor overloading
- [ ] Constructor chaining
- [ ] `this`

### 2.3 Encapsulation

- [ ] Data hiding
- [ ] `private` members
- [ ] Getters and setters
- [ ] Validation in setters

### 2.4 Inheritance

- [ ] Single inheritance
- [ ] Multilevel inheritance
- [ ] Hierarchical inheritance
- [ ] `super`
- [ ] Method overriding

### 2.5 Polymorphism

- [ ] Compile-time polymorphism
- [ ] Runtime polymorphism
- [ ] Overloading
- [ ] Overriding
- [ ] Dynamic method dispatch

### 2.6 Abstraction

- [ ] Abstract class
- [ ] Abstract methods
- [ ] Interface
- [ ] Implementing interfaces
- [ ] Interface vs abstract class

### 2.7 Other Java Concepts

- [ ] Access modifiers
- [ ] `final`
- [ ] `static`
- [ ] Packages
- [ ] `Object` class
- [ ] `toString()`
- [ ] `equals()`
- [ ] `hashCode()`
- [ ] Reference vs object
- [ ] Memory basics (stack/heap at conceptual level)

### 2.8 Practice Projects / Exercises

- [ ] Student class
- [ ] Bank-account model (simulation only)
- [ ] Calculator class
- [ ] Custom `Node` class
- [ ] Custom tree-node class
- [ ] Custom graph-node class

---

## 3. Complexity Analysis

**Priority:** Essential | **Level:** Beginner–Intermediate

### 3.1 Time Complexity

- [ ] What complexity measures
- [ ] Input size `n`
- [ ] Counting operations
- [ ] Best, average and worst cases
- [ ] Amortized analysis (intro)

### 3.2 Asymptotic Notations

- [ ] Big-O
- [ ] Big-Omega
- [ ] Big-Theta
- [ ] Constant: `O(1)`
- [ ] Logarithmic: `O(log n)`
- [ ] Linear: `O(n)`
- [ ] Linearithmic: `O(n log n)`
- [ ] Quadratic: `O(n²)`
- [ ] Cubic: `O(n³)`
- [ ] Exponential: `O(2^n)`
- [ ] Factorial: `O(n!)`

### 3.3 Space Complexity

- [ ] Input space vs auxiliary space
- [ ] Variables and data structures
- [ ] Recursion stack
- [ ] In-place algorithms
- [ ] Time-space trade-offs

### 3.4 Code Analysis

- [ ] Single loops
- [ ] Nested loops
- [ ] Sequential loops
- [ ] Dependent loops
- [ ] Logarithmic loops
- [ ] Recursive complexity
- [ ] Recursion-tree analysis
- [ ] Comparing approaches

### 3.5 Practice

- [ ] Analyse snippets
- [ ] Estimate complexity from constraints
- [ ] Optimise brute-force code
- [ ] Identify unnecessary memory use

---

# Phase 2 — Core Data Structures

## 4. Arrays

**Priority:** Essential | **Level:** Beginner–Advanced

### 4.1 Fundamentals

- [ ] What is an array?
- [ ] Declaration and initialization
- [ ] Indexing and traversal
- [ ] `length`
- [ ] 0-based indexing
- [ ] Array references
- [ ] Primitive and object arrays
- [ ] Fixed-size nature
- [ ] Conceptual memory layout

### 4.2 Operations

- [ ] Traverse
- [ ] Search
- [ ] Update
- [ ] Insert (shifting)
- [ ] Delete (shifting)
- [ ] Reverse
- [ ] Copy
- [ ] Compare
- [ ] Merge
- [ ] Rotate
- [ ] Resize using a new array

### 4.3 Java `Arrays` Utilities

- [ ] `Arrays.toString()`
- [ ] `Arrays.sort()`
- [ ] `Arrays.binarySearch()` — appropriate sorted input required
- [ ] `Arrays.copyOf()`
- [ ] `Arrays.copyOfRange()`
- [ ] `Arrays.fill()`
- [ ] `Arrays.equals()`
- [ ] `Arrays.deepToString()`
- [ ] `Arrays.deepEquals()`
- [ ] `Arrays.parallelSort()`

### 4.4 Easy Problems

- [ ] Find maximum and minimum
- [ ] Sum / average
- [ ] Reverse array
- [ ] Linear search
- [ ] Second-largest / second-smallest
- [ ] Count frequency
- [ ] Check sorted array
- [ ] Remove duplicates from sorted array
- [ ] Merge two arrays

### 4.5 Medium Problems

- [ ] Rotate array
- [ ] Move zeros
- [ ] Union and intersection
- [ ] Leaders in array
- [ ] Majority element
- [ ] Missing number
- [ ] Duplicate detection
- [ ] Rearrangement
- [ ] Sort 0, 1, 2
- [ ] Pair sum
- [ ] Triplet sum
- [ ] Merge sorted arrays in-place (variations)

### 4.6 Advanced Problems

- [ ] Kadane's algorithm
- [ ] Maximum product subarray
- [ ] Subarray sum equals K
- [ ] Prefix-sum applications
- [ ] Product except self
- [ ] Trapping rain water
- [ ] Stock profit variations
- [ ] Inversion count
- [ ] Sliding-window maximum
- [ ] Range query patterns

### 4.7 Array Patterns

- [ ] Brute-force enumeration
- [ ] Sorting
- [ ] Two pointers
- [ ] Sliding window
- [ ] Prefix / suffix
- [ ] Hashing
- [ ] Binary search
- [ ] Greedy
- [ ] Divide and conquer

---

## 5. Strings

**Priority:** Essential | **Level:** Beginner–Advanced

### 5.1 Fundamentals

- [ ] String declaration and creation
- [ ] String literals
- [ ] String pool
- [ ] Immutability
- [ ] References
- [ ] `==` vs `equals()`
- [ ] Lexicographic comparison
- [ ] Unicode and character basics

### 5.2 String Methods

- [ ] `length()`
- [ ] `charAt()`
- [ ] `substring()`
- [ ] `equals()`
- [ ] `equalsIgnoreCase()`
- [ ] `compareTo()`
- [ ] `contains()`
- [ ] `indexOf()`
- [ ] `lastIndexOf()`
- [ ] `startsWith()`
- [ ] `endsWith()`
- [ ] `toUpperCase()`
- [ ] `toLowerCase()`
- [ ] `trim()`
- [ ] `strip()`
- [ ] `replace()`
- [ ] `replaceAll()` (regex)
- [ ] `split()`
- [ ] `toCharArray()`
- [ ] `isEmpty()`
- [ ] `isBlank()`
- [ ] `join()`

### 5.3 `StringBuilder` / `StringBuffer`

- [ ] Mutable strings
- [ ] `append()`
- [ ] `insert()`
- [ ] `delete()`
- [ ] `deleteCharAt()`
- [ ] `reverse()`
- [ ] `replace()`
- [ ] `capacity()`
- [ ] `length()`
- [ ] String vs StringBuilder vs StringBuffer

### 5.4 Easy Problems

- [ ] Reverse string
- [ ] Palindrome
- [ ] Count vowels / consonants
- [ ] Count digits / spaces
- [ ] Case conversion
- [ ] Character frequency
- [ ] Remove spaces
- [ ] Count words

### 5.5 Medium Problems

- [ ] Anagram check
- [ ] Remove duplicate characters
- [ ] First non-repeating character
- [ ] First repeating character
- [ ] Reverse words
- [ ] Word frequency
- [ ] Longest common prefix
- [ ] String compression
- [ ] Rotation check
- [ ] Valid palindrome
- [ ] Longest substring without repeating characters

### 5.6 Advanced Problems

- [ ] Longest palindromic substring
- [ ] Palindrome partitioning
- [ ] Minimum window substring
- [ ] Pattern matching
- [ ] KMP
- [ ] Rabin–Karp
- [ ] Z algorithm
- [ ] Manacher's algorithm
- [ ] Trie-based string problems
- [ ] Subsequence problems
- [ ] String DP

---

## 6. Searching

**Priority:** Essential | **Level:** Beginner–Advanced

### 6.1 Linear Search

- [ ] Basic linear search
- [ ] Unsorted and sorted arrays
- [ ] First / last occurrence
- [ ] All occurrences

### 6.2 Binary Search

- [ ] Preconditions and concept
- [ ] Iterative implementation
- [ ] Recursive implementation
- [ ] First / last occurrence
- [ ] Lower bound
- [ ] Upper bound
- [ ] Floor / ceiling
- [ ] Count occurrences

### 6.3 Binary Search Variations

- [ ] Search in rotated array
- [ ] Search in nearly sorted array
- [ ] Peak element
- [ ] Mountain array
- [ ] Bitonic array
- [ ] Minimum in rotated array
- [ ] Rotation count
- [ ] Search in 2D matrix

### 6.4 Binary Search on Answer

- [ ] Feasibility predicate
- [ ] Minimise maximum
- [ ] Maximise minimum
- [ ] Allocation-style problems
- [ ] Capacity / rate problems
- [ ] Kth element in sorted arrays
- [ ] Median of two sorted arrays

### 6.5 Practice

- [ ] Implement all variants from scratch
- [ ] Trace boundary cases
- [ ] Avoid off-by-one errors
- [ ] Select correct loop invariant

---

## 7. Sorting

**Priority:** Essential | **Level:** Beginner–Advanced

### 7.1 Concepts

- [ ] Sorting definition
- [ ] Ascending / descending
- [ ] Stable vs unstable
- [ ] In-place vs out-of-place
- [ ] Comparison vs non-comparison sorting

### 7.2 Basic Algorithms

- [ ] Bubble sort
- [ ] Selection sort
- [ ] Insertion sort
- [ ] Optimisations and early termination
- [ ] Dry run
- [ ] Complexity analysis
- [ ] Stability

### 7.3 Intermediate Algorithms

- [ ] Merge sort
- [ ] Quick sort
- [ ] Heap sort
- [ ] Partitioning
- [ ] Pivot strategies

### 7.4 Non-comparison Algorithms

- [ ] Counting sort
- [ ] Radix sort
- [ ] Bucket sort
- [ ] Limitations and assumptions

### 7.5 Java Sorting

- [ ] `Arrays.sort()`
- [ ] `Arrays.parallelSort()`
- [ ] `Collections.sort()`
- [ ] `List.sort()`
- [ ] `Comparable`
- [ ] `Comparator`
- [ ] Lambda comparators
- [ ] Custom object sorting
- [ ] Multi-field sorting

### 7.6 Sorting-based Problems

- [ ] Sort 0, 1, 2
- [ ] Merge intervals
- [ ] Overlapping intervals
- [ ] Meeting scheduling
- [ ] Pair / triplet sum
- [ ] 3Sum / 4Sum
- [ ] Closest pair concept
- [ ] Inversion count
- [ ] Merge sorted arrays
- [ ] Custom order

---

## 8. Recursion

**Priority:** Essential | **Level:** Beginner–Advanced

### 8.1 Fundamentals

- [ ] Recursive function
- [ ] Base case
- [ ] Recursive case
- [ ] Call stack and stack frames
- [ ] Return flow
- [ ] Recursion tree
- [ ] Stack overflow
- [ ] Infinite recursion
- [ ] Tail and non-tail recursion
- [ ] Direct and indirect recursion

### 8.2 Basic Problems

- [ ] Print 1 to N
- [ ] Print N to 1
- [ ] Sum of N
- [ ] Factorial
- [ ] Fibonacci
- [ ] Power
- [ ] GCD
- [ ] Digit sum
- [ ] Reverse number
- [ ] Palindrome number

### 8.3 Array / String Recursion

- [ ] Array traversal
- [ ] Maximum / minimum
- [ ] Reverse array
- [ ] Search element
- [ ] Binary search
- [ ] String reversal
- [ ] Palindrome check
- [ ] Generate subsequences

### 8.4 Advanced Recursion Concepts

- [ ] Multiple recursive calls
- [ ] Tree recursion
- [ ] Recursion tree analysis
- [ ] Recursion with state
- [ ] Memoization introduction
- [ ] Recursion and backtracking

---

## 9. Backtracking

**Priority:** High | **Level:** Intermediate–Advanced

### 9.1 Concepts

- [ ] Decision tree
- [ ] Choose / explore / undo
- [ ] State
- [ ] Constraints
- [ ] Pruning
- [ ] Path exploration

### 9.2 Problem Patterns

- [ ] Subsets
- [ ] Subsets with duplicates
- [ ] Permutations
- [ ] Permutations with duplicates
- [ ] Combination sum
- [ ] Combination sum II
- [ ] Generate parentheses
- [ ] N-Queens
- [ ] Sudoku solver
- [ ] Rat in a maze
- [ ] Word search
- [ ] Palindrome partitioning
- [ ] Maze paths
- [ ] Knight's tour (study concept and constraints)

---

# Phase 3 — Problem-Solving Patterns

## 10. Two Pointers

**Priority:** High | **Level:** Intermediate

### Concepts

- [ ] Opposite-direction pointers
- [ ] Same-direction pointers
- [ ] Fast and slow pointers
- [ ] Sorted-array pointer technique
- [ ] In-place modification

### Problem Types

- [ ] Two sum in sorted array
- [ ] Pair sum
- [ ] Remove duplicates
- [ ] Remove element
- [ ] Move zeros
- [ ] Reverse array
- [ ] Palindrome
- [ ] Container with most water
- [ ] 3Sum
- [ ] 4Sum
- [ ] Merge sorted arrays
- [ ] Trapping rain water

---

## 11. Sliding Window

**Priority:** High | **Level:** Intermediate–Advanced

### 11.1 Fixed Window

- [ ] Fixed-size window
- [ ] Window movement
- [ ] Window sum
- [ ] Window frequency

### 11.2 Variable Window

- [ ] Expand and shrink
- [ ] Valid window
- [ ] Condition-based window
- [ ] Window optimisation

### 11.3 Problems

- [ ] Maximum sum of K elements
- [ ] Maximum average subarray
- [ ] First negative in window
- [ ] Count occurrences
- [ ] Longest substring without repeating characters
- [ ] Longest subarray under constraint
- [ ] Minimum size subarray sum
- [ ] Minimum window substring
- [ ] Fruit into baskets
- [ ] Permutation in string
- [ ] Anagram window

---

## 12. Prefix Sum and Range Queries

**Priority:** High | **Level:** Intermediate–Advanced

### Concepts

- [ ] Prefix sum
- [ ] Suffix sum
- [ ] Prefix XOR
- [ ] Difference array
- [ ] Range updates
- [ ] Range queries
- [ ] 2D prefix sum
- [ ] Prefix sum + hashing
- [ ] Prefix frequency

### Problems

- [ ] Range sum query
- [ ] Subarray sum equals K
- [ ] Equilibrium index
- [ ] Pivot index
- [ ] Range update
- [ ] Maximum subarray
- [ ] Count zero-sum subarrays
- [ ] Longest subarray with sum K
- [ ] 2D matrix range sum

---

## 13. Hashing

**Priority:** Essential | **Level:** Intermediate–Advanced

### 13.1 Concepts

- [ ] Hashing
- [ ] Hash function
- [ ] Hash value
- [ ] Hash table
- [ ] Collision
- [ ] Collision handling (concept)
- [ ] Load factor
- [ ] Rehashing (concept)
- [ ] Hashing trade-offs

### 13.2 Java Structures

- [ ] `HashMap`
- [ ] `HashSet`
- [ ] `LinkedHashMap`
- [ ] `LinkedHashSet`
- [ ] `TreeMap`
- [ ] `TreeSet`

### 13.3 `HashMap` Methods

- [ ] `put()`
- [ ] `get()`
- [ ] `getOrDefault()`
- [ ] `putIfAbsent()`
- [ ] `containsKey()`
- [ ] `containsValue()`
- [ ] `remove()`
- [ ] `replace()`
- [ ] `compute()`
- [ ] `computeIfAbsent()`
- [ ] `computeIfPresent()`
- [ ] `merge()`
- [ ] `keySet()`
- [ ] `values()`
- [ ] `entrySet()`
- [ ] `size()`
- [ ] `isEmpty()`
- [ ] `clear()`

### 13.4 `HashSet` Methods

- [ ] `add()`
- [ ] `contains()`
- [ ] `remove()`
- [ ] `size()`
- [ ] `isEmpty()`
- [ ] `clear()`
- [ ] `iterator()`

### 13.5 Problem Types

- [ ] Frequency counting
- [ ] Duplicate detection
- [ ] Unique elements
- [ ] Two Sum
- [ ] Anagrams
- [ ] Longest consecutive sequence
- [ ] Subarray sum equals K
- [ ] Pair counting
- [ ] Group anagrams
- [ ] Distinct elements
- [ ] Intersection / union
- [ ] Frequency-based sorting

---

# Phase 4 — Java Collections and Linear Structures

## 14. Java Collections Framework

**Priority:** Essential | **Level:** Beginner–Advanced

### 14.1 Overview

- [ ] Collection Framework overview
- [ ] Interfaces and implementations
- [ ] `Iterable`
- [ ] `Collection`
- [ ] Generics
- [ ] Iterators
- [ ] Collections vs Collection
- [ ] List vs Set vs Queue
- [ ] Map and its relationship to Collection hierarchy

### 14.2 List

- [ ] `ArrayList`
- [ ] `LinkedList`
- [ ] `Vector`
- [ ] `Stack` (legacy; understand it, but learn `Deque` as a common modern alternative)

### 14.3 `ArrayList` Methods

- [ ] `add()`
- [ ] `add(index, element)`
- [ ] `get()`
- [ ] `set()`
- [ ] `remove()`
- [ ] `removeIf()`
- [ ] `contains()`
- [ ] `indexOf()`
- [ ] `lastIndexOf()`
- [ ] `size()`
- [ ] `isEmpty()`
- [ ] `clear()`
- [ ] `toArray()`
- [ ] `subList()`
- [ ] `iterator()`
- [ ] `listIterator()`
- [ ] `sort()`

### 14.4 `LinkedList` API

- [ ] `addFirst()`
- [ ] `addLast()`
- [ ] `getFirst()`
- [ ] `getLast()`
- [ ] `removeFirst()`
- [ ] `removeLast()`
- [ ] `offer()`
- [ ] `poll()`
- [ ] `peek()`
- [ ] `push()`
- [ ] `pop()`

### 14.5 Set

- [ ] `HashSet`
- [ ] `LinkedHashSet`
- [ ] `TreeSet`

### 14.6 `TreeSet` Methods

- [ ] `add()`
- [ ] `remove()`
- [ ] `contains()`
- [ ] `first()`
- [ ] `last()`
- [ ] `lower()`
- [ ] `higher()`
- [ ] `floor()`
- [ ] `ceiling()`
- [ ] `pollFirst()`
- [ ] `pollLast()`
- [ ] `descendingSet()`
- [ ] `subSet()`
- [ ] `headSet()`
- [ ] `tailSet()`

### 14.7 Queue and Deque

- [ ] `Queue`
- [ ] `Deque`
- [ ] `ArrayDeque`
- [ ] `PriorityQueue`

### 14.8 `PriorityQueue` Methods

- [ ] `add()`
- [ ] `offer()`
- [ ] `peek()`
- [ ] `poll()`
- [ ] `remove()`
- [ ] `contains()`
- [ ] `size()`
- [ ] `isEmpty()`

### 14.9 Comparable and Comparator

- [ ] `Comparable`
- [ ] `Comparator`
- [ ] Natural ordering
- [ ] Custom ordering
- [ ] Reverse ordering
- [ ] Object sorting
- [ ] Multi-field sorting
- [ ] Comparator chaining
- [ ] Lambda comparator

### 14.10 Practice

- [ ] Frequency map
- [ ] Custom object sorting
- [ ] Top K elements
- [ ] Kth largest / smallest
- [ ] Duplicate removal
- [ ] Ordered data
- [ ] Priority queue problems
- [ ] Interval scheduling

---

## 15. Linked List

**Priority:** High | **Level:** Intermediate–Advanced

### 15.1 Fundamentals

- [ ] Linked list concept
- [ ] Node
- [ ] Head and tail
- [ ] Reference links
- [ ] Dynamic structure
- [ ] Array vs linked list

### 15.2 Types

- [ ] Singly linked list
- [ ] Doubly linked list
- [ ] Circular singly linked list
- [ ] Circular doubly linked list

### 15.3 Operations

- [ ] Insert at beginning
- [ ] Insert at end
- [ ] Insert at index
- [ ] Delete first
- [ ] Delete last
- [ ] Delete at index
- [ ] Search
- [ ] Traverse
- [ ] Length
- [ ] Update
- [ ] Reverse

### 15.4 Core Problems

- [ ] Reverse linked list
- [ ] Middle of list
- [ ] Detect cycle
- [ ] Cycle starting point
- [ ] Remove cycle (understand safe pointer-based technique)
- [ ] Merge sorted lists
- [ ] Remove duplicates
- [ ] Nth node from end
- [ ] Delete node
- [ ] Palindrome linked list
- [ ] Intersection
- [ ] Sort linked list
- [ ] Reverse in groups
- [ ] Rotate list
- [ ] Reorder list
- [ ] Add two numbers

### 15.5 Advanced

- [ ] Doubly linked list
- [ ] LRU cache
- [ ] Circular list
- [ ] Merge K lists
- [ ] Clone list with random pointer
- [ ] Flatten multilevel list

---

## 16. Stack

**Priority:** High | **Level:** Intermediate–Advanced

### 16.1 Fundamentals

- [ ] Stack
- [ ] LIFO
- [ ] Push
- [ ] Pop
- [ ] Peek
- [ ] Top
- [ ] Overflow / underflow concepts

### 16.2 Implementations

- [ ] Stack using array
- [ ] Stack using linked list
- [ ] Stack using `ArrayDeque`
- [ ] `Deque` as stack
- [ ] Understand legacy `Stack`

### 16.3 `ArrayDeque` Stack Methods

- [ ] `push()`
- [ ] `pop()`
- [ ] `peek()`
- [ ] `isEmpty()`
- [ ] `size()`

### 16.4 Problems

- [ ] Balanced parentheses
- [ ] Valid brackets
- [ ] Reverse string
- [ ] Min stack
- [ ] Evaluate postfix
- [ ] Evaluate prefix
- [ ] Infix to postfix
- [ ] Infix to prefix
- [ ] Postfix to infix
- [ ] Prefix to infix
- [ ] Next greater element
- [ ] Next smaller element
- [ ] Previous greater / smaller
- [ ] Stock span
- [ ] Largest rectangle in histogram
- [ ] Maximal rectangle

---

## 17. Queue and Deque

**Priority:** High | **Level:** Intermediate–Advanced

### 17.1 Queue

- [ ] FIFO
- [ ] Enqueue
- [ ] Dequeue
- [ ] Front
- [ ] Rear

### 17.2 Types

- [ ] Simple queue
- [ ] Circular queue
- [ ] Double-ended queue
- [ ] Priority queue

### 17.3 Implementations

- [ ] Array queue
- [ ] Linked-list queue
- [ ] Circular queue
- [ ] `ArrayDeque`
- [ ] `LinkedList`
- [ ] `PriorityQueue`

### 17.4 Queue Methods

- [ ] `offer()`
- [ ] `poll()`
- [ ] `peek()`
- [ ] `add()`
- [ ] `remove()`
- [ ] `element()`

### 17.5 Deque Methods

- [ ] `offerFirst()`
- [ ] `offerLast()`
- [ ] `pollFirst()`
- [ ] `pollLast()`
- [ ] `peekFirst()`
- [ ] `peekLast()`
- [ ] `addFirst()`
- [ ] `addLast()`
- [ ] `removeFirst()`
- [ ] `removeLast()`

### 17.6 Problems

- [ ] Implement queue
- [ ] Implement stack using queues
- [ ] Implement queue using stacks
- [ ] Circular queue
- [ ] First non-repeating character
- [ ] Sliding-window maximum
- [ ] BFS
- [ ] Level order traversal
- [ ] Rotting oranges
- [ ] Shortest path in unweighted graph

---

# Phase 5 — Trees and Advanced Structures

## 18. Binary Trees

**Priority:** Essential | **Level:** Intermediate–Advanced

### 18.1 Fundamentals

- [ ] Tree
- [ ] Root
- [ ] Parent / child / sibling
- [ ] Leaf / internal node
- [ ] Edge
- [ ] Height
- [ ] Depth
- [ ] Level
- [ ] Subtree
- [ ] Degree
- [ ] Binary tree
- [ ] Complete binary tree
- [ ] Full binary tree
- [ ] Perfect binary tree
- [ ] Balanced binary tree

### 18.2 Tree Construction and Traversal

- [ ] Node class
- [ ] Construct tree
- [ ] Recursive tree
- [ ] Iterative tree
- [ ] Preorder
- [ ] Inorder
- [ ] Postorder
- [ ] Level order
- [ ] Recursive traversals
- [ ] Iterative traversals

### 18.3 Problems

- [ ] Height
- [ ] Depth
- [ ] Count nodes
- [ ] Count leaves
- [ ] Diameter
- [ ] Balanced tree check
- [ ] Identical trees
- [ ] Symmetric tree
- [ ] Mirror tree
- [ ] Lowest common ancestor
- [ ] Path sum
- [ ] Root-to-leaf path
- [ ] Maximum path sum
- [ ] Boundary traversal
- [ ] Zigzag traversal
- [ ] Vertical traversal
- [ ] Top / bottom view
- [ ] Left / right view

### 18.4 Advanced Binary Tree

- [ ] Morris traversal
- [ ] Serialization
- [ ] Deserialization
- [ ] Construct from traversals
- [ ] Flatten tree
- [ ] Width of tree
- [ ] Distance K
- [ ] Burn-tree problem pattern

---

## 19. Binary Search Tree (BST)

**Priority:** High | **Level:** Intermediate–Advanced

### 19.1 Fundamentals

- [ ] BST property
- [ ] Insert
- [ ] Search
- [ ] Delete
- [ ] Traversal
- [ ] Minimum / maximum

### 19.2 Problems

- [ ] Search in BST
- [ ] Insert into BST
- [ ] Delete node
- [ ] Validate BST
- [ ] LCA
- [ ] Floor / ceiling
- [ ] Kth smallest / largest
- [ ] Successor / predecessor
- [ ] Two Sum in BST
- [ ] Recover BST
- [ ] Sorted array to BST

### 19.3 Balanced BST Concepts

- [ ] AVL tree
- [ ] Rotations
- [ ] Balance factor
- [ ] Red-Black tree
- [ ] B-tree
- [ ] B+ tree

> For typical interview preparation, focus first on BST operations, invariants, and problem patterns. Study detailed balancing implementations when needed.

---

## 20. Heap and Priority Queue

**Priority:** High | **Level:** Intermediate–Advanced

### 20.1 Fundamentals

- [ ] Heap
- [ ] Min heap
- [ ] Max heap
- [ ] Heap property
- [ ] Complete binary tree
- [ ] Array representation
- [ ] Heapify
- [ ] Insert
- [ ] Delete
- [ ] Build heap

### 20.2 Algorithms

- [ ] Up-heap
- [ ] Down-heap
- [ ] Heapify
- [ ] Build heap
- [ ] Heap sort

### 20.3 Java `PriorityQueue`

- [ ] Min heap
- [ ] Max heap
- [ ] Comparator
- [ ] Custom priority
- [ ] Object priority

### 20.4 Problems

- [ ] Kth largest / smallest
- [ ] Top K frequent
- [ ] K closest points
- [ ] Merge K sorted lists
- [ ] Merge K sorted arrays
- [ ] Median from data stream
- [ ] Minimum cost to connect ropes
- [ ] Scheduling
- [ ] Heap sort

---

## 21. Trie

**Priority:** Medium–High | **Level:** Intermediate–Advanced

### 21.1 Fundamentals

- [ ] Trie / prefix tree
- [ ] Node
- [ ] Child references
- [ ] End-of-word marker
- [ ] Insert
- [ ] Search
- [ ] Prefix search
- [ ] Delete concept

### 21.2 Problems

- [ ] Implement Trie
- [ ] Search word
- [ ] Search prefix
- [ ] Word dictionary
- [ ] Longest word
- [ ] Word search
- [ ] Word break concept
- [ ] Prefix counting
- [ ] Autocomplete concept
- [ ] Maximum XOR

### 21.3 Advanced Trie

- [ ] Bitwise Trie
- [ ] Binary Trie
- [ ] Trie with DFS
- [ ] Trie with backtracking

---

## 22. Graphs

**Priority:** Essential | **Level:** Intermediate–Advanced

### 22.1 Fundamentals

- [ ] Graph
- [ ] Vertex and edge
- [ ] Directed / undirected
- [ ] Weighted / unweighted
- [ ] Cyclic / acyclic
- [ ] Connected / disconnected
- [ ] Degree
- [ ] Indegree / outdegree
- [ ] Path
- [ ] Cycle
- [ ] Components

### 22.2 Representation

- [ ] Adjacency matrix
- [ ] Adjacency list
- [ ] Edge list
- [ ] Weighted adjacency list

### 22.3 Traversal

- [ ] BFS
- [ ] DFS
- [ ] Recursive DFS
- [ ] Iterative DFS
- [ ] Visited array
- [ ] Connected components

### 22.4 Problem Patterns

- [ ] Number of islands
- [ ] Connected components
- [ ] Flood fill
- [ ] Cycle detection
- [ ] Undirected cycle
- [ ] Directed cycle
- [ ] Bipartite graph
- [ ] Topological sort
- [ ] Kahn's algorithm
- [ ] DFS topological sort
- [ ] Course schedule
- [ ] Alien dictionary

### 22.5 Shortest Paths

- [ ] BFS shortest path (unweighted)
- [ ] Dijkstra
- [ ] Bellman–Ford
- [ ] Floyd–Warshall
- [ ] 0–1 BFS concept
- [ ] Shortest path in DAG

### 22.6 Minimum Spanning Tree

- [ ] MST
- [ ] Prim's algorithm
- [ ] Kruskal's algorithm
- [ ] DSU connection

### 22.7 Advanced Graphs

- [ ] Bridges
- [ ] Articulation points
- [ ] Strongly connected components
- [ ] Kosaraju
- [ ] Tarjan concepts
- [ ] Union Find
- [ ] Network flow introduction
- [ ] Eulerian path concept
- [ ] Eulerian circuit concept

### 22.8 Graph Practice Categories

- [ ] Traversal
- [ ] Grid graphs
- [ ] Cycle detection
- [ ] Components
- [ ] Shortest paths
- [ ] Topological ordering
- [ ] MST
- [ ] DSU
- [ ] SCC

---

## 23. DSU and Range Data Structures

**Priority:** Medium–High | **Level:** Advanced

### 23.1 Disjoint Set Union (DSU)

- [ ] Parent array
- [ ] Find
- [ ] Union
- [ ] Union by rank
- [ ] Union by size
- [ ] Path compression

### 23.2 DSU Problems

- [ ] Connected components
- [ ] Cycle detection
- [ ] Number of provinces
- [ ] Accounts merge
- [ ] Kruskal
- [ ] Dynamic connectivity concept

### 23.3 Segment Tree

- [ ] Segment tree concept
- [ ] Node representation
- [ ] Build
- [ ] Query
- [ ] Update
- [ ] Point update
- [ ] Range query
- [ ] Lazy propagation

### 23.4 Segment Tree Problems

- [ ] Range sum
- [ ] Range minimum
- [ ] Range maximum
- [ ] Point update
- [ ] Range update
- [ ] Lazy propagation
- [ ] Frequency/count applications

### 23.5 Fenwick Tree / Binary Indexed Tree

- [ ] BIT concept
- [ ] Prefix query
- [ ] Update
- [ ] Range query
- [ ] Range update concept

### 23.6 Other Structures

- [ ] Sparse table
- [ ] Monotonic stack
- [ ] Monotonic queue
- [ ] Ordered-set concepts
- [ ] Interval tree concept
- [ ] LCA
- [ ] Binary lifting

---

# Phase 6 — Algorithmic Techniques

## 24. Greedy Algorithms

**Priority:** High | **Level:** Intermediate–Advanced

### Concepts

- [ ] Greedy choice
- [ ] Local vs global optimum
- [ ] Greedy strategy
- [ ] Sorting-based greedy
- [ ] Proof intuition
- [ ] Exchange argument concept

### Problems

- [ ] Activity selection
- [ ] Fractional knapsack
- [ ] Job sequencing
- [ ] Interval scheduling
- [ ] Merge intervals
- [ ] Minimum platforms
- [ ] Jump game
- [ ] Gas station
- [ ] Candy
- [ ] Huffman coding
- [ ] Coin change (only where greedy is valid)
- [ ] Task scheduling

---

## 25. Dynamic Programming (DP)

**Priority:** Essential | **Level:** Intermediate–Advanced

### 25.1 Fundamentals

- [ ] What is DP?
- [ ] Overlapping subproblems
- [ ] Optimal substructure
- [ ] Memoization
- [ ] Tabulation
- [ ] State
- [ ] Transition
- [ ] Base case
- [ ] DP dimensions
- [ ] State-space analysis
- [ ] Space optimisation

### 25.2 Level 1 — 1D DP

- [ ] Fibonacci
- [ ] Climbing stairs
- [ ] Min cost climbing stairs
- [ ] Frog jump
- [ ] House robber
- [ ] Maximum sum non-adjacent elements

### 25.3 Level 2 — 2D DP and Grids

- [ ] Grid paths
- [ ] Unique paths
- [ ] Minimum path sum
- [ ] Triangle DP
- [ ] Matrix path problems

### 25.4 Level 3 — Knapsack

- [ ] 0/1 Knapsack
- [ ] Unbounded Knapsack
- [ ] Subset sum
- [ ] Partition equal subset sum
- [ ] Count subsets
- [ ] Target sum
- [ ] Coin change
- [ ] Coin change II

### 25.5 Level 4 — Subsequences

- [ ] Longest common subsequence
- [ ] Longest common substring
- [ ] Longest increasing subsequence
- [ ] Shortest common supersequence
- [ ] Edit distance
- [ ] Insert / delete variations

### 25.6 Level 5 — String DP

- [ ] Palindromic subsequence
- [ ] Palindrome partitioning
- [ ] Wildcard matching
- [ ] Regex matching concept
- [ ] LCS variations

### 25.7 Level 6 — Stock DP

- [ ] One transaction
- [ ] Multiple transactions
- [ ] Transaction limit
- [ ] Cooldown
- [ ] Fee

### 25.8 Level 7 — Tree DP

- [ ] Tree DP
- [ ] Diameter
- [ ] Maximum path sum
- [ ] House robber on tree

### 25.9 Level 8 — Bitmask DP

- [ ] Bitmask DP
- [ ] Assignment problems
- [ ] Travelling salesman problem concept

### 25.10 Level 9 — Advanced DP

- [ ] Interval DP
- [ ] Matrix chain multiplication
- [ ] Burst balloons
- [ ] DP on DAG
- [ ] Digit DP
- [ ] DP on bitmask
- [ ] Optimisation techniques (intro)

---

## 26. Bit Manipulation

**Priority:** High | **Level:** Beginner–Advanced

### 26.1 Fundamentals

- [ ] Binary numbers
- [ ] Decimal to binary
- [ ] Binary to decimal
- [ ] Bit positions
- [ ] MSB and LSB
- [ ] Signed numbers
- [ ] Two's complement

### 26.2 Operators

- [ ] AND (`&`)
- [ ] OR (`|`)
- [ ] XOR (`^`)
- [ ] NOT (`~`)
- [ ] Left shift (`<<`)
- [ ] Right shift (`>>`)
- [ ] Unsigned right shift (`>>>`)

### 26.3 Techniques

- [ ] Check bit
- [ ] Set bit
- [ ] Clear bit
- [ ] Toggle bit
- [ ] Count set bits
- [ ] Power of two
- [ ] XOR properties
- [ ] Bit masks
- [ ] Fast exponentiation connection

### 26.4 Problems

- [ ] Single number
- [ ] Two unique numbers
- [ ] Missing number
- [ ] XOR problems
- [ ] Count bits
- [ ] Power of two
- [ ] Subsets using bitmask
- [ ] Range XOR
- [ ] Bitmask DP

---

## 27. Mathematics for DSA

**Priority:** High | **Level:** Beginner–Advanced

### 27.1 Basics

- [ ] Number systems
- [ ] Divisibility
- [ ] Factors
- [ ] Multiples
- [ ] Prime / composite
- [ ] Even / odd

### 27.2 Number Theory

- [ ] GCD
- [ ] LCM
- [ ] Euclidean algorithm
- [ ] Extended Euclidean algorithm
- [ ] Prime factorisation
- [ ] Sieve of Eratosthenes
- [ ] Segmented sieve concept

### 27.3 Modular Mathematics

- [ ] Modulo
- [ ] Modular arithmetic
- [ ] Modular addition
- [ ] Modular multiplication
- [ ] Modular exponentiation
- [ ] Modular inverse
- [ ] Fermat's little theorem
- [ ] Combinations modulo

### 27.4 Combinatorics

- [ ] Permutations
- [ ] Combinations
- [ ] Factorial
- [ ] Binomial coefficient
- [ ] Pascal's triangle

### 27.5 Advanced Math

- [ ] Fast exponentiation
- [ ] Matrix exponentiation
- [ ] Probability basics
- [ ] Geometry basics
- [ ] Coordinate geometry
- [ ] Distance
- [ ] Area
- [ ] Orientation
- [ ] Convex hull concept

---

## 28. Divide and Conquer

**Priority:** High | **Level:** Intermediate–Advanced

### Concepts

- [ ] Divide
- [ ] Conquer
- [ ] Combine
- [ ] Recurrence relation
- [ ] Recursion tree
- [ ] Master theorem basics

### Algorithms

- [ ] Binary search
- [ ] Merge sort
- [ ] Quick sort
- [ ] Fast exponentiation
- [ ] Closest pair concept
- [ ] Divide-and-conquer DP concept

### Problems

- [ ] Merge sort
- [ ] Quick sort
- [ ] Inversion count
- [ ] Maximum subarray via divide and conquer
- [ ] Fast power
- [ ] Binary search variations

---

## 29. Advanced Topics

**Level:** Advanced / Competitive Programming / Specialised

### 29.1 Advanced String Algorithms

- [ ] KMP
- [ ] Z algorithm
- [ ] Rabin–Karp
- [ ] Manacher
- [ ] Suffix array concept
- [ ] Suffix tree concept

### 29.2 Advanced Graph Algorithms

- [ ] Tarjan
- [ ] Kosaraju
- [ ] Bridges
- [ ] Articulation points
- [ ] SCC
- [ ] Network flow
- [ ] Maximum flow
- [ ] Minimum cut
- [ ] Eulerian path
- [ ] Eulerian circuit

### 29.3 Advanced Optimisation

- [ ] Binary-search optimisation
- [ ] DP optimisation
- [ ] Monotonic structures
- [ ] Bitmask DP
- [ ] Sparse table
- [ ] Heavy-light decomposition concept
- [ ] Mo's algorithm concept

### 29.4 Competitive Programming Essentials

- [ ] Fast input/output
- [ ] Integer overflow
- [ ] Modular arithmetic
- [ ] Multiple test cases
- [ ] Constraints analysis
- [ ] Time limits
- [ ] Memory limits
- [ ] Edge cases
- [ ] Debugging
- [ ] Code templates

---

# Practice Platforms

Use platforms as a supplement to your learning, not as a replacement for understanding.

- [LeetCode](https://leetcode.com/) — interview-style topic practice, contests and problem sets.
- [GeeksforGeeks](https://www.geeksforgeeks.org/) — tutorials, explanations, Java examples and practice.
- [HackerRank](https://www.hackerrank.com/) — Java fundamentals and problem-solving practice.
- [Codeforces](https://codeforces.com/) — competitive programming and contests.
- [InterviewBit](https://www.interviewbit.com/) — structured interview-style practice.

### Practice strategy

- [ ] Learn one pattern at a time
- [ ] Start with Easy
- [ ] Attempt Medium after fundamentals
- [ ] Attempt Hard after multiple patterns
- [ ] Keep a mistake log
- [ ] Re-solve questions without looking at solutions
- [ ] Mix old and new topics periodically

---

# Daily Routine

A flexible 2–3 hour study block:

| Time | Activity |
|---|---|
| 20–30 min | Revise previous topics |
| 40–50 min | Learn a new concept / lecture |
| 25–35 min | Java implementation and dry run |
| 45–60 min | Problem practice |

Adjust the block to your availability. Consistency and active practice matter more than rigid timings.

---

# Problem-Solving Checklist

Before looking at a solution:

1. [ ] Understand the problem statement
2. [ ] Identify inputs, outputs and constraints
3. [ ] Work through examples manually
4. [ ] Consider edge cases
5. [ ] Think of brute force
6. [ ] Analyse time and space complexity
7. [ ] Identify possible patterns
8. [ ] Try to optimise
9. [ ] Implement in Java
10. [ ] Test thoroughly
11. [ ] Review the solution
12. [ ] Re-solve later without help

### When stuck

- [ ] Re-read constraints
- [ ] Make a small example
- [ ] Draw the data structure
- [ ] Write pseudocode
- [ ] Try a simpler version
- [ ] Ask for a hint before reading full solution
- [ ] Understand the solution
- [ ] Close it and implement from memory
- [ ] Revisit after a few days

---

# Topic Notes Template

Copy this template for each topic or subtopic:

```markdown
# Topic Name

## 1. Definition
## 2. Why is it used?
## 3. How does it work?
## 4. Visual / Diagram
## 5. Java Syntax
## 6. Important Methods / APIs
## 7. Operations and Variations
## 8. Time Complexity
## 9. Space Complexity
## 10. Problem Patterns
## 11. Easy Problems
## 12. Medium Problems
## 13. Hard Problems
## 14. Edge Cases
## 15. Common Mistakes
## 16. My Notes
## 17. Revision Summary
## 18. Practice Tracker
```

---

# Progress Tracker

- [ ] 01 — Java Fundamentals
- [ ] 02 — OOP
- [ ] 03 — Complexity Analysis
- [ ] 04 — Arrays
- [ ] 05 — Strings
- [ ] 06 — Searching
- [ ] 07 — Sorting
- [ ] 08 — Recursion
- [ ] 09 — Backtracking
- [ ] 10 — Two Pointers
- [ ] 11 — Sliding Window
- [ ] 12 — Prefix Sum and Range Queries
- [ ] 13 — Hashing
- [ ] 14 — Java Collections Framework
- [ ] 15 — Linked List
- [ ] 16 — Stack
- [ ] 17 — Queue and Deque
- [ ] 18 — Binary Trees
- [ ] 19 — BST
- [ ] 20 — Heap and Priority Queue
- [ ] 21 — Trie
- [ ] 22 — Graphs
- [ ] 23 — DSU and Range Data Structures
- [ ] 24 — Greedy
- [ ] 25 — Dynamic Programming
- [ ] 26 — Bit Manipulation
- [ ] 27 — Mathematics for DSA
- [ ] 28 — Divide and Conquer
- [ ] 29 — Advanced Topics
- [ ] Revision
- [ ] Mixed practice
- [ ] Mock interviews / timed practice

---

## Suggested Learning Order (Quick Reference)

1. Java Fundamentals
2. OOP
3. Complexity Analysis
4. Arrays
5. Strings
6. Searching
7. Sorting
8. Recursion
9. Backtracking
10. Two Pointers
11. Sliding Window
12. Prefix Sum
13. Hashing
14. Java Collections
15. Linked List
16. Stack
17. Queue
18. Binary Trees
19. BST
20. Heap
21. Trie
22. Graphs
23. DSU and range structures
24. Greedy
25. Dynamic Programming
26. Bit Manipulation
27. Mathematics
28. Divide and Conquer
29. Advanced topics

> **Final reminder:** DSA is not a race to finish a syllabus. Focus on understanding patterns, writing code yourself, analysing complexity, and revisiting problems until you can solve them independently.
