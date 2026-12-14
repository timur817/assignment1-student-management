# Assignment 1 Timur Gayazov
A. Project Overview
This is a simple Java console program for managing students and university courses using OOP. The main goal of this assignment was to move away from writing everything in one file and learn how to split a program into separate classes that works together.

In this project, I used:
- Basic Java syntax: variables, if conditions, for loops, and arrays
- Classes, objects, and constructors to create Student and Course objects
- Encapsulation: making fields private and using getters and setters to work with data safely
- Composition: storing an array of Student objects inside a Course object

B. Class Descriptions

1. Student (src/Student.java)
This class stores information about one student.
- Fields: name (String), id (int), major (String), gpa (double), and credits (int). All fields are private.
- Constructor: Student(String name, int id, String major) sets the student's name, ID, and major, and sets starting gpa to 0.0 and credits to 0.
- Methods:
  - Getters and setters for all fields.
  - addCredits(int c): adds new credits to the student's total credits.
  - updateGPA(double newGPA): changes the student's GPA.
  - isHonors(): checks if the student's GPA is 3.5 or higher (true or false).
  - toString(): returns all student details as a readable text line.

2. Course (src/Course.java)
This class represents a university course and uses composition because a course contains an array of Student objects.
- Fields: courseName (String), instructor (String), and students (Student[]).
- Constructor: Course(String courseName, String instructor, int size) sets the course name, teacher's name, and creates an empty Student array with the given size.
- Methods:
  - addStudent(Student s, int index): puts a student into the array at a specific position (with a check so the index stays inside array bounds).
  - courseAverageGPA(): goes through the array and calculates the average GPA of all students in the course.
  - highestCreditStudent(): finds the student who has the most credits.
  - toString(): prints the course name, instructor, and the list of enrolled students.

3. Main (src/Main.java)
This is the main file that runs the program. It creates 5 students, updates their GPAs and credits, prints their info, and runs three static methods (getTopStudent, countHonors, totalCredits) on the student array. After that, it creates an OOP course, adds all 5 students to it, and prints the average GPA and top-credit student.

C. How to Compile and Run

Open the terminal in the src folder and run:
javac *.java
java Main

D. Screenshots

![Program Output](docs/screenshots/output.png)

E. Reflection
While doing this assignment, I learned how to organize a Java project into several files instead of keeping everything inside main like I used to do in C++. Creating my own data types (Student and Course) and putting objects inside an array helped me understand how classes interact in OOP.
The hardest part at first was getting used to Java's syntax, remembering when to use static methods, and calling methods through objects using a dot (like s1.getGpa()). Using private fields with getters and setters was really helpful because it keeps the data protected from accidental changes and makes the code much easier to read and fix
