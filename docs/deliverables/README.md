
# Disaster Evacuation and Shelter Coordination System

A Java console application for managing household records, evacuation requests, shelters, shelter intake, movement history, and evacuation route recommendations.

## Requirements

- Java JDK 11 or later
- Terminal or Command Prompt
- GitHub repository cloned or opened in Codespaces

## Project Structure

```text
Team-3-main/
├── docs/
│   └── sample-data/
│       ├── sample_households_SIMULATED.csv
│       ├── sample_shelters_SIMULATED.csv
│       ├── sample_evacuation_requests_SIMULATED.csv
│       ├── sample_road_graph_SIMULATED.csv
│       ├── official_affected_population_by_barangay.csv
│       ├── official_citywide_disaster_summary.csv
│       ├── official_flood_incident_locations.csv
│       └── official_road_status.csv
├── src/
│   ├── algorithms/
│   ├── classes/
│   ├── data/
│   ├── datastructures/
│   ├── enums/
│   ├── services/
│   ├── tests/
│   ├── ui/
│   └── Main.java
├── .gitignore
└── README.md
```

## How to Run the Application

### 1. Open the Project

Open the project folder in VS Code, GitHub Codespaces, or your preferred terminal.

Make sure the terminal is currently in the project root directory.

### 2. Check Java Installation

```bash
java -version
javac -version
```

### 3. Compile the Project

**Windows Command Prompt:**

```cmd
if exist out rmdir /s /q out
mkdir out
(for /r src %f in (*.java) do @echo %f) > sources.txt
javac -d out @sources.txt
del sources.txt
```

If you put these commands in a `.bat` file, use `%%f` instead of `%f`.

**Linux, macOS, Git Bash, or Codespaces:**

```bash
rm -rf out
mkdir out
find src -name "*.java" -print0 | xargs -0 javac -d out
```

### 4. Run the Application

```bash
java -cp out Main
```

**Important:** Always run the application from the project root directory because the program uses relative paths to access CSV files inside `docs/sample-data/`.

## Main Menu

| Option | Module | Description |
|---|---|---|
| 01 | Household Management | Add, view, search, update, and remove household records. |
| 02 | Evacuation Requests | Create and process evacuation requests using priority queues. |
| 03 | Shelter Management | Manage shelters, assignments, and shelter intake. |
| 04 | Movement History | Record, view, search, and remove household movement records. |
| 05 | Evacuation Route Recommendation | Recommend routes to the nearest shelter or a selected destination. |
| 06 | Sorting Algorithm Comparison | Compare the performance of five sorting algorithms. |
| 00 | Exit | Close the application. |

## Implemented Data Structures

| Data Structure | Implementation | Application |
|---|---|---|
| Array | Java Array | Sorting and searching operations |
| ArrayList | Java ArrayList | Managing dynamic records and graph data |
| Stack | Custom Stack | Shelter assignment history and reversing the latest assignment |
| Queue | Custom Queue | Shelter intake using FIFO |
| Max Heap | Custom Max Heap | Ranking waiting households by priority |
| Linked List | Custom Linked List | Managing movement history |
| Binary Search Tree | Custom BST | Household ID management |
| Priority Queue | Java PriorityQueue with Comparator | Evacuation request prioritization |

### Shelter Intake Priority Ranking

The Shelter Intake Queue includes:

```text
[05] View Households by Priority (Max Heap)
```

The Custom Max Heap ranks waiting households according to their number of vulnerable members.

- Higher vulnerable-member counts receive higher priority.
- Equal priority scores are ordered alphabetically by Household ID.
- The feature displays a ranking without changing the original FIFO queue.
- Processing households still follows FIFO order.

The priority rule is a simplified demonstration and is not a complete real-world emergency assessment.

## Implemented Algorithms

### Sorting Algorithms

- Bubble Sort
- Selection Sort
- Insertion Sort
- Merge Sort
- Quick Sort

### Searching Algorithms

- Sequential Search
- Iterative Binary Search
- Recursive Binary Search

Binary Search operations use sorted data.

### Graph Algorithms

- Breadth-First Search (BFS)
- Depth-First Search (DFS)
- A* Search

The route recommendation module represents locations as graph vertices and roads as edges. It considers road distance and risk levels when recommending routes and excludes inaccessible roads.

## Sample Data

The application uses simulated CSV files for demonstration:

- `sample_households_SIMULATED.csv`
- `sample_shelters_SIMULATED.csv`
- `sample_evacuation_requests_SIMULATED.csv`
- `sample_road_graph_SIMULATED.csv`

The `official_*.csv` files are included as reference datasets. The current application startup code does not load those official files into the running modules.

**Note:** The sample records and road network are simulated. The application is an academic demonstration project, not a live emergency-response or navigation system.

## Notes

- Maintain the existing Java package structure.
- Keep CSV files inside `docs/sample-data/`.
- Run the application from the project root directory.
- Compile the project after making code changes.
- Run the relevant test classes before submitting changes.
- Use pull requests when merging contributions into the main branch.
