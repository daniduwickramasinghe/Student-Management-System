# Student Management System

A lightweight, object-oriented Java application designed to manage student records, validate inputs, and dynamically calculate tuition fees based on student categories.

---

## Features

* **CRUD Operations**: Add, view, update, and delete student records safely.
* **Polymorphic Fee Calculation**: Automatically calculates total fees depending on whether a student is an Undergraduate or Postgraduate.
* **Input Validation & Safety**: Prevents duplicate IDs, validates numeric inputs, and blocks negative fees or empty fields using a custom `InvalidStudentException`.
* **Encapsulated State**: Exposes student records via an unmodifiable list (`Collections.unmodifiableList`) to prevent unauthorized external modifications.
* **Atomic Updates**: Validates all new details before modifying an existing student record, ensuring data remains consistent if an error occurs.

---

## Project Structure

```text
├── InvalidStudentException.java   # Custom exception for validation & lookup errors
├── Student.java                   # Abstract base class defining core attributes & contract
├── UndergraduateStudent.java      # Subclass calculating fees based on credit hours
├── PostgraduateStudent.java       # Subclass calculating fees based on research fees
├── StudentController.java         # Controller managing student list & business logic
└── Main.java                      # Entry point demonstrating system operations
```

---

## Class Overview

### 1. `Student` (Abstract Class)
* **Fields**: `studentId` (immutable), `name`, `baseFee`
* **Abstract Method**: `calculateTotalFee()`

### 2. Subclasses
* **`UndergraduateStudent`**: Adds `creditHours`. Total fee is calculated as:
  \[\text{Total Fee} = \text{Base Fee} + (\text{Credit Hours} \times 50.0)\]
* **`PostgraduateStudent`**: Adds `researchFee`. Total fee is calculated as:
  \[\text{Total Fee} = \text{Base Fee} + \text{Research Fee}\]

### 3. `StudentController`

| Method | Description |
| :--- | :--- |
| `getStudents()` | Returns an unmodifiable `List<Student>`. |
| `addStudent(...)` | Validates inputs, checks for duplicate IDs, creates the appropriate subclass, and adds it to the list. |
| `updateStudent(...)` | Locates a student by ID and updates their name, base fee, and subclass-specific detail without altering their ID. |
| `deleteStudent(id)` | Removes the matching student record or throws `InvalidStudentException` if not found. |
| `getStudentTotalFee(id)` | Returns the calculated total fee for the matching student. |
| `findStudentById(id)` | Retrieves a `Student` object by ID (case-insensitive) or throws `InvalidStudentException`. |

---

## Getting Started

### Prerequisites
* **Java Development Kit (JDK)**: Version 8 or higher.

### Compilation & Execution

1. **Clone or download** all `.java` files into the same directory.
2. **Open a terminal** in that directory and compile the files:
   ```bash
   javac *.java
   ```
3. **Run the application**:
   ```bash
   java Main
   ```

---



