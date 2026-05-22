# Generic Hangar Management System.

A Java-based simulation of a hangar management system built to demonstrate key Object-Oriented Programming (OOP) principles, clean architecture, and the effective use of **Java Generics**.

## 🚀 Project Overview
This project models a scalable hangar system capable of managing different aircraft types dynamically. By decoupling the storage mechanism via a generic interface, the system enforces strict architectural boundaries and type safety at compile-time.

## 🛠️ Key Architectural Features Implemented
* **Java Generics (`<T>`)**: Implemented a flexible data structure allowing the hangar to host any specified aircraft type safely without code duplication.
* **Interface-Driven Development**: Designed `HangarInterface<T>` to establish a clear API contract, ensuring high cohesion and low coupling.
* **Encapsulation**: Fully protected internal collection states (`List<T>`) by utilizing private modifiers and explicit mutation policies.
* **Abstract Data Types (ADTs)**: Modeled a custom collection management system using underlying `java.util` structures.

## 📋 Data Structure API (`HangarInterface<T>`)
The system strictly implements the following core operations:
* `addPlane(T plane)`: Inserts a plane if the capacity boundary is not violated.
* `removePlane()`: Implements LIFO-style removal, returning the most recently added plane.
* `getCurrentPlane()`: Retrieves the top item safely without modifying the state.
* `isEmpty()` / `isFull()`: Boolean status checks for explicit state verification.
* `clearHangar()`: Safely flushes all records from the storage system.

## 💻 Tech Stack
* **Language:** Java (JDK 8+)
* **Concepts:** Generics, Collections Framework (`ArrayList`, `List`), Data Structures (ADTs).

## 📈 Expected Simulation Output
When executing the test suite (`HangarTest.java`), the terminal demonstrates explicit boundary validation:

```text
Hangar is empty. No planes to remove.
Cessna 172 (Light Aircraft) added to the hangar.
Boeing 737 (Commercial Jet) added to the hangar.
Hangar capacity: 5, Current number of planes: 2
Boeing 737 (Commercial Jet) removed from the hangar.
Hangar capacity: 5, Current number of planes: 1
...
Hangar is full. Cannot add more planes.
```

