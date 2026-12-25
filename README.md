# Employee-Graph-Management-CLI
Implemented linked-list queues for employee records and Bellman-Ford shortest-path routing on an adjacency-matrix graph, with input validation.
# Employee Management & Shortest Path System

A console-based Java application developed as a Data Structures project (`finalDs`). It combines custom data structure implementations—specifically a Linked List-based Queue for managing employee records and a Graph using an Adjacency Matrix—with the **Bellman-Ford algorithm** to calculate the shortest path between nodes.

## Features

- **Employee Management (`EmployeeQueue`)**:
  - **Add Employee (`enqueue`)**: Adds a new employee (Name, ID, and Salary) to the queue. Includes validation to ensure salaries are non-negative.
  - **Delete Employee (`dequeue`)**: Removes an employee from the queue with proper handling for empty or single-element lists.
- **Shortest Path Calculation (`BellmanFord` & `Graph`)**:
  - Implements a directed, weighted graph using an adjacency matrix (`Graph.java`).
  - Uses the **Bellman-Ford algorithm** (with early-exit optimization when no distance updates occur) to compute and display the shortest path and total distance cost from a starting node to a target node.
  - Includes a pre-configured 4-vertex graph in `Main.java` to demonstrate shortest path calculation from node `1` (index `0`) to node `4` (index `3`).
- **Interactive CLI (`Main.java`)**:
  - Menu-driven console interface with input validation and error handling for invalid numeric entries.

## Project Structure

- `Main.java` — Entry point containing the interactive menu loop and graph initialization.
- `Employee.java` — Data model representing an employee (`name`, `id`, `salary`).
- `Node.java` — Node structure holding an `Employee` object along with `next` and `prev` pointers.
- `EmployeeQueue.java` — Custom queue implementation managing `Employee` nodes (`enqueue` and `dequeue`).
- `Graph.java` — Graph representation using a 2D adjacency matrix with `addEdge` functionality.
- `BellmanFord.java` — Implementation of the Bellman-Ford algorithm and recursive path printing (`printWay`).

## How to Run

1. Make sure all `.java` files are inside a directory named `finalDs` (matching `package finalDs;`).
2. Compile the source files from the parent directory:
   ```bash
   javac finalDs/*.java
