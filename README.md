# Vincent's Restaurant - Takeaway Order Management System

## 📝 Overview

This project is a fully-featured desktop application for managing takeaway orders at a restaurant, built entirely with Java and the Swing GUI toolkit. The system allows staff to create new customer orders, customize food items like pizzas and pastas with various toppings, and manage a queue of pending orders in a First-In-First-Out (FIFO) manner.

The application was designed with a strong focus on **Object-Oriented principles**, **separation of concerns**, and a clean, user-friendly interface. It serves as a practical demonstration of core Java skills, GUI development, and fundamental software design patterns.

## 📸 Application Preview

*(It's highly recommended to add a GIF or a few screenshots here to show the application in action. A GIF demonstrating the process of adding a new order would be very effective for recruiters.)*

*Fig 1: The main welcome screen.*

*Fig 2: The dialog for creating a pizza with multiple toppings.*

*Fig 3: The main dashboard showing all current orders in the queue.*

## ✨ Key Features

* **Graphical User Interface (GUI):** A user-friendly and intuitive interface built with Java Swing.
* **Dynamic Order Creation:** Create orders with detailed customer information (name, contact, address).
* **Customizable Food Items:**
    * Add **Pizzas** with a choice of multiple toppings.
    * Add **Pastas** with a single topping or served plain.
    * Prices are dynamically calculated based on a base price plus the cost of selected toppings.
* **Automated Discount System:** The system automatically applies several types of discounts:
    * A discount on pizzas with more than two toppings.
    * A special discount for pastas with a specific topping (Marinara).
    * An order-level discount if the subtotal exceeds a certain threshold.
* **Order Queue Management:** All new orders are added to a queue. The "Deliver Order" feature processes the oldest order first (FIFO).
* **Meal Type Classification:** Each food item and the overall order are automatically classified as `MEAT`, `VEGETARIAN`, or `VEGAN` based on the ingredients.
* **Robust Input Validation:** Customer input fields are validated using Regular Expressions (Regex) to ensure data integrity (e.g., valid phone number format, name contains only letters).

## 🛠️ Technical Skills Showcase

This project demonstrates a solid understanding of software engineering principles and core Java technologies.

### 1. Object-Oriented Programming (OOP) & Design

The application is built on a foundation of strong OOP principles to create a modular, scalable, and maintainable codebase.

* **Abstraction:** The `FoodItem` class is an **abstract class** that defines the common contract for all food items (e.g., `unitPrice`, `quantity`, `calculateUnitPrice()`). This allows the `Order` class to handle any type of `FoodItem` without needing to know the specific details of a `Pizza` or `Pasta`.
* **Inheritance:** The `Pizza` and `Pasta` classes **inherit** from `FoodItem`, providing specific implementations for calculating prices and determining meal types based on their unique toppings.
* **Polymorphism:** The `Order` class manages a single `ArrayList<FoodItem>`. This list can contain both `Pizza` and `Pasta` objects. When methods like `getTotalItemPrice()` or `toString()` are called on an item from this list, Java's dynamic binding ensures the correct overridden method from either `Pizza` or `Pasta` is executed.
* **Encapsulation:** All data models (`Customer`, `Order`, `FoodItem`, etc.) have their fields set to `private`, with controlled access provided through `public` getters and setters. This protects the internal state and ensures data integrity.

### 2. Software Architecture & Design Patterns

The project's structure was intentionally designed to be clean and organized by following established design patterns and principles.

* **Model-View-Controller (MVC) Pattern:** The code is logically separated to isolate responsibilities:
    * **Model:** The data and business logic classes like `Order`, `Customer`, `FoodItem`, `Pizza`, `Pasta`, and the `enum`s (`MealType`, `PizzaTopping`). They know nothing about the UI.
    * **View:** The GUI components defined in `TakeawayApplication` and `OrderCreationManager` (e.g., `JFrame`, `JPanel`, `JButton`, `JOptionPane`). Their primary role is to display data.
    * **Controller:** The logic that connects the View and Model. `TakeawayApplication` acts as the main controller, handling button clicks. `OrderCreationManager` and `RestaurantManager` are specialized controllers that manage the business logic for creating an order and managing the order queue, respectively.
* **Single Responsibility Principle (SRP):** Each class has a single, well-defined purpose:
    * `RestaurantManager`: Only manages the list of orders (add, deliver, view).
    * `OrderCreationManager`: Only handles the complex UI workflow for creating a new order.
    * `InputValidator`: A dedicated utility class for creating validated input dialogs, making it reusable and separating validation logic from the main application flow.

### 3. Java Swing GUI Development

The interactive user interface was built using the Java Swing toolkit, demonstrating proficiency in desktop application development.

* **Component Mastery:** Utilized a wide range of Swing components including `JFrame`, `JPanel`, `JTextArea`, `JScrollPane`, `JButton`, `JCheckBox` (for multi-select pizza toppings), and `JComboBox` (for single-select pasta toppings).
* **Layout Managers:** Employed various layout managers like `BorderLayout` for the main frame structure, `FlowLayout` for button panels, and `CardLayout` to seamlessly switch between the welcome screen and the order list view.
* **Event Handling:** Used **Java 8 Lambda Expressions** for concise and readable `ActionListener` implementations, making the event-handling code clean and modern.
* **Custom Dialogs:** Created complex and dynamic user interactions using `JOptionPane` and `JDialog`, including custom panels for quantity selection and topping choices.

### 4. Modern Java Features (Java 8+)

The project incorporates modern Java features to write more efficient and expressive code.

* **Streams API:** Used in the `Pizza` class's `toString()` method to elegantly process the list of toppings, map them to their display names, and join them into a single comma-separated string.
* **Lambda Expressions:** As mentioned above, used extensively for event listeners, which simplifies the code compared to traditional anonymous inner classes.
* **Enumerations (`enum`):** Made extensive use of `enum` for `MealType`, `PizzaTopping`, and `PastaTopping`. This provides **type safety** and allows for associating data (like `additionalCost` and `displayName`) directly with the constants, making the code robust and easy to read.

## ⚙️ Project Structure

The project is organized into logical packages (implicitly here by class function) to promote modularity and clarity.

```
/src
├── Customer.java               # Model: Represents customer data.
├── FoodItem.java               # Model (Abstract): Base class for all food items.
├── Pasta.java                  # Model: Concrete food item.
├── Pizza.java                  # Model: Concrete food item.
├── Order.java                  # Model: Represents a complete order.
├── MealType.java               # Model (Enum): Defines meal types.
├── PastaTopping.java           # Model (Enum): Defines pasta toppings.
├── PizzaTopping.java           # Model (Enum): Defines pizza toppings.
│
├── RestaurantManager.java        # Controller: Manages the queue of all orders.
├── OrderCreationManager.java     # Controller/View: Manages the UI workflow for creating a new order.
├── InputValidator.java         # View (Utility): Handles validated user input dialogs.
│
└── TakeawayApplication.java      # View/Controller: Main application entry point and GUI frame.
```

## 🚀 How to Run

1.  **Prerequisites:**
    * Java Development Kit (JDK) 8 or higher installed.

2.  **Compilation & Execution:**
    * Navigate to the source code directory in your terminal.
    * Compile all `.java` files:
        ```bash
        javac *.java
        ```
    * Run the main application class:
        ```bash
        java TakeawayApplication
        ```