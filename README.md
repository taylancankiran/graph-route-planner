# Graph Route Planner

A console-based Java application for finding and exploring routes in a weighted, undirected graph.

## Features

- Find the shortest route using Dijkstra's algorithm.
- List all simple paths between two locations using DFS.
- Traverse the graph using BFS.
- Create custom locations and routes through console input.
- Display the shortest path and total distance.

## Technologies

- Java
- Object-Oriented Programming (OOP)
- Graph Data Structures
- PriorityQueue
- HashMap and HashSet
- ArrayList and LinkedList

## Project Structure

```text
src/
├── Main.java
├── Graph.java
├── Node.java
└── Edge.java
```

## How to Run

Make sure the Java Development Kit (JDK) is installed.

Compile and run from the project directory:

```bash
javac -d out src/*.java
java -cp out Main
```

## Algorithms

| Algorithm | Purpose |
|-----------|---------|
| Dijkstra | Finding the shortest path |
| DFS | Finding all simple paths |
| BFS | Graph traversal |

## Limitations

- Route distances must be non-negative.
- Location names should not contain spaces.
- Input validation can be improved.

## About

This project was developed as a university assignment to
practice graph algorithms and data structures in Java.

## Author

Taylan Can Kıran
