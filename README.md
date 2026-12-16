# Assignment 1: Object-Oriented Student Management System

## A. Project Overview
This project is a Java-based Student Management System built to demonstrate core Object-Oriented Programming (OOP) principles. The program manages student academic records (GPA, earned credits, honors status) and organizes students into courses.

Through this implementation, the project integrates fundamental Java concepts—such as data types, conditional logic, loops, and object arrays—with OOP design patterns including **encapsulation**, **data hiding**, and **composition**.

---

## B. Class Descriptions

### 1. `Student` Class
Represents an individual student and encapsulates their personal and academic attributes:
* **Private Fields:** `name` (String), `id` (String), `major` (String), `gpa` (double), `credits` (int).
* **Constructor:** Initializes `name`, `id`, and `major` from parameters, while setting default values `gpa = 0.0` and `credits = 0`.
* **Key Methods:**
  * Getters and setters with input validation to protect data integrity.
  * `addCredits(int c)` — safely increments earned credits.
  * `updateGPA(double newGPA)` — updates GPA within the valid `0.0–4.0` range.
  * `isHonors()` — returns `true` if `gpa >= 3.5`.
  * `toString()` — returns a formatted summary of the student's state.

### 2. `Course` Class
Represents an academic course that contains multiple students using a **composition** (`has-a`) relationship:
* **Private Fields:** `courseName` (String), `instructor` (String), and `students` (`Student[]` array).
* **Constructor:** Sets the course title, instructor, and initializes the fixed-size `Student[]` array.
* **Key Methods:**
  * `addStudent(Student s, int index)` — inserts a `Student` object into the array with index bounds checking.
  * `courseAverageGPA()` — iterates through enrolled students to calculate the mean GPA.
  * `highestCreditStudent()` — identifies and returns the student with the maximum earned credits.
  * `toString()` — outputs the course summary and enrollment statistics.

---

## C. Instructions to Compile and Run

1. Open a terminal and navigate to the `src/` directory:
   ```bash
   cd src
   ```
2. Compile all Java source files:
   ```bash
   javac *.java
   ```
3. Run the driver program:
   ```bash
   java Main
   ```

---

## D. Screenshots

Below is the console output demonstrating student creation, course statistics, and array data processing:

![Program Output](docs/screenshots/output.png)

---

## E. Reflection
Working on this assignment reinforced how Object-Oriented Programming organizes complex data into modular, reusable components. By separating student logic (`Student`) from group management (`Course`), the code became much easier to read, test, and maintain compared to procedural approaches.

One of the main challenges was handling edge cases in object arrays, specifically avoiding `NullPointerException` when calculating average GPAs or searching for top students in partially filled arrays, as well as validating array indices. Applying encapsulation through `private` fields and controlled setter methods proved essential—it prevented invalid states (such as negative credits or a GPA above 4.0) from corrupting the data.
