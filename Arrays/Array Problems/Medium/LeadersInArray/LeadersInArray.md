# Leaders in an Array

## Problem Statement

An element in an array is called a **leader** if it is greater than all the elements to its right.  
The rightmost element of the array is always a leader.

## Example

**Input**
[10, 22, 12, 3, 0, 6]

markdown
Copy code

**Output**
[22, 12, 6]

markdown
Copy code

**Explanation**

- `6` is a leader because there are no elements to its right  
- `12` is greater than `3`, `0`, and `6`  
- `22` is greater than `12`, `3`, `0`, and `6`

## Approach 1: Brute Force Approach

### Idea

For each element in the array, check all the elements to its right.  
If no element on the right is greater than the current element, then the element is a leader.

### Pseudocode

function findLeaders(array):
n = length of array
leaders = empty list

php
Copy code
for i from 0 to n-1:
    isLeader = true

    for j from i+1 to n-1:
        if array[j] > array[i]:
            isLeader = false
            break

    if isLeader:
        add array[i] to leaders

return leaders
csharp
Copy code

### Time Complexity

O(n²)

### Space Complexity

O(k), where k is the number of leaders

## Approach 2: Optimal Approach (Right to Left Traversal)

### Idea

Traverse the array from right to left while maintaining the maximum element seen so far.  
If the current element is greater than this maximum, it is a leader.

### Pseudocode

function findLeaders(array):
n = length of array
leaders = empty list
maxFromRight = -infinity

sql
Copy code
for i from n-1 down to 0:
    if array[i] > maxFromRight:
        add array[i] to leaders
        maxFromRight = array[i]

reverse leaders
return leaders
scss
Copy code

### Time Complexity

O(n)

### Space Complexity

O(k)

## Key Takeaway

Any element greater than all elements to its right will be greater than the maximum element encountered so far when traversing from the right.