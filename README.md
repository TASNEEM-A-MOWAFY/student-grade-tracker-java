# Student Grade Tracker

A console-based program to track student names and grades, written in Java while learning the language.

## What it does

Prompts the user to enter a student's name and grade, and asks if
they'd like to add another (using recursion to repeat the process).
Once done, it lists all student names and calculates the average
grade across the class.

## What I learned

- Using recursion to repeat a task (`AddStudent` calling itself)
- Working with `ArrayList<String>` and `ArrayList<Integer>`
- Exception handling for invalid input (`InputMismatchException`)
  and division by zero (`ArithmeticException`)

## How to run

```bash
javac App.java
java App
```

## Example

```
Enter the Name of the student:
Alex
Enter the Grade of the student:
90
Would you like to add another student? (yes/no)
no
Thank you for adding students
Alex
The average is: 90.0
```
