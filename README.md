# Student Management System

## A. Project Overview

This is a small Java console program about students and a course. It has 3 classes: Student, Course and Main.

Student keeps the data of one student (name, ID, major, GPA and credits). Course keeps an array of students and can calculate the average GPA and find the student with the most credits. Main creates five students, puts them into an array and a course, and prints the results.
In this project I used variables, conditions, loops, arrays, constructors and methods. I also used encapsulation (private fields with getters and setters), error handling with exceptions, and composition (a course contains students).

## B. Class Descriptions

Student
Fields (all private): name, id, major, gpa, credits.

The constructor takes name, id and major. GPA starts at 0.0 and credits start at 0.

Methods:
- getters and setters for all fields. Setters check the data: GPA must be from 0.0 to 4.0, credits cannot be negative, and name, ID and major cannot be empty.
- addCredits(int c) adds credits, c must be positive.
- updateGPA(double newGPA)` sets a new GPA.
- isHonors() returns true if GPA is 3.5 or higher.
- toString() returns the student's data as a text.

Course
Fields (all private): courseName, instructor, students[].

The constructor takes the course name, the instructor and the size of the array.

Methods:
- addStudent(Student s, int index) puts a student into the array. It throws an exception if the student is null or the index is wrong.
- courseAverageGPA() returns the average GPA of the students in the course (0.0 if the course is empty).
- highestCreditStudent()` returns the student with the most credits.
- toString() returns the course name, the instructor and how many places are filled.

Composition: Course has an array of Student objects. A student is a separate object and the course stores it.

Main:it has 3 static methods for arrays: getTopStudent (student with the highest GPA), countHonors (number of honors students) and totalCredits (sum of all credits). In main() I create five students, fill the array, create a course and print everything.

## C. How to Compile and Run
Open a terminal in the project folder and run:

```
cd src
javac *.java
java Main
```

## D. Screenshots

![Program output](docs/screenshots/output.png)

## E. Reflection

In this assignment I learned why setters and private fields are needed. Private fields cannot be changed directly from other classes,аor example, the setGpa method checks the value before saving it.
The hardest part was connecting Git with IntelliJ and creating the repository. At the beginning I didn't understand how to link them, but after some practice I learned how to commit and push branches.
I also understood the importance of encapsulation, it protects the data from incorrect values, for instance a GPA higher than 4.0. Because of this, the program is safer.