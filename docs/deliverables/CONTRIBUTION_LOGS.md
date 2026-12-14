# Team 03 Contribution Logs

Project: Disaster Evacuation and Shelter Coordination System
Repository: `futuredev-melch/Team-3`
Compiled from: the Git history of every branch (commits, authors, dates, files), as of 2026-12-14 (main at commit `703652d`)

**How to read this.** Commit numbers, dates, messages and files come straight from Git, so they are exact.
"Merged by" is the author of the merge commit, which GitHub sets to the person who clicked Merge.
Formal review approvals live on each pull request page and were not available when this was compiled,
so they are marked **confirm on GitHub**. Each member should read their own section and correct anything
that is wrong or missing before submission.

## Team overview

| Member | GitHub account | Branch | Non-merge commits | Pull requests |
|---|---|---|---|---|
| Book, Kaye Hazeneth G. | `azzy05-dev` | `book` (also `docs/class-diagram`) | 14 | #26, #29, #30, #32, #33 |
| De La Cerna, Melch Michael | `futuredev-melch` | `de-la-cerna` | 41 | #1, #22, #27, #28 |
| Tapayan, Charlie Steven | `charlietapayan-06` | `tapayan`, `charlietapayan-06-patch-1` | 5 | #23, #24, #25 |

---

## 1. Book, Kaye Hazeneth G.

**Branch:** `book`. **Role:** road graph, BFS, DFS, heuristic route recommendation.
**Issues:** #3 graph (closed), #4 BFS and DFS (closed), #5 route recommendation. Shared tasks: #20 class diagram, #21 contribution log.

### Commits (14)

| # | Commit | Date | Message |
|---|---|---|---|
| 1 | `0d0fc39` | 2026-12-09 | Add .gitignore to exclude specific files and directories |
| 2 | `f3c56a8` | 2026-12-11 | Add evacuation graph with locations and roads |
| 3 | `f7ba065` | 2026-12-12 | dd graph section to README |
| 4 | `33a76a6` | 2026-12-12 | Add BFS and DFS to evacuation graph |
| 5 | `17f77ef` | 2026-12-12 | Load graph from CSV files |
| 6 | `9afc0c4` | 2026-12-12 | Add graph section to README |
| 7 | `76b9242` | 2026-12-12 | Add tests for graph, BFS, DFS and CSV loading |
| 8 | `0e792e9` | 2026-12-13 | Add graph map visualization |
| 9 | `0056fd6` | 2026-12-13 | Add graph retrieval methods and more tests |
| 10 | `19f3670` | 2026-12-13 | #5 issue ni |
| 11 | `8ba0bd1` | 2026-12-13 | Add route recommender for issue #5 |
| 12 | `8669679` | 2026-12-13 | Implement A* route recommendation with distance and risk heuristic |
| 13 | `e9b331b` | 2026-12-13 | Add full class diagram |
| 14 | `fc3a979` | 2026-12-14 | Replace class diagram with updated version |

### Pull requests

| PR | Branch | Merged by | Review |
|---|---|---|---|
| #26 Add evacuation graph with BFS, DFS, CSV loader and tests | `book` | Melch De La Cerna | Another member merged it. Confirm approval on GitHub |
| #29 Graph: add retrieval methods, map visualization and more tests | `book` | Melch De La Cerna | Another member merged it. Confirm approval on GitHub |
| #30 | `book` | Melch De La Cerna | Another member merged it. Confirm approval on GitHub |
| #32 | `book` | Melch De La Cerna | Another member merged it. Confirm approval on GitHub |
| #33 | `book` | Kaye (own account) | Merged by the author. **Ask Melch to confirm and record his review on the PR page** |

### Modules completed

