# 📘 CO CASE STUDIES – FLIPKART BACKEND SYSTEM

## 🎓 Overview
This repository contains three Computer Organization (CO) case studies based on a Flipkart backend system.  
The project demonstrates the use of Data Structures and Algorithms to solve real-world problems such as inventory management, warehouse connectivity, and delivery optimization.

---

# 📌 CO1: Smart Inventory Search using AVL Tree and B+ Tree

## Description
This module implements a Flipkart-like product inventory system using AVL Tree and B+ Tree.

- AVL Tree is used for self-balancing BST operations.
- B+ Tree is used for efficient indexing and range queries.

## Features
- Insert product (ID, Name, Price)
- Delete product
- Search product by ID
- AVL Tree rotations (LL, RR, LR, RL)
- B+ Tree leaf-level linked structure
- Range queries

## Time Complexity
- Search: O(log n)
- Insert: O(log n)
- Delete: O(log n)
- Range Query: O(log n + k)

---

# 📌 CO2: Warehouse Connectivity using Graph Algorithms

## Description
This module models Flipkart warehouses as a graph where nodes represent warehouses and edges represent delivery routes.

## Algorithms Used
- BFS (Breadth First Search)
- DFS (Depth First Search)
- Kruskal’s Algorithm (MST)
- Prim’s Algorithm (MST)

## Features
- Add warehouses (nodes)
- Add routes (edges)
- BFS traversal
- DFS traversal
- Minimum Spanning Tree generation

## Time Complexity
- BFS: O(V + E)
- DFS: O(V + E)
- Kruskal: O(E log E)
- Prim: O(E log V)

---

# 📌 CO3: Delivery Routing and Sorting Optimization

## Description
This module focuses on optimizing delivery routes and sorting products using algorithms.

## Algorithms Used
- Dijkstra’s Algorithm
- Bellman-Ford Algorithm
- Floyd-Warshall Algorithm
- Merge Sort
- Quick Sort

## Features
- Find shortest delivery path
- Compare multiple routing algorithms
- Sort products by price and rating
- Select optimal delivery location

## Time Complexity
- Dijkstra: O(E log V)
- Bellman-Ford: O(VE)
- Floyd-Warshall: O(V³)
- Merge Sort: O(n log n)
- Quick Sort: O(n log n)

---

