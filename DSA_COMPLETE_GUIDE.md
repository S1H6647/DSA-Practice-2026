# Data Structures and Algorithms - Complete Guide

This document provides a comprehensive overview of all DSA topics, problems, theoretical new_solutions, and pseudocode.

---

## Table of Contents

1. [Greedy Approach](#1-greedy-approach)
2. [Backtracking](#2-backtracking)
3. [Dynamic Programming](#3-dynamic-programming)
4. [Graph Algorithms](#4-graph-algorithms)
5. [Sorting Algorithms](#5-sorting-algorithms)
6. [Search Algorithms](#6-search-algorithms)
7. [Tree Data Structures](#7-tree-data-structures)
8. [Heap Data Structure](#8-heap-data-structure)
9. [Hashing Techniques](#9-hashing-techniques)
10. [Heuristic Algorithms](#10-heuristic-algorithms)
11. [Threading & Concurrency](#11-threading--concurrency)

---

## 1. Greedy Approach

### 1.1 Job Sequencing Problem

**Problem:** Given jobs with profits and deadlines, schedule jobs to maximize total profit. Each job takes unit time and
must be completed before its deadline.

**Theory:**

- Sort jobs by profit in descending order
- Iterate through jobs and place each job in the latest available slot before its deadline
- Use a boolean array to track filled slots
- Time Complexity: O(n²), Space Complexity: O(d) where d is max deadline

**Pseudocode:**

```
FUNCTION JobSequencing(profit[], deadlines[]):
    maxDeadline = FIND_MAX(deadlines)
    result = ARRAY[maxDeadline]
    slotFilled = ARRAY[maxDeadline] initialized to FALSE
    totalProfit = 0
    
    FOR each job i from 0 to length(profit)-1:
        slot = MIN(maxDeadline, deadlines[i]) - 1
        
        WHILE slot >= 0:
            IF NOT slotFilled[slot]:
                slotFilled[slot] = TRUE
                result[slot] = profit[i]
                totalProfit += profit[i]
                BREAK
            END IF
            slot = slot - 1
        END WHILE
    END FOR
    
    RETURN result, totalProfit
END FUNCTION
```

### 1.2 Activity Selection Problem

**Problem:** Given activities with start and finish times, select the maximum number of activities that can be performed
by a single person.

**Theory:**

- Sort activities by finish time in ascending order
- Always pick the activity with the earliest finish time
- Time Complexity: O(n²) for sorting, Space Complexity: O(1)

**Pseudocode:**

```
FUNCTION ActivitySelection(start[], finish[]):
    SORT_BOTH_ARRAYS_BY(finish, start)  // Sort by finish time
    
    selected = ARRAY[0]  // First activity always selected
    lastFinish = finish[0]
    
    FOR i from 1 to length(start)-1:
        IF start[i] >= lastFinish:
            ADD selected, i
            lastFinish = finish[i]
        END IF
    END FOR
    
    RETURN selected
END FUNCTION
```

### 1.3 Fractional Knapsack Problem

**Problem:** Given items with weights and profits, fill a knapsack of capacity W to maximize profit. Items can be
broken (fractional).

**Theory:**

- Calculate profit/weight ratio for each item
- Sort items by ratio in descending order
- Take items with highest ratio first, take fractions if needed
- Time Complexity: O(n²), Space Complexity: O(1)

**Pseudocode:**

```
FUNCTION FractionalKnapsack(weight[], profit[], capacity):
    SORT_BY_RATIO_DESCENDING(profit, weight)  // ratio = profit/weight
    
    totalProfit = 0
    remainingCapacity = capacity
    
    FOR i from 0 to length(weight)-1:
        IF weight[i] <= remainingCapacity:
            totalProfit += profit[i]
            remainingCapacity -= weight[i]
        ELSE:
            fraction = remainingCapacity / weight[i]
            totalProfit += profit[i] * fraction
            BREAK
        END IF
    END FOR
    
    RETURN totalProfit
END FUNCTION
```

---

## 2. Backtracking

### 2.1 N-Queens Problem

**Problem:** Place N queens on an N×N chessboard such that no two queens threaten each other.

**Theory:**

- Use recursion to place queens column by column
- Check if position is safe (no queens in same row or diagonals)
- Backtrack if no safe position found
- Time Complexity: O(N!), Space Complexity: O(N²)

**Pseudocode:**

```
FUNCTION SolveNQueens(n):
    board = CREATE_BOARD(n, n, filled with 'X')
    new_solutions = EMPTY_LIST
    
    PLACE_QUEEN(board, 0, new_solutions)
    
    RETURN new_solutions
END FUNCTION

FUNCTION PLACE_QUEEN(board, col, new_solutions):
    IF col == length(board):
        ADD COPY_OF(board) TO new_solutions
        RETURN
    END IF
    
    FOR row from 0 to length(board)-1:
        IF IS_SAFE(board, row, col):
            board[row][col] = 'Q'
            PLACE_QUEEN(board, col + 1, new_solutions)
            board[row][col] = 'X'  // Backtrack
        END IF
    END FOR
END FUNCTION

FUNCTION IS_SAFE(board, row, col):
    // Check same row on left side
    FOR j from 0 to col-1:
        IF board[row][j] == 'Q':
            RETURN FALSE
        END IF
    END FOR
    
    // Check upper diagonal on left side
    i = row, j = col
    WHILE i >= 0 AND j >= 0:
        IF board[i][j] == 'Q':
            RETURN FALSE
        END IF
        i--, j--
    END WHILE
    
    // Check lower diagonal on left side
    i = row, j = col
    WHILE i < length(board) AND j >= 0:
        IF board[i][j] == 'Q':
            RETURN FALSE
        END IF
        i++, j--
    END WHILE
    
    RETURN TRUE
END FUNCTION
```

### 2.2 Subset Sum Problem

**Problem:** Find all subsets of a set of numbers that sum to a target value.

**Theory:**

- Use recursion with include/exclude pattern
- Prune branches where current sum exceeds target
- Backtrack to explore all possibilities
- Time Complexity: O(2^n), Space Complexity: O(n)

**Pseudocode:**

```
FUNCTION FindSubsets(nums[], target):
    result = EMPTY_LIST
    BACKTRACK(nums, 0, target, 0, EMPTY_LIST, result)
    RETURN result
END FUNCTION

FUNCTION BACKTRACK(nums, index, target, currentSum, chosen, result):
    IF currentSum == target:
        ADD COPY_OF(chosen) TO result
        RETURN
    END IF
    
    IF currentSum > target OR index == length(nums):
        RETURN  // Pruning
    END IF
    
    // Include current element
    ADD nums[index] TO chosen
    BACKTRACK(nums, index + 1, target, currentSum + nums[index], chosen, result)
    REMOVE_LAST(chosen)
    
    // Exclude current element
    BACKTRACK(nums, index + 1, target, currentSum, chosen, result)
END FUNCTION
```

### 2.3 String Permutations

**Problem:** Generate all permutations of a given string.

**Theory:**

- Use recursion to fix one character at a time
- Generate permutations of remaining characters
- Time Complexity: O(n!), Space Complexity: O(n)

**Pseudocode:**

```
FUNCTION GeneratePermutations(string):
    result = EMPTY_LIST
    PERMUTE(string, "", result)
    RETURN result
END FUNCTION

FUNCTION PERMUTE(remaining, current, result):
    IF remaining IS EMPTY:
        ADD current TO result
        RETURN
    END IF
    
    FOR i from 0 to length(remaining)-1:
        char = remaining[i]
        newRemaining = SUBSTRING(remaining, 0, i) + SUBSTRING(remaining, i+1)
        PERMUTE(newRemaining, current + char, result)
    END FOR
END FUNCTION
```

---

## 3. Dynamic Programming

### 3.1 0/1 Knapsack Problem

**Problem:** Given items with weights and values, select items to maximize value without exceeding capacity. Items
cannot be broken.

**Theory:**

- Use 2D DP table: dp[i][w] = max value using first i items with capacity w
- For each item, decide to include or exclude
- Time Complexity: O(n×W), Space Complexity: O(n×W)

**Pseudocode:**

```
FUNCTION Knapsack01(weight[], profit[], capacity):
    n = length(profit)
    dp = 2D_ARRAY[n+1][capacity+1] initialized to 0
    
    FOR i from 1 to n:
        FOR w from 1 to capacity:
            IF weight[i-1] <= w:
                dp[i][w] = MAX(
                    dp[i-1][w],                              // Exclude
                    profit[i-1] + dp[i-1][w - weight[i-1]]   // Include
                )
            ELSE:
                dp[i][w] = dp[i-1][w]  // Can't include
            END IF
        END FOR
    END FOR
    
    RETURN dp[n][capacity]
END FUNCTION
```

### 3.2 Longest Common Subsequence (LCS)

**Problem:** Find the longest subsequence common to two strings.

**Theory:**

- Use 2D DP table
- If characters match: dp[i][j] = 1 + dp[i-1][j-1]
- If not match: dp[i][j] = MAX(dp[i-1][j], dp[i][j-1])
- Time Complexity: O(m×n), Space Complexity: O(m×n)

**Pseudocode:**

```
FUNCTION LCS(string1, string2):
    m = length(string1)
    n = length(string2)
    dp = 2D_ARRAY[m+1][n+1] initialized to 0
    
    FOR i from 1 to m:
        FOR j from 1 to n:
            IF string1[i-1] == string2[j-1]:
                dp[i][j] = 1 + dp[i-1][j-1]
            ELSE:
                dp[i][j] = MAX(dp[i-1][j], dp[i][j-1])
            END IF
        END FOR
    END FOR
    
    // Backtrack to get actual subsequence
    subsequence = ""
    i = m, j = n
    WHILE i > 0 AND j > 0:
        IF string1[i-1] == string2[j-1]:
            PREPEND string1[i-1] TO subsequence
            i--, j--
        ELSE IF dp[i-1][j] > dp[i][j-1]:
            i--
        ELSE:
            j--
        END IF
    END WHILE
    
    RETURN dp[m][n], subsequence
END FUNCTION
```

### 3.3 Fibonacci with Memoization

**Problem:** Calculate nth Fibonacci number efficiently.

**Theory:**

- Use memoization to store computed values
- Avoid redundant calculations
- Time Complexity: O(n), Space Complexity: O(n)

**Pseudocode:**

```
FUNCTION Fibonacci(n):
    dp = ARRAY[n+1] initialized to -1
    RETURN FIB_HELPER(n, dp)
END FUNCTION

FUNCTION FIB_HELPER(n, dp):
    IF n == 0 OR n == 1:
        RETURN n
    END IF
    
    IF dp[n] != -1:
        RETURN dp[n]
    END IF
    
    dp[n] = FIB_HELPER(n-1, dp) + FIB_HELPER(n-2, dp)
    RETURN dp[n]
END FUNCTION
```

### 3.4 Minimum Coin Exchange

**Problem:** Find minimum number of coins needed to make a target amount.

**Theory:**

- Use 1D DP array: dp[i] = min coins for amount i
- For each amount, try all coins
- Time Complexity: O(amount × coins), Space Complexity: O(amount)

**Pseudocode:**

```
FUNCTION MinCoinExchange(coins[], target):
    dp = ARRAY[target+1] initialized to target+1
    dp[0] = 0
    
    FOR i from 0 to length(coins)-1:
        FOR j from coins[i] to target:
            dp[j] = MIN(dp[j], dp[j - coins[i]] + 1)
        END FOR
    END FOR
    
    IF dp[target] > target:
        RETURN "Impossible"
    ELSE:
        RETURN dp[target]
    END IF
END FUNCTION
```

---

## 4. Graph Algorithms

### 4.1 Dijkstra's Algorithm (Shortest Path)

**Problem:** Find shortest path from source to all vertices in a weighted graph with non-negative edges.

**Theory:**

- Greedy approach: always pick the vertex with minimum distance
- Relax all adjacent edges
- Time Complexity: O(V²), Space Complexity: O(V)

**Pseudocode:**

```
FUNCTION Dijkstra(graph, source):
    V = number of vertices
    distance = ARRAY[V] initialized to INFINITY
    visited = ARRAY[V] initialized to FALSE
    parent = ARRAY[V] initialized to -1
    
    distance[source] = 0
    
    FOR i from 0 to V-1:
        u = FIND_MIN_VERTEX(distance, visited)
        IF u == -1: BREAK
        
        visited[u] = TRUE
        
        FOR each neighbor v of u:
            IF NOT visited[v] AND graph[u][v] != 0:
                newDist = distance[u] + graph[u][v]
                IF newDist < distance[v]:
                    distance[v] = newDist
                    parent[v] = u
                END IF
            END IF
        END FOR
    END FOR
    
    RETURN distance, parent
END FUNCTION

FUNCTION FIND_MIN_VERTEX(distance, visited):
    min = INFINITY
    minIndex = -1
    FOR i from 0 to length(distance)-1:
        IF NOT visited[i] AND distance[i] < min:
            min = distance[i]
            minIndex = i
        END IF
    END FOR
    RETURN minIndex
END FUNCTION
```

### 4.2 Bellman-Ford Algorithm

**Problem:** Find shortest paths from source to all vertices, handles negative weights.

**Theory:**

- Relax all edges V-1 times
- Check for negative cycles in Vth iteration
- Time Complexity: O(V×E), Space Complexity: O(V)

**Pseudocode:**

```
FUNCTION BellmanFord(edges, V, source):
    distance = ARRAY[V] initialized to INFINITY
    distance[source] = 0
    
    // Relax edges V-1 times
    FOR i from 0 to V-2:
        FOR each edge (u, v, w) in edges:
            IF distance[u] != INFINITY AND distance[u] + w < distance[v]:
                distance[v] = distance[u] + w
            END IF
        END FOR
    END FOR
    
    // Check for negative cycles
    FOR each edge (u, v, w) in edges:
        IF distance[u] + w < distance[v]:
            RETURN "Negative cycle detected"
        END IF
    END FOR
    
    RETURN distance
END FUNCTION
```

### 4.3 Floyd-Warshall Algorithm

**Problem:** Find shortest paths between all pairs of vertices.

**Theory:**

- Dynamic programming: consider each vertex as intermediate
- d[i][j] = min(d[i][j], d[i][k] + d[k][j])
- Time Complexity: O(V³), Space Complexity: O(V²)

**Pseudocode:**

```
FUNCTION FloydWarshall(graph):
    V = number of vertices
    dist = COPY_OF(graph)
    
    // Initialize diagonal to 0, rest to INFINITY if no edge
    FOR i from 0 to V-1:
        FOR j from 0 to V-1:
            IF i == j:
                dist[i][j] = 0
            ELSE IF dist[i][j] == 0:
                dist[i][j] = INFINITY
            END IF
        END FOR
    END FOR
    
    // Dynamic programming
    FOR k from 0 to V-1:          // Intermediate vertex
        FOR i from 0 to V-1:      // Source vertex
            FOR j from 0 to V-1:  // Destination vertex
                IF dist[i][k] + dist[k][j] < dist[i][j]:
                    dist[i][j] = dist[i][k] + dist[k][j]
                END IF
            END FOR
        END FOR
    END FOR
    
    RETURN dist
END FUNCTION
```

### 4.4 Prim's Algorithm (MST)

**Problem:** Find Minimum Spanning Tree of a weighted undirected graph.

**Theory:**

- Greedy: always pick minimum weight edge from MST to non-MST vertex
- Use key values to track minimum edge weights
- Time Complexity: O(V²), Space Complexity: O(V)

**Pseudocode:**

```
FUNCTION Prims(graph, source):
    V = number of vertices
    visited = ARRAY[V] initialized to FALSE
    distance = ARRAY[V] initialized to INFINITY
    parent = ARRAY[V] initialized to -1
    
    distance[source] = 0
    
    FOR count from 0 to V-1:
        u = FIND_MIN_VERTEX(distance, visited)
        IF u == -1: BREAK
        
        visited[u] = TRUE
        
        FOR v from 0 to V-1:
            IF graph[u][v] != 0 AND NOT visited[v] AND graph[u][v] < distance[v]:
                distance[v] = graph[u][v]
                parent[v] = u
            END IF
        END FOR
    END FOR
    
    RETURN parent, distance
END FUNCTION
```

---

## 5. Sorting Algorithms

### 5.1 Merge Sort

**Problem:** Sort an array using divide and conquer.

**Theory:**

- Divide: Split array into two halves
- Conquer: Recursively sort both halves
- Combine: Merge two sorted halves
- Time Complexity: O(n log n), Space Complexity: O(n)

**Pseudocode:**

```
FUNCTION MergeSort(array, start, end):
    IF start < end:
        mid = (start + end) / 2
        MergeSort(array, start, mid)
        MergeSort(array, mid + 1, end)
        Merge(array, start, mid, end)
    END IF
END FUNCTION

FUNCTION Merge(array, start, mid, end):
    temp = ARRAY[end - start + 1]
    i = start
    j = mid + 1
    k = 0
    
    WHILE i <= mid AND j <= end:
        IF array[i] <= array[j]:
            temp[k] = array[i]
            i++, k++
        ELSE:
            temp[k] = array[j]
            j++, k++
        END IF
    END WHILE
    
    WHILE i <= mid:
        temp[k] = array[i]
        i++, k++
    END WHILE
    
    WHILE j <= end:
        temp[k] = array[j]
        j++, k++
    END WHILE
    
    // Copy back to original array
    FOR l from 0 to length(temp)-1:
        array[start + l] = temp[l]
    END FOR
END FUNCTION
```

### 5.2 Heap Sort

**Problem:** Sort using heap data structure.

**Theory:**

- Build max heap from array
- Repeatedly extract maximum and heapify
- Time Complexity: O(n log n), Space Complexity: O(1)

**Pseudocode:**

```
FUNCTION HeapSort(array):
    n = length(array)
    
    // Build max heap
    FOR i from n/2 - 1 down to 0:
        Heapify(array, n, i)
    END FOR
    
    // Extract elements one by one
    FOR i from n-1 down to 0:
        SWAP(array[0], array[i])
        Heapify(array, i, 0)
    END FOR
END FUNCTION

FUNCTION Heapify(array, n, i):
    largest = i
    left = 2*i + 1
    right = 2*i + 2
    
    IF left < n AND array[left] > array[largest]:
        largest = left
    END IF
    
    IF right < n AND array[right] > array[largest]:
        largest = right
    END IF
    
    IF largest != i:
        SWAP(array[i], array[largest])
        Heapify(array, n, largest)
    END IF
END FUNCTION
```

---

## 6. Search Algorithms

### 6.1 Binary Search

**Problem:** Find an element in a sorted array efficiently.

**Theory:**

- Compare target with middle element
- Eliminate half of the array in each step
- Time Complexity: O(log n), Space Complexity: O(1)

**Pseudocode:**

```
FUNCTION BinarySearch(array, target):
    low = 0
    high = length(array) - 1
    
    WHILE low <= high:
        mid = low + (high - low) / 2
        
        IF array[mid] == target:
            RETURN mid
        ELSE IF array[mid] < target:
            low = mid + 1
        ELSE:
            high = mid - 1
        END IF
    END WHILE
    
    RETURN -1  // Not found
END FUNCTION
```

---

## 7. Tree Data Structures

### 7.1 Binary Search Tree (BST)

**Problem:** Implement BST with insert, delete, and traverse operations.

**Theory:**

- Left subtree: all values < root
- Right subtree: all values > root
- Operations: O(h) where h is height

**Pseudocode:**

```
FUNCTION CreateBST(root, data):
    IF root == NULL:
        RETURN NEW_NODE(data)
    END IF
    
    IF data < root.data:
        root.left = CreateBST(root.left, data)
    ELSE IF data > root.data:
        root.right = CreateBST(root.right, data)
    END IF
    
    RETURN root
END FUNCTION

FUNCTION DeleteBST(root, data):
    IF root == NULL:
        RETURN NULL
    END IF
    
    IF data < root.data:
        root.left = DeleteBST(root.left, data)
    ELSE IF data > root.data:
        root.right = DeleteBST(root.right, data)
    ELSE:
        // Node found
        IF root.left == NULL:
            RETURN root.right
        IF root.right == NULL:
            RETURN root.left
        
        // Two children: find inorder predecessor
        root.data = FindMax(root.left)
        root.left = DeleteBST(root.left, root.data)
    END IF
    
    RETURN root
END FUNCTION

FUNCTION FindMax(node):
    WHILE node.right != NULL:
        node = node.right
    END WHILE
    RETURN node.data
END FUNCTION

FUNCTION Inorder(root):
    IF root != NULL:
        Inorder(root.left)
        PRINT root.data
        Inorder(root.right)
    END IF
END FUNCTION
```

### 7.2 AVL Tree (Self-Balancing BST)

**Problem:** Implement self-balancing BST to maintain O(log n) operations.

**Theory:**

- Balance Factor = height(left) - height(right)
- Must be -1, 0, or 1; otherwise rebalance using rotations
- Four cases: LL, RR, LR, RL
- Time Complexity: O(log n) for all operations

**Pseudocode:**

```
FUNCTION GetHeight(node):
    IF node == NULL:
        RETURN 0
    END IF
    RETURN node.height
END FUNCTION

FUNCTION GetBalance(node):
    IF node == NULL:
        RETURN 0
    END IF
    RETURN GetHeight(node.left) - GetHeight(node.right)
END FUNCTION

FUNCTION CreateAVL(root, data):
    IF root == NULL:
        RETURN NEW_NODE(data)
    END IF
    
    IF data < root.data:
        root.left = CreateAVL(root.left, data)
    ELSE IF data > root.data:
        root.right = CreateAVL(root.right, data)
    ELSE:
        RETURN root
    END IF
    
    // Update height
    root.height = 1 + MAX(GetHeight(root.left), GetHeight(root.right))
    
    // Get balance factor
    balance = GetBalance(root)
    
    // LL Case
    IF balance > 1 AND data < root.left.data:
        RETURN RightRotate(root)
    END IF
    
    // RR Case
    IF balance < -1 AND data > root.right.data:
        RETURN LeftRotate(root)
    END IF
    
    // LR Case
    IF balance > 1 AND data > root.left.data:
        root.left = LeftRotate(root.left)
        RETURN RightRotate(root)
    END IF
    
    // RL Case
    IF balance < -1 AND data < root.right.data:
        root.right = RightRotate(root.right)
        RETURN LeftRotate(root)
    END IF
    
    RETURN root
END FUNCTION

FUNCTION RightRotate(y):
    x = y.left
    T2 = x.right
    
    x.right = y
    y.left = T2
    
    y.height = 1 + MAX(GetHeight(y.left), GetHeight(y.right))
    x.height = 1 + MAX(GetHeight(x.left), GetHeight(x.right))
    
    RETURN x
END FUNCTION

FUNCTION LeftRotate(x):
    y = x.right
    T2 = y.left
    
    y.left = x
    x.right = T2
    
    x.height = 1 + MAX(GetHeight(x.left), GetHeight(x.right))
    y.height = 1 + MAX(GetHeight(y.left), GetHeight(y.right))
    
    RETURN y
END FUNCTION
```

---

## 8. Heap Data Structure

### 8.1 Max Heap Operations

**Problem:** Implement max heap with insert, extract max, and heapify.

**Theory:**

- Complete binary tree where parent >= children
- Array representation: parent at i, children at 2i+1 and 2i+2
- Time Complexity: Insert/Extract: O(log n), Heapify: O(n)

**Pseudocode:**

```
FUNCTION Insert(heap, data):
    heap.array[heap.size] = data
    heap.size = heap.size + 1
    
    // Heapify up
    i = heap.size - 1
    WHILE i > 0 AND heap.array[PARENT(i)] < heap.array[i]:
        SWAP(heap.array[PARENT(i)], heap.array[i])
        i = PARENT(i)
    END WHILE
END FUNCTION

FUNCTION ExtractMax(heap):
    IF heap.size <= 0:
        RETURN NULL
    END IF
    
    max = heap.array[0]
    heap.array[0] = heap.array[heap.size - 1]
    heap.size = heap.size - 1
    Heapify(heap, 0)
    
    RETURN max
END FUNCTION

FUNCTION Heapify(heap, i):
    largest = i
    left = 2*i + 1
    right = 2*i + 2
    
    IF left < heap.size AND heap.array[left] > heap.array[largest]:
        largest = left
    END IF
    
    IF right < heap.size AND heap.array[right] > heap.array[largest]:
        largest = right
    END IF
    
    IF largest != i:
        SWAP(heap.array[i], heap.array[largest])
        Heapify(heap, largest)
    END IF
END FUNCTION

FUNCTION PARENT(i):
    RETURN (i - 1) / 2
END FUNCTION
```

---

## 9. Hashing Techniques

### 9.1 Linear Probing

**Problem:** Handle collisions by linearly searching for next empty slot.

**Theory:**

- Hash function: h(k) = (2k + 3) % m
- If collision: h(k, i) = (h(k) + i) % m
- Time Complexity: O(1) average, O(n) worst

**Pseudocode:**

```
FUNCTION Insert(data):
    index = Hash(data)
    i = 0
    
    WHILE table[index] != EMPTY:
        index = (index + i) % m
        i = i + 1
    END WHILE
    
    table[index] = data
END FUNCTION

FUNCTION Hash(data):
    RETURN (2 * data + 3) % m
END FUNCTION
```

### 9.2 Quadratic Probing

**Problem:** Handle collisions by quadratically searching for next slot.

**Theory:**

- If collision: h(k, i) = (h(k) + i²) % m
- Reduces clustering compared to linear probing
- Time Complexity: O(1) average

**Pseudocode:**

```
FUNCTION Insert(data):
    index = Hash(data)
    i = 0
    
    WHILE table[index] != EMPTY:
        index = (index + i * i) % m
        i = i + 1
    END WHILE
    
    table[index] = data
END FUNCTION

FUNCTION Hash(data):
    RETURN (2 * data + 3) % m
END FUNCTION
```

### 9.3 Double Hashing

**Problem:** Use two hash functions to handle collisions.

**Theory:**

- h(k, i) = (h1(k) + i × h2(k)) % m
- Provides better distribution than single hash
- Time Complexity: O(1) average

**Pseudocode:**

```
FUNCTION Insert(data):
    index = Hash1(data)
    i = 0
    
    WHILE table[index] != EMPTY:
        index = (index + i * Hash2(data)) % m
        i = i + 1
    END WHILE
    
    table[index] = data
END FUNCTION

FUNCTION Hash1(data):
    RETURN (2 * data + 3) % m
END FUNCTION

FUNCTION Hash2(data):
    RETURN (3 * data + 5) % m  // Different hash function
END FUNCTION
```

---

## 10. Heuristic Algorithms

### 10.1 Hill Climbing

**Problem:** Find local optimum by iteratively moving to better neighboring new_solutions.

**Theory:**

- Start with random solution
- Generate neighbors and move to better one
- Stop when no improvement possible
- May get stuck in local optima

**Pseudocode:**

```
FUNCTION HillClimbing():
    current = GENERATE_RANDOM_SOLUTION()
    currentScore = EVALUATE(current)
    
    REPEAT:
        improved = FALSE
        neighbors = GENERATE_NEIGHBORS(current)
        
        FOR each neighbor IN neighbors:
            score = EVALUATE(neighbor)
            IF score < currentScore:  // For minimization
                current = neighbor
                currentScore = score
                improved = TRUE
            END IF
        END FOR
    UNTIL NOT improved
    
    RETURN current
END FUNCTION

FUNCTION GENERATE_NEIGHBORS(solution):
    neighbors = EMPTY_LIST
    FOR i from 1 to length(solution)-1:
        FOR j from i+1 to length(solution)-1:
            neighbor = COPY(solution)
            SWAP(neighbor[i], neighbor[j])
            ADD neighbor TO neighbors
        END FOR
    END FOR
    RETURN neighbors
END FUNCTION
```

### 10.2 Hill Climbing for TSP

**Problem:** Solve Traveling Salesman Problem using hill climbing.

**Theory:**

- Tour is a permutation of cities
- Neighbor generated by swapping two cities
- Calculate tour cost as evaluation function

**Pseudocode:**

```
FUNCTION TSP_HillClimbing(costMatrix):
    n = length(costMatrix)
    bestTour = RANDOM_TOUR(n)
    bestCost = TOUR_COST(bestTour, costMatrix)
    
    REPEAT:
        improved = FALSE
        
        FOR i from 1 to n-1:
            FOR j from i+1 to n-1:
                neighbor = COPY(bestTour)
                SWAP(neighbor[i], neighbor[j])
                cost = TOUR_COST(neighbor, costMatrix)
                
                IF cost < bestCost:
                    bestTour = neighbor
                    bestCost = cost
                    improved = TRUE
                END IF
            END FOR
        END FOR
    UNTIL NOT improved
    
    RETURN bestTour, bestCost
END FUNCTION

FUNCTION TOUR_COST(tour, costMatrix):
    cost = 0
    FOR i from 0 to length(tour)-2:
        cost += costMatrix[tour[i]][tour[i+1]]
    END FOR
    cost += costMatrix[tour[length(tour)-1]][tour[0]]  // Return to start
    RETURN cost
END FUNCTION
```

### 10.3 A* Search Algorithm

**Problem:** Find shortest path using heuristic to guide search.

**Theory:**

- f(n) = g(n) + h(n) where g = actual cost, h = heuristic estimate
- Always expand node with minimum f(n)
- Admissible heuristic guarantees optimal solution

**Pseudocode:**

```
FUNCTION AStar(graph, start, goal, heuristic):
    visited = ARRAY[V] initialized to FALSE
    g = ARRAY[V] initialized to INFINITY  // Actual cost
    parent = ARRAY[V] initialized to -1
    
    g[start] = 0
    
    WHILE TRUE:
        // Find unvisited node with minimum f = g + h
        u = -1
        minF = INFINITY
        
        FOR i from 0 to V-1:
            IF NOT visited[i] AND g[i] + heuristic[i] < minF:
                minF = g[i] + heuristic[i]
                u = i
            END IF
        END FOR
        
        IF u == -1:
            RETURN "No path found"
        END IF
        
        IF u == goal:
            RETURN RECONSTRUCT_PATH(parent, start, goal)
        END IF
        
        visited[u] = TRUE
        
        FOR each neighbor v of u:
            IF NOT visited[v] AND graph[u][v] != 0:
                newG = g[u] + graph[u][v]
                IF newG < g[v]:
                    g[v] = newG
                    parent[v] = u
                END IF
            END IF
        END FOR
    END WHILE
END FUNCTION
```

---

## 11. Threading & Concurrency

### 11.1 Basic Thread Creation

**Problem:** Create and run multiple threads.

**Theory:**

- Thread class represents independent flow of execution
- Implements Runnable interface for task definition
- start() method begins thread execution

**Pseudocode:**

```
CLASS Basic IMPLEMENTS Runnable:
    
    FUNCTION main():
        // Create and start one thread
        thread = NEW Thread(NEW Basic())
        thread.start()
        
        PRINT "Main thread: " + CURRENT_THREAD_NAME
        
        // Create multiple threads
        FOR i from 0 to 9:
            t = NEW Thread(NEW Basic())
            t.start()
        END FOR
    END FUNCTION
    
    FUNCTION run():
        PRINT "Child thread: " + CURRENT_THREAD_NAME
    END FUNCTION
    
END CLASS
```

### 11.2 Deadlock Prevention

**Problem:** Avoid deadlock when multiple threads access shared resources.

**Theory:**

- Deadlock occurs when threads wait for each other indefinitely
- Solution: Always acquire locks in the same order
- Use lock ordering based on resource IDs

**Pseudocode:**

```
FUNCTION Transfer(from, to, amount):
    // Order locks by ID to prevent deadlock
    IF from.id < to.id:
        first = from
        second = to
    ELSE:
        first = to
        second = from
    END IF
    
    SYNCHRONIZED(first):
        SLEEP(100)  // Simulate processing
        
        SYNCHRONIZED(second):
            from.withdraw(amount)
            to.deposit(amount)
            PRINT "Transferred " + amount
        END SYNCHRONIZED
    END SYNCHRONIZED
END FUNCTION

FUNCTION main():
    acc1 = NEW Account(1, 1000)
    acc2 = NEW Account(2, 1000)
    
    pool = NEW_FIXED_THREAD_POOL(2)
    
    // Both transfers will use same lock order
    pool.submit(() -> Transfer(acc1, acc2, 100))
    pool.submit(() -> Transfer(acc2, acc1, 200))
    
    pool.shutdown()
END FUNCTION
```

### 11.3 CompletableFuture for Async Operations

**Problem:** Perform asynchronous computations and chain operations.

**Theory:**

- CompletableFuture represents future result of async computation
- supplyAsync: run supplier asynchronously
- thenApply: transform result
- thenAccept: consume result
- Non-blocking operations

**Pseudocode:**

```
FUNCTION AsyncComputation():
    numbers = [1, 2, 3, 4]
    
    // Start async computation
    sumFuture = supplyAsync(() -> CALCULATE_SUM(numbers))
    
    // Chain transformation
    squaredFuture = sumFuture.thenApply(result -> result * result)
    
    // Chain consumption
    printFuture = squaredFuture.thenAccept(result -> 
        PRINT "Result: " + result
    )
    
    PRINT "Main thread continues..."
    
    // Wait for completion
    printFuture.join()
END FUNCTION

FUNCTION CALCULATE_SUM(numbers):
    SLEEP(200)  // Simulate work
    sum = 0
    FOR n IN numbers:
        sum = sum + n
    END FOR
    RETURN sum
END FUNCTION
```

### 11.4 Parallel Matrix Multiplication

**Problem:** Multiply large matrices using multiple threads for performance.

**Theory:**

- Divide matrix into rows/blocks
- Process each row/block in separate thread
- Use thread pool for efficient resource management
- Time Complexity: Still O(n³) but faster due to parallelism

**Pseudocode:**

```
FUNCTION ParallelMatrixMultiply(A, B):
    rowsA = length(A)
    colsA = length(A[0])
    colsB = length(B[0])
    
    result = 2D_ARRAY[rowsA][colsB]
    coreCount = AVAILABLE_PROCESSORS
    
    executor = NEW_FIXED_THREAD_POOL(coreCount)
    futures = ARRAY[rowsA]
    
    // Submit row computation tasks
    FOR i from 0 to rowsA-1:
        row = i
        futures[i] = executor.submit(() -> {
            FOR j from 0 to colsB-1:
                sum = 0
                FOR k from 0 to colsA-1:
                    sum = sum + A[row][k] * B[k][j]
                END FOR
                result[row][j] = sum
            END FOR
        })
    END FOR
    
    // Wait for all threads
    FOR each future IN futures:
        future.get()
    END FOR
    
    executor.shutdown()
    RETURN result
END FUNCTION
```

### 11.5 Merge K Sorted Linked Lists

**Problem:** Merge k sorted linked lists into one sorted list efficiently.

**Theory:**

- Use Min-Heap (Priority Queue) to track smallest elements
- Time Complexity: O(N log k) where N = total elements, k = number of lists
- Space Complexity: O(k) for heap

**Pseudocode:**

```
FUNCTION MergeKLists(lists):
    IF lists IS EMPTY:
        RETURN NULL
    END IF
    
    // Min-heap ordered by node value
    pq = NEW_PRIORITY_QUEUE((a, b) -> a.val - b.val)
    
    // Add heads of all lists to heap
    FOR head IN lists:
        IF head != NULL:
            pq.offer(head)
        END IF
    END FOR
    
    dummy = NEW_NODE(0)
    tail = dummy
    
    WHILE pq NOT EMPTY:
        node = pq.poll()
        tail.next = node
        tail = tail.next
        
        IF node.next != NULL:
            pq.offer(node.next)
        END IF
    END WHILE
    
    tail.next = NULL
    RETURN dummy.next
END FUNCTION
```

---

## Summary

### Time & Space Complexity Reference

| Algorithm                | Time Complexity      | Space Complexity |
|--------------------------|----------------------|------------------|
| Job Sequencing           | O(n²)                | O(d)             |
| Activity Selection       | O(n²)                | O(1)             |
| Fractional Knapsack      | O(n²)                | O(1)             |
| N-Queens                 | O(N!)                | O(N²)            |
| Subset Sum               | O(2ⁿ)                | O(n)             |
| Permutations             | O(n!)                | O(n)             |
| 0/1 Knapsack (DP)        | O(n×W)               | O(n×W)           |
| LCS                      | O(m×n)               | O(m×n)           |
| Fibonacci (Memo)         | O(n)                 | O(n)             |
| Min Coin Exchange        | O(a×c)               | O(a)             |
| Dijkstra                 | O(V²)                | O(V)             |
| Bellman-Ford             | O(V×E)               | O(V)             |
| Floyd-Warshall           | O(V³)                | O(V²)            |
| Prim's MST               | O(V²)                | O(V)             |
| Merge Sort               | O(n log n)           | O(n)             |
| Heap Sort                | O(n log n)           | O(1)             |
| Binary Search            | O(log n)             | O(1)             |
| BST Operations           | O(h)                 | O(1)             |
| AVL Operations           | O(log n)             | O(1)             |
| Heap Operations          | O(log n)             | O(1)             |
| Hashing                  | O(1) avg, O(n) worst | O(m)             |
| Hill Climbing            | Variable             | O(1)             |
| A* Search                | O(b^d)               | O(b^d)           |
| Parallel Matrix Multiply | O(n³)                | O(n²)            |
| Merge K Lists            | O(N log k)           | O(k)             |

Legend:

- n: number of elements
- V: vertices in graph
- E: edges in graph
- W: capacity in knapsack
- m: table size in hashing
- h: height of tree
- b: branching factor
- d: depth of solution
- k: number of lists
- N: total elements
- a: target amount
- c: number of coin types
