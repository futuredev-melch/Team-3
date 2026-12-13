
# Benchmark Report
## Disaster Evacuation and Shelter Coordination System

### 1. Benchmark Configuration

| Configuration | Details |
|---|---|
| Programming Language | Java |
| Runtime | OpenJDK 21.0.12.1 |
| Environment | Linux |
| Input Type | Randomly generated integers |
| Input Sizes | 500, 2,000, 6,000 |
| Warm-up Runs | 3 |
| Measured Runs | 7 |
| Reported Result | Median execution time |

Array copying and correctness checking were excluded from the measured execution time. All algorithms received the same input data for each test size.

### 2. Benchmark Results

**Execution Time (milliseconds)**

| Sorting Algorithm | 500 Elements | 2,000 Elements | 6,000 Elements |
|---|---:|---:|---:|
| Bubble Sort | 0.288062 | 1.753825 | 11.959124 |
| Selection Sort | 0.554983 | 0.862195 | 8.180017 |
| Insertion Sort | 0.226741 | 0.230406 | 1.866264 |
| Merge Sort | 0.076294 | 0.385108 | 1.249967 |
| Quick Sort | 0.032639 | 0.132529 | 0.629064 |

### 3. Performance Analysis

- **Quick Sort:** Fastest measured algorithm across all three input sizes.
- **Merge Sort:** Consistently efficient, with good performance as input size increased.
- **Insertion Sort:** Performed competitively on the tested random datasets.
- **Selection Sort:** Execution time increased with larger input sizes.
- **Bubble Sort:** Recorded the longest execution time for 6,000 elements.

### 4. Conclusion

Quick Sort achieved the lowest execution time in the benchmark, followed by Merge Sort. Bubble Sort recorded the highest execution time for the largest dataset.

The results demonstrate the performance differences between the implemented sorting algorithms as the input size increases. Quick Sort and Merge Sort showed better measured scalability in this particular benchmark.

### 5. Limitations

- Results are specific to the tested Linux environment and Java runtime.
- Only randomly generated integer arrays were evaluated.
- Only three input sizes were tested.
- Results may vary depending on hardware, JVM optimization, and system conditions.
- The benchmark measured integer-array implementations, not record-based sorting methods.
