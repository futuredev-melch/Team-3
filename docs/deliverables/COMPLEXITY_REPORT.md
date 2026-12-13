
# Complexity Analysis Report
## Disaster Evacuation and Shelter Coordination System

## 1. Introduction

This report analyzes the time and auxiliary space complexity of the data structures and algorithms implemented in the Disaster Evacuation and Shelter Coordination System.

The analysis is based on the actual Java source code of the project. It identifies the computational efficiency of each operation and explains how its performance changes as the input size increases.

### Notations

| Symbol | Description |
|---|---|
| n | Number of elements or records |
| V | Number of vertices or locations in the graph |
| E | Number of edges or roads in the graph |
| h | Height of the Binary Search Tree |
| C | Maximum capacity of the custom queue |

**Time Complexity** describes how the execution time of an algorithm grows as the input size increases.

**Auxiliary Space Complexity** describes the additional memory used by an algorithm, excluding the memory occupied by the original input.

---

## 2. Sorting Algorithms

The project implements five sorting algorithms. Each algorithm is used to organize records based on specific system requirements.

| Algorithm | Application | Sorting Criteria | Order |
|---|---|---|---|
| Bubble Sort | Evacuation Requests | Request ID | Ascending |
| Selection Sort | Shelters | Current Occupancy | Ascending |
| Insertion Sort | Evacuation Requests | Urgency Level | Critical to Low |
| Merge Sort | Shelters | Available Capacity | Descending |
| Quick Sort | Evacuation Requests | Request ID | Descending |

### 2.1 Sorting Complexity Comparison

| Algorithm | Best Case | Average Case | Worst Case | Auxiliary Space |
|---|---|---|---|---|
| Bubble Sort | O(n) | O(n²) | O(n²) | O(1) |
| Selection Sort | O(n²) | O(n²) | O(n²) | O(1) |
| Insertion Sort | O(n) | O(n²) | O(n²) | O(1) |
| Merge Sort | O(n log n) | O(n log n) | O(n log n) | O(n) |
| Quick Sort | O(n log n) | O(n log n) | O(n²) | O(log n) average, O(n) worst |

### 2.2 Explanation of Sorting Algorithms

**Bubble Sort**

Bubble Sort repeatedly compares adjacent elements and swaps them when they are in the wrong order. The implementation includes an optimization that stops the algorithm when no swaps occur during a pass.

- Best Case: O(n), when the array is already sorted.
- Average Case: O(n²).
- Worst Case: O(n²), when the array is in reverse order.
- Auxiliary Space: O(1), because sorting is performed in place.

**Selection Sort**

Selection Sort repeatedly finds the smallest element in the unsorted portion of the array and places it in its correct position.

- Best Case: O(n²).
- Average Case: O(n²).
- Worst Case: O(n²).
- Auxiliary Space: O(1).

The algorithm performs comparisons even when the array is already sorted.

**Insertion Sort**

Insertion Sort builds a sorted portion of the array by inserting each new element into its correct position.

- Best Case: O(n), when the elements are already sorted.
- Average Case: O(n²).
- Worst Case: O(n²), when the elements are in reverse order.
- Auxiliary Space: O(1).

It is efficient for small or nearly sorted datasets.

**Merge Sort**

Merge Sort divides the array into smaller portions, sorts each portion recursively, and merges the sorted portions.

- Best Case: O(n log n).
- Average Case: O(n log n).
- Worst Case: O(n log n).
- Auxiliary Space: O(n), because temporary arrays are created during merging.

In this project, Merge Sort is used to arrange shelters according to their available capacity.

**Quick Sort**

Quick Sort selects a pivot, partitions the array around that pivot, and recursively sorts the resulting portions.

- Best Case: O(n log n).
- Average Case: O(n log n).
- Worst Case: O(n²), when partitioning repeatedly produces highly unbalanced portions.
- Auxiliary Space: O(log n) on average and O(n) in the worst case due to recursive calls.

The current implementation uses the last element as its pivot.

---

## 3. Searching Algorithms

The system implements Sequential Search and Binary Search to locate evacuation requests and shelters.

### 3.1 Searching Complexity Comparison

