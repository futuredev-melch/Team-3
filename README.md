Kaye Hazeneth Book
- Represent roads, evacuation points, and shelters as a graph; implement BFS and DFS.

Charlie Steven Tapayan
- Use a heuristic route recommendation based on documented distance or risk values.
- Use a priority queue for urgent requests, a queue for shelter intake, and a stack for reversing the latest assignment.

Melch De La Cerna
- Use a custom linked list for household movement history and a BST for household IDs.
- Implement all required sorting and searching algorithms for requests and shelter records.

Data Structures
- Arrays and ArrayList
- Custom Linked List
- Custom Stack
- Custom Queue
- Custom Heap
- Custom Binary Search Tree
- Java PriorityQueue with a Comparator 
- Graph

Algorithms
- Bubble
- Selection 
- Insertion
- Merge 
- Quick Sort
- Sequential Search
- Iterative Binary Search
- Recursive Binary Search

## Graph (Roads, Evacuation Points, and Shelters)

The road network is stored as a graph using an adjacency list.

- Each location (barangay, intersection, evacuation point, or shelter) is a node.
- Each road is an edge. Roads are two-way, and blocked roads are skipped.
- `EvacuationGraph` keeps a list of locations. Each location has its own list of roads.

Algorithms:
- BFS: visits the nearest locations first (fewest roads), using a queue.
- DFS: follows one path as far as possible before going back, using recursion.

Complexity: both BFS and DFS take O(V + E) time and O(V) auxiliary space,
where V is the number of locations and E is the number of roads.

