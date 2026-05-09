# Quick Food Delivery System

## Overview

The Quick Food Delivery System is a console-based Java application developed for a food delivery company called **Quick Food**.

The program allows a user to:
- Capture customer details
- Capture restaurant and meal order information
- Read available drivers from a text file
- Select the nearest available driver with the lowest delivery load
- Generate an invoice text file for the customer

This project is an improved and refactored version of a previous capstone project. The updated version focuses on:
- Defensive programming
- Exception handling
- Code refactoring
- Improved readability
- Better object-oriented programming practices

---

# Features

- Customer information capture
- Restaurant information capture
- Multiple meal ordering support
- Driver allocation system
- Invoice generation
- File handling using `drivers.txt`
- Error handling using try-catch blocks
- Input validation
- Encapsulation using private attributes and getter methods

---

# Technologies Used

- Java
- Object-Oriented Programming (OOP)
- File Handling
- Exception Handling
- Collections (`ArrayList`)
- Defensive Programming

---

# Project Structure

```text
Quick Foods/
│
├── Main.java
├── Customer.java
├── Driver.java
├── Restaurant.java
│
├── drivers.txt
├── invoice.txt
├── README.md
└── planning.txt
```

---

# Class Descriptions

## Main.java
Controls the main program flow:
- Captures user input
- Reads driver data
- Finds the best available driver
- Generates the invoice

---

## Customer.java
Stores customer information:
- Order number
- Name
- Contact details
- Address
- Email

---

## Restaurant.java
Stores restaurant and meal information:
- Restaurant details
- Meal names
- Meal prices
- Meal quantities
- Special instructions

Also includes a method to calculate the total order cost.

---

## Driver.java
Stores driver details:
- Driver name
- Location
- Delivery load

---

# Refactoring Improvements

The original project was improved and refactored in several ways.

## 1. Encapsulation

Attributes were changed from package-private access to `private`.

Getter methods were added to safely access object data.

Example:

```java
private String name;

public String getName() {
    return name;
}
```

Benefits:
- Improved data protection
- Better object-oriented design
- Reduced coupling

---

## 2. Improved Naming Conventions

Variable, method, and class names were improved to follow Java naming standards.

Examples:

| Old Name | New Name |
|---|---|
| rName | restaurantName |
| contact | contactNumber |
| d | driver |

Benefits:
- Easier readability
- More maintainable code

---

## 3. Improved Formatting and Comments

The code was reformatted to improve:
- Indentation
- Spacing
- Readability

Header comments and inline comments were also added throughout the project.

Benefits:
- Easier debugging
- Easier collaboration
- Cleaner code structure

---

## 4. Defensive Programming

Additional validation was added to prevent runtime and logical errors.

Examples:
- Validation for empty meal lists
- Validation for invalid numeric input
- Validation for missing files

Benefits:
- Prevents program crashes
- Improves reliability
- Improves user experience

---

# Exception Handling

The project includes multiple try-catch blocks to handle possible runtime errors.

## Example 1 — Invalid User Input

```java
try {
    orderNumber = scanner.nextInt();
} catch (Exception e) {
    System.out.println("Invalid order number entered.");
}
```

Purpose:
- Prevents the program from crashing when invalid input is entered.

---

## Example 2 — Reading drivers.txt

```java
try {
    File file = new File("drivers.txt");
} catch (FileNotFoundException e) {
    System.out.println("drivers.txt not found.");
}
```

Purpose:
- Handles missing file errors safely.

---

## Example 3 — Writing invoice.txt

```java
try {
    Formatter writer = new Formatter("invoice.txt");
} catch (FileNotFoundException e) {
    System.out.println("Error writing invoice file.");
}
```

Purpose:
- Prevents crashes during file writing operations.

---

# How Driver Selection Works

The program:
1. Reads all drivers from `drivers.txt`
2. Compares driver location with restaurant location
3. Selects the driver with the lowest load in the matching city

If no suitable driver exists:
- The invoice states that drivers are too far away.

---

# How to Compile and Run

## Step 1 — Open Terminal

Open the terminal in the project folder.

---

## Step 2 — Compile the Program

```bash
javac *.java
```

---

## Step 3 — Run the Program

```bash
java Main
```

---

# Example Test Input

```text
1234
Jill Jack
123456789
12 Cherry Road Plumstead
Cape Town
test@gmail.com
Aesops Pizza
Cape Town
0215551234
Pepperoni Pizza
78
1
Hawaiian Pizza
82
2
done
No tomato
```

---

# Example Output

The program creates an `invoice.txt` file containing:
- Customer details
- Restaurant details
- Ordered meals
- Total amount
- Assigned driver
- Delivery address

---

# Future Improvements

Possible future enhancements include:
- GUI version using JavaFX or Swing
- Database integration
- Driver priority system
- Order history storage
- User authentication
- Email invoice system