| Algorithm | Best Case | Average Case | Worst Case | Auxiliary Space |
|---|---|---|---|---|
| Sequential Search | O(1) | O(n) | O(n) | O(1) |
| Binary Search (Iterative) | O(1) | O(log n) | O(log n) | O(1) |
| Binary Search (Recursive) | O(1) | O(log n) | O(log n) | O(log n) |

### 3.2 Explanation of Searching Algorithms

**Sequential Search**

Sequential Search checks each element one by one until the target record is found or the array ends.

- Best Case: O(1), when the target is the first element.
- Average Case: O(n).
- Worst Case: O(n), when the target is at the end or does not exist.
- Auxiliary Space: O(1).

The implementation supports searching for evacuation requests and shelters using their IDs.

**Binary Search**

Binary Search repeatedly divides a sorted array into two halves and eliminates the half that cannot contain the target.

- Best Case: O(1), when the target is found at the middle.
- Average Case: O(log n).
- Worst Case: O(log n).
- Iterative Auxiliary Space: O(1).
- Recursive Auxiliary Space: O(log n), due to the recursive call stack.

**Important:** Binary Search requires the input array to be sorted by the same identifier comparison used by the search method. It should not be applied directly to an unsorted array.

---

## 4. Data Structures

The system implements several custom data structures to manage evacuation records, shelter assignments, household identifiers, and other information.

### 4.1 Custom Stack

The Custom Stack uses a linked-node structure and follows the Last In, First Out (LIFO) principle.

| Operation | Time Complexity | Auxiliary Space |
|---|---|---|
| Push | O(1) | O(1) |
| Pop | O(1) | O(1) |
| Peek | O(1) | O(1) |
| Search | O(n) | O(1) |
| Is Empty | O(1) | O(1) |
| Size | O(1) | O(1) |

The stack is used to manage shelter assignment records.

### 4.2 Custom Queue

The Custom Queue uses an array-based circular queue with a predefined capacity.

| Operation | Time Complexity | Auxiliary Space |
|---|---|---|
| Enqueue | O(1) | O(1) |
| Dequeue | O(1) | O(1) |
| Peek | O(1) | O(1) |
| Is Empty | O(1) | O(1) |
| Is Full | O(1) | O(1) |
| Size | O(1) | O(1) |
| Clear | O(C) | O(1) |

The queue follows the First In, First Out (FIFO) principle.

Its storage requirement is O(C), where C represents its fixed capacity.

### 4.3 Custom Linked List

The Custom Linked List stores movement history records using nodes connected through references. It maintains both head and tail references.

| Operation | Time Complexity | Auxiliary Space |
|---|---|---|
| Add | O(1) | O(1) |
| Find by Movement ID | O(n) | O(1) |
| Remove | O(n) | O(1) |
| Display All | O(n) | O(1) |
| Get All Records | O(n) | O(n) |
| Is Empty | O(1) | O(1) |
| Size | O(1) | O(1) |

Adding a record takes constant time because the implementation maintains a tail reference. Searching and removing records require traversal.

### 4.4 Custom Max Heap

The Custom Heap uses an ArrayList to implement a Max Heap, where the largest value is maintained at the root.

| Operation | Time Complexity | Auxiliary Space |
|---|---|---|
| Insert | O(log n) | O(1) |
| Peek | O(1) | O(1) |
| Extract Maximum | O(log n) | O(1) |
| Is Empty | O(1) | O(1) |
| Size | O(1) | O(1) |
| Clear | O(n) | O(1) |

Insertion and extraction require moving through the height of the heap, which is logarithmic for a binary heap.

### 4.5 Binary Search Tree

The Binary Search Tree stores household IDs and supports iterative and recursive operations.

| Operation | Average Case | Worst Case |
|---|---|---|
| Insert | O(log n) | O(n) |
| Search | O(log n) | O(n) |
| Delete | O(log n) | O(n) |
| Traversal | O(n) | O(n) |
| Count Nodes | O(n) | O(n) |

Auxiliary Space:

- Iterative Search and Insert: O(1).
- Recursive Search and Insert: O(h).
- Recursive Delete: O(h).
- Traversal: O(h) for stack-based or recursive traversal.

The project BST is not self-balancing. Therefore, its height can become O(n) if household IDs are inserted in an unfavorable order.

---

## 5. Graph Algorithms

The system uses an adjacency-list graph to represent barangays, locations, shelters, and road connections.

Let:

- V represent the number of locations.
- E represent the number of road connections.

