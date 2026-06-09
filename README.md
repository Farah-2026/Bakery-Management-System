# Bakery Management System (SCD Lab Project)

## Project Introduction
I have developed this project for my SCD Lab semester evaluation. It is a simple Desktop Application designed to manage orders for a bakery. Users can select various bakery items, specify the quantity, add them to a virtual cart, and automatically calculate the total bill to generate a receipt.

---

## Features Implemented

1. **Java Swing GUI:** Created a clean interface using a Dropdown (ComboBox) for item selection, a text field for quantity inputs, and a JTable that displays cart details in real-time.
2. **Lambda Expressions (Code Refactoring):** Refactored the long, messy anonymous inner class button listeners into modern Java Lambda Expressions to make the codebase shorter and cleaner.
3. **Custom Exception Handling:** Created a custom `InvalidQuantityException` class. If a user inputs an empty quantity or enter numbers less than or equal to 0, the system catches the error and displays a popup message instead of crashing.
4. **JUnit 5 Unit Testing:** Wrote automated unit tests inside `BakeryLogicTest` to verify that the core calculations and object properties work correctly.

---

## Project Files Detail
* **BakeryForm.java** - Contains the main graphical user interface, layout panels, and the button click logics.
* **BakeryItem.java** - The model class representing bakery items, handling their names and prices.
* **InvalidQuantityException.java** - Our custom exception class used to handle user input validation.
* **BakeryLogicTest.java** - Holds the automated JUnit 5 test suite to verify the project's logic.




1. Open/Import this project folder directly inside **IntelliJ IDEA**.
2. If the testing file shows red lines, click on any `@Test` annotation, press `Alt + Enter`, and select **Add 'JUnit5' to classpath** to fix dependencies.
3. To run the software, open `BakeryForm.java` and click the **Green Play Button (▶)** next to the main method.
4. To run the automated tests, right-click on `BakeryLogicTest.java` and select **Run 'BakeryLogicTest'**.