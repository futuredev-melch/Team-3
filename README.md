## Data Storage Strategy

### Arrays

Arrays will be used for:
- Fixed-size data collections.
- Sorting algorithm benchmark datasets.
- Temporary copies of records for algorithm comparisons.

### ArrayList

ArrayList will be used for:
- Household records.
- Evacuation requests.
- Shelter records.
- Location records.
- Road records.

ArrayList is appropriate for these records because the system
needs to support adding, retrieving, and removing records
dynamically.

### Custom Data Structures

The system will also implement the required custom structures:

- Custom Linked List: Household movement history.
- Custom Stack: Reversing the latest shelter assignment.
- Custom Queue: Shelter intake processing.
- Custom Heap: Priority-based processing.
- Binary Search Tree: Household ID indexing.

Java PriorityQueue will also be used for urgent evacuation
requests with a Comparator.

## Graph (Roads, Evacuation Points, and Shelters)

The road network is stored as a graph using an adjacency list.

- Each location (barangay, intersection, evacuation point, or shelter) is a node.
- Each road is an edge. Roads are two-way, and blocked roads are skipped.
- `EvacuationGraph` keeps a list of locations. Each location has its own list of roads.
- `GraphLoader` reads the road and shelter CSV files and builds the graph.

Algorithms:
- BFS: visits the nearest locations first (fewest roads), using a queue.
- DFS: follows one path as far as possible before going back, using recursion.

Complexity: both BFS and DFS take O(V + E) time and O(V) auxiliary space,
where V is the number of locations and E is the number of roads.