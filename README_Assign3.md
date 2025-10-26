# 📘 Assignment 3 – Minimum Spanning Tree (MST) Algorithms: Prim & Kruskal

## 🧩 Overview
This project implements and compares two classic algorithms for finding the **Minimum Spanning Tree (MST)** in a weighted, undirected graph:
- **Kruskal’s Algorithm** (edge-based, using Union-Find)
- **Prim’s Algorithm** (vertex-based, using a Min-Heap / Priority Queue)

The implementation counts:
- Execution time (in milliseconds)
- Operation counts (comparisons, finds, unions, heap updates)
- MST cost and edges  
Results are exported to `output.json` in the required format.

---

## ⚙️ Project Structure

```
assign3/
├─ src/
│   ├─ algorithms/
│   │   ├─ Kruskal.java
│   │   └─ Prim.java
│   ├─ model/
│   │   ├─ Graph.java
│   │   └─ Edge.java
│   ├─ utils/
│   │   └─ UnionFind.java
│   └─ Main.java
│
├─ data/
│   ├─ input.json
│   ├─ dataset_small.json
│   ├─ dataset_medium.json
│   ├─ dataset_large.json
│   └─ output.json
│
├─ tests/
│   └─ MSTTest.java
│
├─ Assignment3_Report.docx
├─ pom.xml
└─ README.md
```

---

## 🚀 How to Run the Project

### Option 1 – Run in IntelliJ IDEA
1. Open the project folder in IntelliJ IDEA.
2. Make sure Maven dependencies are loaded.
3. Run the file:  
   ```
   src/main/java/Main.java
   ```
4. Results will appear in the console and be saved in `data/output.json`.

---

### Option 2 – Run from Terminal (Maven)

Compile the project:
```bash
mvn clean package
```

Run the program:
```bash
java -jar target/assign3-1.0-SNAPSHOT.jar
```

---

### Option 3 – Run Directly (without JAR)

If you just want to run the main class:
```bash
mvn compile exec:java -Dexec.mainClass="Main"
```

---

## 🧠 How to Run Tests

Run JUnit tests:
```bash
mvn test
```

In IntelliJ IDEA:
- Right-click on `tests/MSTTest.java`
- Choose **Run 'MSTTest'**

---

## 🧾 Input JSON Format

All graphs are stored in JSON files (e.g., `data/input.json`, `data/dataset_small.json`).  
Each file contains an array of graphs with this format:

```json
{
  "graphs": [
    {
      "id": 1,
      "nodes": ["A", "B", "C", "D"],
      "edges": [
        {"from": "A", "to": "B", "weight": 1},
        {"from": "B", "to": "C", "weight": 2},
        {"from": "C", "to": "D", "weight": 3},
        {"from": "A", "to": "C", "weight": 4}
      ]
    }
  ]
}
```

**Explanation:**
- `id` — unique identifier for each graph  
- `nodes` — list of vertex labels  
- `edges` — list of edges with fields:
  - `from` – starting vertex  
  - `to` – ending vertex  
  - `weight` – edge cost (integer or float)

---

## 📤 Output JSON Format

After running, the program creates an `output.json` file like this:

```json
{
  "results": [
    {
      "graph_id": 1,
      "input_stats": {"vertices": 4, "edges": 5},
      "prim": {
        "mst_edges": [["A", "B", 1], ["B", "C", 2], ["C", "D", 3]],
        "total_cost": 6,
        "operations_count": 132,
        "execution_time_ms": 0.28
      },
      "kruskal": {
        "mst_edges": [["A", "B", 1], ["B", "C", 2], ["C", "D", 3]],
        "total_cost": 6,
        "operations_count": 156,
        "execution_time_ms": 0.35
      }
    }
  ]
}
```

---

## 📊 Metrics Recorded

| Metric | Description |
|:--------|:-------------|
| `total_cost` | Sum of MST edge weights |
| `operations_count` | Total logical operations (comparisons, unions, heap ops) |
| `execution_time_ms` | Algorithm runtime in milliseconds |
| `mst_edges` | List of edges included in MST |

---

## 📈 Performance Notes
- **Prim’s algorithm** performs better on dense graphs due to efficient heap operations.  
- **Kruskal’s algorithm** is simpler and works well on sparse graphs due to fewer edge checks.  
- Both algorithms always produce identical MST total cost.

---

## 🧩 References
- *Introduction to Algorithms* – Cormen, Leiserson, Rivest, Stein (CLRS)  
- *GeeksForGeeks:* [Difference between Prim’s and Kruskal’s Algorithm](https://www.geeksforgeeks.org/difference-between-prims-and-kruskals-algorithm/)
- Project repository: [https://github.com/yourusername/assign3](https://github.com/yourusername/assign3)
