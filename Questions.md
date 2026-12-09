# Java Coding Interview Questions

**Target:** Java Developer interviews --- around 3 years of experience\
**Scope:** Coding-round preparation only\
**Core set:** 100 questions across Arrays, Strings, Java Stream API,
HashMap/HashSet, LinkedList, and Stack/Queue.

## How to practise each question

For every problem:

1.  Explain the approach before coding.
2.  Write a brute-force solution where applicable.
3.  Improve it and explain the trade-offs.
4.  Analyse time and space complexity.
5.  Test edge cases: empty input, one element, duplicates, negative
    values, and large input where relevant.
6.  Reimplement without looking at the solution.

------------------------------------------------------------------------

## 1. Arrays --- 25 Questions

1.  Find the largest and smallest elements in an array.
2.  Find the second-largest distinct element in an array.
3.  Find the second-smallest distinct element in an array.
4.  Reverse an array in place.
5.  Check whether an array is sorted.
6.  Remove duplicates from a sorted array in place.
7.  Move all zeros to the end while maintaining the order of non-zero
    elements.
8.  Find the missing number from an array containing values from `1` to
    `N`.
9.  Count the frequency of each element in an array.
10. Find the two numbers whose sum equals a target (Two Sum).
11. Find all duplicate elements in an array.
12. Find the element that appears more than `n / 2` times (Majority
    Element).
13. Sort an array containing only `0`, `1`, and `2`.
14. Rotate an array to the right by `K` positions.
15. Find the intersection of two arrays.
16. Merge two sorted arrays into one sorted array.
17. Find the maximum subarray sum (Kadane's Algorithm).
18. Find the maximum profit from one buy-and-sell stock transaction.
19. Count subarrays whose sum equals `K`.
20. Find the maximum product of a contiguous subarray.
21. Return an array where each element is the product of all other
    elements.
22. Find the length of the longest consecutive-element sequence.
23. Find all unique triplets whose sum is zero (3Sum).
24. Find the maximum water a pair of vertical lines can contain
    (Container With Most Water).
25. Calculate how much rainwater can be trapped between array bars
    (Trapping Rain Water).

## 2. Strings --- 25 Questions

1.  Reverse a string.
2.  Check whether a string is a palindrome.
3.  Count vowels and consonants in a string.
4.  Count the frequency of each character.
5.  Find all duplicate characters in a string.
6.  Find the first non-repeating character.
7.  Remove duplicate characters while preserving their first occurrence
    order.
8.  Reverse each word in a sentence.
9.  Check whether two strings are anagrams.
10. Check whether a string contains only digits.
11. Find the longest word in a sentence.
12. Find the longest common prefix among an array of strings.
13. Count the words in a sentence.
14. Remove all whitespace from a string.
15. Count the frequency of each word in a sentence.
16. Find the length of the longest substring without repeating
    characters.
17. Find the longest palindromic substring.
18. Implement basic string compression (for example, `aaabb` → `a3b2`).
19. Group a list of strings into anagram groups.
20. Check whether one string is a rotation of another.
21. Generate all permutations of a string.
22. Find the minimum window in a string containing all characters of
    another string.
23. Find the longest repeating-character substring after replacing at
    most `K` characters.
24. Implement `indexOf()` without using the built-in search method.
25. Check whether a string containing brackets has valid matching
    parentheses/brackets.

## 3. Java 8+ Stream API --- 25 Questions

Use Java Streams and appropriate collectors. For each problem, be ready
to explain the equivalent loop-based approach too.

1.  Filter even and odd numbers from a list.
2.  Find all numbers that start with the digit `1`.
3.  Find the maximum and minimum number in a list.
4.  Find the second-highest distinct number in a list.
5.  Sort a list of numbers in ascending and descending order.
6.  Remove duplicate elements from a list.
7.  Find duplicate elements in a list.
8.  Count the frequency of each element in a list.
9.  Calculate the sum and average of a list of numbers.
10. Find the first non-repeating character in a string using streams.
11. Find the first repeating character in a string using streams.
12. Convert a list of strings to uppercase.
13. Join a list of strings into one comma-separated string.
14. Filter strings that start with a specified character.
15. Find the longest string in a list.
16. Convert a list of Employee objects into a list of employee names.
17. Group employees by department.
18. Find the highest-paid employee.
19. Find the second-highest distinct employee salary.
20. Calculate the average salary for each department.
21. Partition employees into two groups based on a salary condition.
22. Convert a list of Employee objects into a map keyed by employee ID;
    handle duplicate keys.
23. Flatten a list of lists into a single list.
24. Find the top three highest distinct numbers in a list.
25. Find employees whose salary is greater than the overall average
    salary.

**Suggested Employee model for questions 16--22 and 25:**

-   `id`
-   `name`
-   `department`
-   `salary`

## 4. HashMap / HashSet --- 10 Questions

1.  Find the frequency of each number in an array using a `HashMap`.
2.  Find the first non-repeating character in a string.
3.  Find the first repeating character in a string.
4.  Find all duplicate elements in an array.
5.  Solve the Two Sum problem using a `HashMap`.
6.  Find the intersection of two arrays using a `HashSet`.
7.  Check whether two strings are anagrams using character counts.
8.  Find the longest consecutive sequence using a `HashSet`.
9.  Group words that are anagrams using a `HashMap`.
10. Find the subarray count for a given sum `K` using prefix sums and a
    `HashMap`.

## 5. LinkedList --- 8 Questions

1.  Reverse a singly linked list iteratively.
2.  Reverse a singly linked list recursively.
3.  Find the middle node of a linked list.
4.  Detect a cycle in a linked list.
5.  Find the starting node of a cycle in a linked list.
6.  Merge two sorted linked lists.
7.  Remove the Nth node from the end of a linked list.
8.  Check whether a linked list is a palindrome.

## 6. Stack / Queue --- 7 Questions

1.  Implement a stack using an array.
2.  Implement a queue using an array.
3.  Implement a queue using two stacks.
4.  Check for valid parentheses using a stack.
5.  Find the next greater element for each array element.
6.  Implement a Min Stack that supports retrieving the minimum in
    constant time.
7.  Find the maximum element in every sliding window of size `K`.

------------------------------------------------------------------------

## Additional patterns to practise

These patterns appear across the questions above. Practise recognising
when to use each one.

-   **Two Pointers:** reverse array, Two Sum on sorted input, 3Sum,
    Container With Most Water.
-   **Sliding Window:** longest substring without repeating characters,
    maximum in each window, minimum window substring.
-   **Prefix Sum:** subarray sum equals `K`, range-sum problems.
-   **Binary Search:** standard search, first/last occurrence, search in
    a rotated sorted array.
-   **Sorting and Greedy:** merge intervals, sorting-based duplicate and
    pair problems.
-   **Recursion / Backtracking:** string permutations, subsets,
    combinations.
-   **Fast and Slow Pointers:** middle of linked list, cycle detection.
-   **Monotonic Stack:** next greater element and related problems.

## Suggested order

1.  Complete Arrays questions 1--10 before moving to harder array
    problems.
2.  Complete Strings questions 1--15.
3.  Learn the Stream API fundamentals, then solve the 25 Stream
    questions.
4.  Practise HashMap/HashSet problems; revisit overlapping array and
    string problems using hashing.
5.  Complete LinkedList and Stack/Queue.
6.  Revisit medium/hard questions and practise explaining optimised
    solutions aloud.

**Goal:** Be able to solve the core questions independently, not merely
recognise or memorise their solutions.
