# Test Evidence Report

## 1. Testing Summary

The Disaster Evacuation and Shelter Coordination System was tested to verify the correctness and reliability of its data structures, sorting algorithms, searching algorithms, graph operations, and route recommendation features.

| Testing Result | Count |
|---|---:|
| Test Classes Executed | 14 |
| Checks Passed | 403 |
| Checks Failed | 0 |

## 2. Test Results

The following test classes were executed:

| Test Class | Checks Passed |
|---|---:|
| CustomStackTest | 24 |
| CustomHeapTest | 8 |
| CustomQueueTest | 28 |
| SelectionSortTest | 18 |
| InsertionSortTest | 20 |
| CustomLinkedListTest | 32 |
| SequentialSearchTest | 18 |
| EvacuationGraphTest | 35 |
| BinarySearchTest | 54 |
| MergeSortTest | 20 |
| QuickSortTest | 17 |
| BubbleSortTest | 19 |
| BinarySearchTreeTest | 80 |
| RouteRecommenderTest | 30 |
| **Total** | **403** |

All 14 test classes completed successfully, with no failed checks in the recorded test run.

## 3. Testing Coverage

The tests covered the following components:

- **Data Structures:** Custom Stack, Queue, Linked List, Heap, and Binary Search Tree.
- **Sorting Algorithms:** Bubble Sort, Selection Sort, Insertion Sort, Merge Sort, and Quick Sort.
- **Searching Algorithms:** Sequential Search and Binary Search.
- **Graph Operations:** Graph loading and graph traversal.
- **Route Recommendation:** A* route recommendation and route-related conditions.

## 4. Testing Conditions

The test cases included checks for:

- Normal operations and expected results.
- Empty data structures and collections.
- Duplicate and missing values.
- Boundary conditions.
- Invalid inputs and unsupported operations.
- Sorting and searching correctness.
- Graph connectivity and inaccessible roads.
- Route availability and destination validation.

## 5. Compilation and Execution

The project was compiled using:

## 6. Screenshots
<img width="2048" height="1287" alt="c04a1f18-0020-47a2-933d-7b54041cd111" src="https://github.com/user-attachments/assets/733bea29-68b4-4cfb-b38d-ecc8320a545e" />![Uploading customqueue.jpg…]()
<img width="2048" height="1289" alt="insertionsort1" src="https://github.com/user-attachments/assets/2f46e552-4eb1-458f-9919-b7d90874abc1" />
<img width="2048" height="1289" alt="insertionsort" src="https://github.com/user-attachments/assets/71848f70-af65-4d85-b37e-8ed4bf52df16" />
<img width="2048" height="1285" alt="mergesort" src="https://github.com/user-attachments/assets/186aa948-28cf-43dd-b6da-8d778bbc05bd" />
<img width="2048" height="1285" alt="quicksorttest" src="https://github.com/user-attachments/assets/caf195ab-a3d7-40ce-a6ce-9b4687194468" />
<img width="2048" height="1289" alt="selectionsorttest1" src="https://github.com/user-attachments/assets/e49e2d98-23bf-4bcb-82f5-856d85143d89" />
<img width="2048" height="1289" alt="selectionsorttest" src="https://github.com/user-attachments/assets/aff97955-279c-4252-8483-7737b117d9eb" />

```bash
rm -rf out && mkdir out
find src -name "*.java" -print0 | xargs -0 javac -d out



