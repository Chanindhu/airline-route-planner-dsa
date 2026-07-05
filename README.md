# Airline Route Planner - Data Structures and Algorithms

A Java command-line airline route planning system built to demonstrate core data structures and algorithms, including graph traversal, custom hash table lookup, queue-based BFS route discovery, and heap sort route ranking.

## Overview

This project models an airline network as a directed graph where airports are vertices and flights are weighted edges. Users can add airports, add flight connections, discover available routes between airports, look up airport information, delete airports, and run built-in test cases from an interactive menu.

The project was originally developed as an academic Data Structures and Algorithms assignment and later cleaned, documented, and prepared for portfolio presentation.

## Features

- Interactive command-line menu
- Airport creation and deletion
- Flight route creation with distance values
- Route discovery using Breadth-First Search (BFS)
- Maximum layover constraint for route search
- Custom hash table for airport lookup
- Linear probing for collision resolution
- Heap sort for route ordering
- Route sorting by total distance or number of layovers
- Custom linked list and queue implementations
- Built-in test case runner

## Algorithms and Data Structures

| Area | Implementation |
|---|---|
| Graph representation | Custom adjacency-list graph |
| Route discovery | Breadth-First Search (BFS) |
| Queue | Custom queue using linked list |
| Airport lookup | Custom hash table |
| Collision handling | Linear probing |
| Route sorting | Heap sort |
| List storage | Custom doubly linked list |

## Project Structure

```text
airline-route-planner-dsa/
├── src/
│   ├── AirlineManagementSystem.java
│   ├── AirlineManager.java
│   ├── DSAGraph.java
│   ├── DSAHashEntry.java
│   ├── DSAHashTable.java
│   ├── DSALinkedList.java
│   ├── DSqQueue.java
│   ├── HeapSort.java
│   ├── RouteNode.java
│   └── TestData.java
├── data/
│   └── airport-routes.csv
├── .gitignore
└── README.md
```

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 17 or newer
- Terminal or command prompt

Check Java installation:

```bash
java -version
javac -version
```

## How to Run

Clone the repository:

```bash
git clone https://github.com/YOUR-USERNAME/airline-route-planner-dsa.git
cd airline-route-planner-dsa
```

Compile the source files:

```bash
mkdir -p out
javac -d out src/*.java
```

Run the program:

```bash
java -cp out AirlineManagementSystem
```

## Menu Options

```text
1. Add Airport
2. Add Flight
3. Find Routes using BFS
4. Lookup Airport Information
5. Delete Airport
6. Run Test Cases
7. Exit
```

## Example Usage

```text
Airline Management System Menu:
1. Add Airport
2. Add Flight
3. Find Routes using BFS
4. Lookup Airport Information
5. Delete Airport
6. Run Test Cases
7. Exit
```

Example workflow:

```text
1. Add CMB - Bandaranaike International Airport
2. Add SIN - Singapore Changi Airport
3. Add MEL - Melbourne Tullamarine Airport
4. Add flight CMB -> SIN with distance 2797
5. Add flight SIN -> MEL with distance 6052
6. Find route from CMB to MEL with maximum 1 layover
7. Sort results by distance or layovers
```

Example route output:

```text
Route: CMB -> SIN -> MEL, Layovers: 1, Total Distance: 8849km
```

## Running Test Cases

Run the program and choose:

```text
6. Run Test Cases
```

The test runner checks airport insertion, flight insertion, route discovery, airport lookup, and airport deletion scenarios.

## Sample Data

The `data/airport-routes.csv` file contains sample route information that can be used as a reference when manually adding airports and flights through the interactive menu.

## What I Learned

Through this project, I practised:

- Designing and implementing custom abstract data types
- Representing real-world routes using graph structures
- Applying BFS to constrained route discovery
- Implementing hash-based lookup with linear probing
- Sorting route objects using heap sort
- Handling user input and validation in a command-line Java application
- Structuring a Java project for portfolio presentation

## Future Improvements

- Load airport and flight data directly from CSV
- Add automated unit tests with JUnit
- Improve route formatting and menu usability
- Add bidirectional route support where appropriate
- Add quick sort or merge sort comparison for benchmarking
- Add a simple GUI or web interface

## Project Background

This project was originally completed as part of a Data Structures and Algorithms academic assignment. The repository version has been cleaned and documented to present the project professionally while keeping the main algorithmic implementation intact.

## License

This project is available for educational and portfolio purposes.
