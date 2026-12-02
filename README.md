# Hospital Management System – Java OOP Practice

## About the Project
This is a simple console-based Hospital Management System developed using Java. It demonstrates Object-Oriented Programming (OOP) concepts through patient details, doctor information, symptom logging, and appointment booking.

## Features
- Create and display patient details
- Update and validate patient blood pressure
- Log patient symptoms with severity or temperature
- Count the total number of patients
- Store doctor details and specialization
- Book appointments between patients and doctors
- Display appointment details
- Perform cardiologist-specific operations

## Java Concepts Practiced

| Concept | Usage in Project |
|---|---|
| Classes and Objects | Patient, Doctor, Appointment |
| Constructors | Default, parameterized, and copy constructors |
| Encapsulation | Private blood pressure field with getter and setter |
| Static | Shared patient count |
| Method Overloading | `logSymptom()` with different parameters |
| Inheritance | Cardiologist extends Doctor |
| Method Overriding | Cardiologist customizes `login()` and `updateRecord()` |
| `this` Keyword | Refers to the current object |
| `super` Keyword | Calls parent class constructor and method |
| `final` Keyword | Prevents changing hospital ID and overriding hospital rules |
| Has-A Relationship | Appointment contains Patient and Doctor objects |

## Technologies
- Java
- IntelliJ IDEA

## Learning Outcome
This project helped me understand how Java OOP concepts work together to model a simple real-world system and how objects interact with each other.
