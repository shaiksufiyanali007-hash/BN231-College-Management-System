# BN231 Assignment 2 - College Management System

This project is an implementation of a desktop College Management System using Java Swing, MVC, ArrayList storage, File I/O, JUnit testing, and search/sort algorithms.

## Main Features

- Add/view/search/sort students
- Add/view/search/sort units with code, name, credits, description and prerequisites
- Register instructors
- Add academic terms
- Create unit offerings by assigning a unit, instructor and term
- Enroll students into unit offerings
- View and filter enrollment history
- Generate enrollment and class allocation report
- Save and read data using text files

## Packages

- `model`: Student, Unit, Instructor, Term, UnitOffering, Enrollment, DataManager, FileManager
- `controller`: logic and search/sort classes
- `view`: Java Swing JFrame screens
- `test`: JUnit 4 test classes

## Run

Compile from the project folder:

```bash
javac -d bin $(find src -name "*.java" ! -path "*/test/*")
java -cp bin Main
```

## JUnit

The test files use JUnit 4 imports:

```java
import org.junit.Test;
import org.junit.Before;
import org.junit.After;
import static org.junit.Assert.*;
```

We Used VS Code Java Testing extension and select JUnit 4.

