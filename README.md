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

