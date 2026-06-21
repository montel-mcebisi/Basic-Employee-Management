# Employee Management System

A simple Java-based Employee Management System developed using Object-Oriented Programming principles. The application allows users to create and manage employee records while demonstrating concepts such as encapsulation, inheritance, composition, and collections.

## Features

- Add employees to the system
- Store employee information including:
  - Name
  - Employee ID
  - Salary
- View employee details
- Manage multiple employees using an ArrayList
- Demonstrates Java OOP concepts

## Technologies Used

- Java
- ArrayList Collection Framework
- Object-Oriented Programming

## Project Structure

```text
Employee Management/
│
├── Employee.java
├── App.java
└── README.md
```

## Concepts Demonstrated

### Encapsulation
Employee attributes are declared as private and accessed through getter and setter methods.

### Composition
The system maintains a collection of Employee objects using an `ArrayList<Employee>`.

### Constructors
Employees are initialized through parameterized constructors.

### Collections
An ArrayList is used to dynamically store and manage employee records.

## Example Usage

```java
Employee employee = new Employee(
        "John Doe",
        "EMP001",
        25000);

employees.add(employee);
```

## Sample Output

```text
Employee Name: John Doe
Employee ID: EMP001
Salary: R25000.00
```

## Learning Outcomes

Through this project I gained practical experience with:

- Creating custom Java classes
- Working with ArrayLists
- Designing object-oriented programs
- Implementing constructors, getters, and setters
- Managing collections of objects