| Module | File | What it does |
|---|---|---|
| Graph | `src/algorithms/EvacuationGraph.java` | Adjacency list of locations and two-way roads, BFS, DFS, retrieval methods, map printing |
| CSV loader | `src/algorithms/GraphLoader.java` | Loads roads and shelters from the sample CSV files, skips bad rows with a message |
| Route recommender | `src/algorithms/RouteRecommender.java` | Recommends a route to a shelter using the A* search algorithm (f = g + h) and a `PriorityQueue` with a `Comparator` |
| Documentation | README graph section, graph map diagram | Explains the graph |
| Class diagram (issue #20) | `docs/diagrams/Team3-Class-Diagram.pdf`, on branch `docs/class-diagram` (commits `e9b331b`, `fc3a979`) | Kaye made the system and class diagram covering all classes in `src`, then replaced it with an updated version |
| Contribution log (issue #21) | This document | Kaye compiled the contribution log for all three members from the Git history and kept it up to date with the latest changes on `main` |

### Tests written

| Test file | Checks | Result on `main` |
|---|---|---|
| `src/tests/EvacuationGraphTest.java` | 35 | 35 passed, 0 failed |
| `src/tests/RouteRecommenderTest.java` | 30 | 30 passed, 0 failed |

Cases covered: BFS and DFS order, blocked roads, cycles, single location, disconnected location, empty graph,
unknown and null input, duplicate location and road, CSV rows with errors, missing file, route scoring,
detours around blocked roads, no reachable shelter.

### Bugs fixed

1. The same road ID could be added twice. Added a duplicate check in `addRoad` and a test.
2. The graph code did not match the team's updated `Road` class (risk levels and `isAccessible()`). Updated BFS, DFS and the loader.
3. VS Code reported 30 false errors ("cannot find LocationType"). Fixed by cleaning the Java language server workspace.
4. A README merge conflict after updating `book` from `main`. Resolved by keeping the leader's section and adding the graph section back.

### Notes

- Benchmark and Big-O: Melch wrote the team reports (`docs/deliverables/COMPLEXITY_REPORT.md`, `BENCHMARK_REPORT.md`). Kaye's part of the analysis is the graph section: BFS and DFS are O(V + E) in theory, but because the location lookup is linear the code is O(V + VE), which is what the complexity report states. A `HashMap` index would bring it to O(V + E) (measured earlier: BFS at 8,000 locations 318 ms before, about 1 ms after). This improvement is optional and not in the repository.
- The class diagram file is on `docs/class-diagram`; its path is `docs/diagrams/Team3-Class-Diagram.pdf`. A pull request to `main` is still needed.

---

## 2. De La Cerna, Melch Michael

**Branch:** `de-la-cerna`. **Role:** team leader, repository owner. Assigned: custom linked list, BST, sorting and searching.
**Issues:** #2 project structure and data models (closed), #8 custom stack (closed), #9 and the sorting and searching issues, plus shared tasks.

### Commits (41)

| # | Commit | Date | Message |
|---|---|---|---|
| 1 | `401fdb9` | 2026-12-06 | Initial commit |
| 2 | `33b1d9d` | 2026-12-09 | Update README.md |
| 3 | `aeb7633` | 2026-12-09 | Update README.md |
| 4 | `7291f96` | 2026-12-09 | Create docs |
| 5 | `59d0c79` | 2026-12-11 | Delete docs |
| 6 | `e1e4e28` | 2026-12-11 | Create README.md |
| 7 | `412dd93` | 2026-12-11 | Add files via upload |
| 8 | `7e0b41f` | 2026-12-11 | Create models |
| 9 | `2016cd1` | 2026-12-11 | Delete docs/models |
| 10 | `bd8c5d6` | 2026-12-11 | Create models |
| 11 | `af63cab` | 2026-12-11 | Create enums |
| 12 | `61aae60` | 2026-12-11 | Create DisasterType.java |
| 13 | `18b0328` | 2026-12-11 | Delete src/enums |
| 14 | `f2eebd6` | 2026-12-11 | Delete src/models |
| 15 | `424827c` | 2026-12-11 | Rename src/DisasterType.java to src/enums/DisasterType.java |
| 16 | `55cc633` | 2026-12-11 | Create UrgencyLevel.java |
| 17 | `4d0d712` | 2026-12-11 | Create RequestStatus.java |
| 18 | `90b945a` | 2026-12-11 | Create LocationType.java |
| 19 | `90bf119` | 2026-12-11 | Create Household.java |
| 20 | `68e5b38` | 2026-12-11 | Add EvacuationRequest class with validation |
| 21 | `fd6b4ee` | 2026-12-11 | Add Shelter class with capacity management |
| 22 | `fd65d47` | 2026-12-11 | Add Location class for graph representation |
| 23 | `b6d4d3e` | 2026-12-11 | Add Road class with distance and risk attributes |
| 24 | `bffa2e8` | 2026-12-11 | Add MovementRecord class for household movement history |
| 25 | `b7ca5bb` | 2026-12-11 | Add ShelterAssignment class for shelter allocation |
| 26 | `9a8e37e` | 2026-12-12 | Update README.md |
| 27 | `d6c85ce` | 2026-12-12 | Update and rename README.md to tasks-designation.md |
| 28 | `64966ed` | 2026-12-11 | Align Household class with simulated CSV dataset |
| 29 | `04e8940` | 2026-12-12 | Update evacuation request and console output |
| 30 | `d9cfd48` | 2026-12-12 | Remove unapproved Classes directory |
| 31 | `19eed89` | 2026-12-12 | Update domain classes and graph implementation |
| 32 | `e9068c4` | 2026-12-12 | Implement household management, BST, and movement history |
| 33 | `83876c5` | 2026-12-13 | Update shelter management and data structures |
| 34 | `465daa1` | 2026-12-13 | Add sequential and binary search algorithms and tests |
| 35 | `5788c8f` | 2026-12-13 | Update project from Codespaces |
| 36 | `d15d44c` | 2026-12-13 | Updated several files |
| 37 | `4f684cb` | 2026-12-13 | Complete disaster evacuation system features and route recommendation |
| 38 | `723a741` | 2026-12-13 | Sorting updates |
| 39 | `51871f2` | 2026-12-13 | Data structures and algorithms completed |
| 40 | `bea2566` | 2026-12-14 | Create COMPLEXITY_REPORT.md |
| 41 | `703652d` | 2026-12-14 | Create BENCHMARK_REPORT.md |

### Pull requests

| PR | Branch | Merged by | Review |
|---|---|---|---|
| #1 | `de-la-cerna` | Kaye's account | Another member merged it. Confirm approval on GitHub |
| #22 | `main` | Melch | Confirm on GitHub |
| #27 remove-unapproved-classes | `remove-unapproved-classes` | Melch | Merged by the author. Confirm a review on GitHub |
| #28 | `de-la-cerna` | Melch | Merged by the author. Confirm a review on GitHub |

Melch also merged Kaye's PRs #26, #29, #30 and #32 (see Kaye's table).

### Modules completed

| Area | Files |
|---|---|
| Project setup | Repository, README, `tasks-designation.md`, sample data in `docs/sample-data`, `.gitignore` |
| Domain classes and enums | `Household`, `EvacuationRequest`, `Shelter`, `ShelterAssignment`, `MovementRecord`, `Location`, `Road`, `DisasterType`, `LocationType`, `RequestStatus`, `UrgencyLevel` |
| Custom data structures | `CustomLinkedList`, `CustomStack`, `CustomQueue`, `CustomHeap`, `BinarySearchTree` |
| Sorting and searching | `BubbleSort`, `SelectionSort`, `InsertionSort`, `MergeSort`, `QuickSort`, `SequentialSearch`, `BinarySearch` |
| Services | `HouseholdService`, `EvacuationRequestService`, `ShelterService`, `ShelterAssignmentService`, `ShelterIntakeService`, `MovementHistoryService`, `SampleDataLoader` |
| Menus | `MainMenu`, `HouseholdMenu`, `HouseholdIDMenu`, `EvacuationRequestMenu`, `ShelterMenu`, `ShelterIntakeMenu`, `ShelterManagementMenu`, `MovementHistoryMenu`, `RouteRecommendationMenu`, `SortingComparisonMenu` |

### Tests written

| Test file | Result on `main` |
|---|---|
| `src/tests/BinarySearchTest.java` | 54 checks, 0 failed |
| `src/tests/BinarySearchTreeTest.java` | 80 checks, 0 failed |
| `src/tests/BubbleSortTest.java` | 19 checks, 0 failed |
| `src/tests/CustomHeapTest.java` | 8 passed |
| `src/tests/CustomLinkedListTest.java` | 32 checks, 0 failed |
| `src/tests/CustomQueueTest.java` | All tests passed |
| `src/datastructures/CustomStackTest.java` | 24 checks, 0 failed |
| `src/tests/InsertionSortTest.java` | 20 checks, 0 failed |
| `src/tests/MergeSortTest.java` | 20 checks, 0 failed |
| `src/tests/QuickSortTest.java` | 17 checks, 0 failed |
| `src/tests/SelectionSortTest.java` | 18 checks, 0 failed |
| `src/tests/SequentialSearchTest.java` | 18 checks, 0 failed |

### Reports written

| File | Contents |
|---|---|
| `docs/deliverables/COMPLEXITY_REPORT.md` | Time and auxiliary space for the five sorts, three searches, custom structures, graph, BFS, DFS and the A* recommender |
| `docs/deliverables/BENCHMARK_REPORT.md` | Median time of the five sorts at 500, 2,000 and 6,000 elements (3 warm-up runs, 7 measured) |

### Bugs fixed

1. Removed the duplicate `Classes` folder and the files whose `package` did not match their folder (commit `d9cfd48`).
2. Aligned the `Household` class with the simulated CSV dataset (commit `64966ed`).
3. [Melch to add any other fixes]

---

## 3. Tapayan, Charlie Steven

**Branches:** `tapayan` and `charlietapayan-06-patch-1`. **Assigned:** priority queue for urgent requests, queue for shelter intake,
stack for reversing the latest assignment, heuristic route recommendation. GitHub issues #6 and #7 were assigned to Charlie; #5 was later reassigned to Kaye.

### Commits (5)

| # | Commit | Date | Message |
|---|---|---|---|
| 1 | `8afae89` | 2026-12-12 | Add files via upload |
| 2 | `34e69f0` | 2026-12-12 | Create DataStructures |
| 3 | `8a0fc61` | 2026-12-12 | Add files via upload |
| 4 | `bb0d331` | 2026-12-12 | Revert "Tapayan" |
| 5 | `64c87a9` | 2026-12-12 | Add files via upload |

### Pull requests

| PR | Branch | Merged by | Review |
|---|---|---|---|
| #23 | `tapayan` | Charlie (own account) | Merged by the author. Confirm a review on GitHub |
| #24 (revert of #23) | `revert-23-tapayan` | Charlie (own account) | Merged by the author. Confirm a review on GitHub |
| #25 | `charlietapayan-06-patch-1` | Charlie (own account) | Merged by the author. Confirm a review on GitHub |

### What is in the repository from these commits

All five commits are web uploads (`CustomStructures.java`, `Main.java`, `Models.java`, `RouteRecommendationTest.java`,
a `DataStructures` file). They were placed in a `src/Classes` folder with `package evacuation;`, which did not match the folder, so the build
failed. They were removed in Melch's commit `d9cfd48`, and **no file written by Charlie remains on `main`**.
The custom stack, queue and heap on `main` were committed by Melch, and the route recommender by Kaye.

### To be completed by Charlie

- Which modules he completed and where they are in the repository.
- Tests he wrote and their results.
- Bugs he fixed.
- A branch with at least five meaningful commits and a pull request reviewed by another member, if he has not done so yet.

---

## 4. Requirements check

| Requirement | Kaye | Melch | Charlie |
|---|---|---|---|
| Own GitHub account | Yes | Yes | Yes |
| Own feature branch | Yes (`book`) | Yes (`de-la-cerna`) | Needs attention: `tapayan` now points to Melch's commit |
| At least 5 meaningful commits | 14 | 41 | 5, all web uploads of files later removed |
| At least 1 PR reviewed by another member before merging | #26, #29, #30, #32 merged by Melch. Confirm #33 | #1 merged by Kaye. #27 and #28 merged by Melch himself | #23, #24, #25 merged by Charlie himself |
| Contribution log | This document | This document | Needs his input |

Project-wide status (checked on `main` at `703652d`: everything compiles and every test file above passes):

- **Tests (issue #14):** done for every structure and algorithm: graph, route recommender, linked list, stack, queue, heap, BST, the five sorts, sequential search and binary search.
- **Big-O report (issue #19):** done in `docs/deliverables/COMPLEXITY_REPORT.md`.
- **Benchmark (issue #19):** `BENCHMARK_REPORT.md` covers the five sorts at three input sizes. The benchmark program itself is not in the repository, and the searches and graph algorithms were not benchmarked. The requirement asks for benchmarks on at least three input sizes, so check with Melch whether this is enough.
- **Class diagram:** on branch `docs/class-diagram` (`docs/diagrams/Team3-Class-Diagram.pdf`), not yet merged into `main`.
- **Pull request review:** formal approvals are shown on each pull request page. #26, #29, #30 and #32 were merged by a different person than the author. #33 and the PRs by Melch and Charlie were merged by their own authors, so each needs a reviewer's approval recorded or a review comment from another member.
