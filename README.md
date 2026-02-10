# 🍔 iBurgerShop-Swing-SMD  
**Java Swing Based Burger Shop Management System**

## 📌 Project Overview

**iBurgerShop-Swing-SMD** is a Java-based **GUI (Graphical User Interface) burger shop management system** developed using **Java Swing**. This application simulates a real-world **burger shop Point of Sale (POS) system**, allowing users to manage orders, calculate totals, apply discounts, and generate bills through an interactive graphical interface.

This project focuses on **Java fundamentals, event-driven programming, GUI design, and business logic implementation**, making it ideal for **students and beginners**.

---

## 🎯 Project Objectives

- Learn **Java Swing GUI development**
- Understand **event-driven programming**
- Implement **real-world business logic**
- Practice **object-oriented programming (OOP)**
- Build **interactive desktop applications**

---

## 🛠️ Technologies Used

- **Java**
- **Java Swing (GUI Framework)**
- **OOP Concepts**
- Event Handling
- MVC-style logical separation (basic)

---

## 🧠 Core Concepts Covered

- Java Swing Components (`JFrame`, `JButton`, `JLabel`, `JTextField`, `JComboBox`, `JTable`)
- Event Handling (`ActionListener`)
- Conditional Logic
- Loops
- Methods & Code Reusability
- Business Rule Implementation
- Bill Calculation Algorithms
- GUI Layout Management

---

## 🍔 System Features

- Interactive graphical interface
- Burger menu selection
- Quantity input handling
- Automatic price calculation
- Discount handling
- Net total calculation
- Order summary display
- Simple POS-style workflow

---

## 🖥️ GUI Functionalities

- Button-based order processing
- Dropdown-based burger selection
- Real-time total updates
- Error handling for invalid inputs
- User-friendly layout design

---

## 🔒 Hardcoded Menu & Pricing Logic

The system uses **hardcoded burger menu items and prices** to keep the application **simple, lightweight, and beginner-friendly**.

### Example:

```java
if (burgerType.equals("Cheese Burger")) {
    price = 450;
} else if (burgerType.equals("Chicken Burger")) {
    price = 650;
} else {
    price = 850;
}
```

## Why Hardcoded?

- Helps beginners focus on logic building
- Avoids complexity of databases
- Improves conceptual understanding
- Suitable for academic projects

## 📂 Project Structure (Typical)
```
iBurgerShop-Swing-SMD/
│
├── src/
│   ├── Main.java
│   ├── View/
│   │   └── MainForm.java
│   ├── Controller/
│   │   └── OrderController.java
│   └── Model/
│       └── Order.java
│
└── README.md
```

🚀 How to Run

1. Clone the repository
```
git clone https://github.com/shanuka-upendra/iBurgerShop-Swing-SMD.git
```

2. Open the project using
- NetBeans
- VS Code

3. Compile and Run
```
javac Main.java
java Main
```

## 📚 Learning Outcomes

- By completing this project, you will understand:
- How POS systems work internally
- Java Swing GUI design principles
- Event-driven programming concepts
- Business calculation logic
- Structuring desktop-based Java applications
- Clean and maintainable coding practices

## 👨‍💻 Author

Shanuka Upendra
GitHub: https://github.com/shanuka-upendra