### 5.1 Graph Operations

| Operation | Time Complexity | Auxiliary Space |
|---|---|---|
| Find Location Index | O(V) | O(1) |
| Add Location | O(V) | O(1) additional |
| Add Road | O(V + degree(V)) | O(1) additional |
| Get Connected Roads | O(V) | O(1) |
| BFS | O(V + VE) | O(V) |
| DFS | O(V + VE) | O(V) |

**Implementation Note:**

Although BFS and DFS are conventionally O(V + E) with efficient adjacency-list indexing, this implementation repeatedly uses a linear location lookup when resolving road endpoints.

Consequently, the implementation-specific traversal complexity can reach O(V + VE), rather than the conventional O(V + E).

### 5.2 Breadth-First Search (BFS)

BFS explores accessible neighboring locations level by level using a queue.

It is used to determine the order in which connected locations can be visited.

### 5.3 Depth-First Search (DFS)

DFS explores an accessible path as deeply as possible before backtracking.

The implementation uses recursion to visit connected locations.

---

## 6. Route Recommendation Algorithm

The system implements the A* search algorithm to recommend routes to evacuation shelters.

A* evaluates possible routes using:

- g(n): Actual accumulated route score.
- h(n): Estimated remaining route score.
- f(n): Combined estimated score.

The implementation uses a Java PriorityQueue to process the search node with the lowest f(n) value first.

### 6.1 A* Complexity

The route recommender performs several operations:

1. Identifies the starting location and destination.
2. Calculates remaining road connections using BFS.
3. Finds the minimum accessible road distance.
4. Explores accessible roads using a PriorityQueue.
5. Reconstructs the recommended route.

The implementation performs linear location lookups while resolving road endpoints.

Its running time is graph-dependent. A conservative upper-bound expression for this implementation is:

**O(V² + VE + (V + E)V + (V + E) log(V + E))**

This accounts for preprocessing, repeated linear location lookups, and priority-queue operations. The actual execution time depends on the graph structure and the number of nodes and edges explored.

Auxiliary Space Complexity:

**O(V + E)**

This includes the graph-related search arrays, priority queue, and route reconstruction information.

### 6.2 Risk-Based Route Scoring

The route recommender assigns different weights to road risk levels:

| Risk Level | Weight |
|---|---:|
| LOW | 1 |
| MEDIUM | 2 |
| HIGH | 3 |

The road score is calculated using:

`Road Score = Distance × Risk Weight`

The A* algorithm uses these scores when evaluating possible routes. Inaccessible roads are excluded from route exploration.

---

## 7. Overall Complexity Summary

| Category | Algorithm / Data Structure | Average Time Complexity |
|---|---|---|
| Sorting | Bubble Sort | O(n²) |
| Sorting | Selection Sort | O(n²) |
| Sorting | Insertion Sort | O(n²) |
| Sorting | Merge Sort | O(n log n) |
| Sorting | Quick Sort | O(n log n) |
| Searching | Sequential Search | O(n) |
| Searching | Binary Search | O(log n) |
| Data Structure | Custom Stack Push/Pop | O(1) |
| Data Structure | Custom Queue Enqueue/Dequeue | O(1) |
| Data Structure | Custom Linked List Add | O(1) |
| Data Structure | Custom Heap Insert/Extract | O(log n) |
| Data Structure | Binary Search Tree Search | O(log n) average |
| Graph | BFS / DFS | O(V + VE) implementation-specific |
| Routing | A* Search | Graph-dependent |

---

## 8. Conclusion

The Disaster Evacuation and Shelter Coordination System combines sorting algorithms, searching algorithms, custom data structures, graph traversal, and heuristic search to support evacuation-related operations.

The sorting algorithms provide different performance characteristics depending on the number and arrangement of records. Merge Sort and average-case Quick Sort offer better asymptotic performance for larger datasets, while Bubble Sort, Selection Sort, and Insertion Sort provide simpler approaches with quadratic worst-case complexity.

The custom stack, queue, linked list, and heap provide efficient operations for managing different types of records. The Binary Search Tree supports household ID management, although its performance depends on the shape of the tree.

Finally, the graph and A* implementations support route exploration and recommendation while considering road accessibility and risk levels.

These complexity results describe the current Java implementation. Actual execution performance is evaluated separately in the project's Benchmark Report.
