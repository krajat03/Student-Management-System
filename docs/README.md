# Documentation – Student Information System
##1. Introduction

The Student Information System is a Java-based console application that helps manage student records efficiently.
It allows users to perform basic CRUD operations such as adding, viewing, searching, and updating student details through a menu-driven interface.

This project is designed to strengthen understanding of:

-> Java fundamentals

-> Object-Oriented Programming (OOP)

-> Package-based project structure

-> Input validation and data handling

##2. System Requirements

#####Hardware Requirements:

-> Any computer capable of running Java

-> Minimum 2 GB RAM

#####Software Requirements:

-> Java Development Kit (JDK) 8 or above

-> Any Java-supported IDE (IntelliJ IDEA, Eclipse, VS Code)

-> Operating System: Windows / Linux / macOS

##3. Application Architecture

-> The project follows a layered and modular architecture:

-> Info Layer → Application entry point

-> Manager Layer → Business logic and data handling

-> Frame Layer → Data model (Student class)

-> Validation Layer → Input validation utilities

-> This separation improves readability, maintainability, and scalability.

##4. Package Description
#####in.rj.info

-> Contains the main class that controls application flow and user interaction.

#####Class:

-> StudentInformationSystem

-> Displays menu

-> Takes user input

-> Calls manager methods

#####in.rj.manager

-> Handles all student-related operations.

#####Responsibilities:

-> Add new students

-> Store student data

-> Search students by ID

-> Check duplicate IDs

-> Return student list

#####sin.rj.frame

-> Represents the data model.

-> Class:

-> Student

-> Attributes: ID, Name, Age, Grade, Contact

-> Getter and Setter methods

-> display() method to show student details

#####in.rj.valid

-> Validates user inputs to maintain data integrity.

#####Validations include:

-> Valid age range

-> Valid grade range

-> Prevent invalid inputs

##5. Functional Modules
#####5.1 Add New Student

-> Takes student details from the user

-> Ensures unique student ID

-> Validates age and grade

-> Stores student in memory

#####5.2 View All Students

-> Displays all student records

-> Uses formatted tabular output

-> Shows message if no records exist

#####5.3 Search Student

-> Searches student by ID

-> Displays full student details

-> Shows error if student not found

#####5.4 Update Student

#####Allows updating:

i) Name

ii) Age

iii) Grade

iv) Contact

-> Performs validation before saving changes

#####5.5 Exit

-> Safely terminates the application

##6. Data Handling

-> Student data is stored in-memory using collections

-> No database or file storage is used

-> Data is lost when the application terminates

##7. Sample Test Data

Example student record:

Student ID : STU101
Name       : Raj Kumar
Age        : 20
Grade      : 85.5
Contact    : 9876543210


##8. Error Handling & Validation

-> Duplicate student IDs are not allowed

-> Invalid age or grade inputs are rejected

-> User is prompted until valid input is provided

-> Prevents application crashes due to invalid input

##9. Limitations

-> No permanent data storage

-> Single-user access only

-> Console-based interface

-> No authentication system

## 10. Future Enhancements

-> File handling (save/load records)

-> Database integration (MySQL)

-> GUI using JavaFX or Swing

-> Role-based authentication

-> Export student data to CSV/PDF

##11. Conclusion

The Student Information System is a simple yet effective Java console application that demonstrates real-world usage of OOP concepts, validation, and structured programming.

It serves as a strong foundation for building more advanced Java-based systems.
