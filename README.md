Restaurant Billing System (Java Swing GUI)
Overview

The Restaurant Billing System GUI is a desktop application built using Java Swing. It allows users to calculate itemized restaurant bills with automatic tax computation, total display, and file saving for record keeping.

Key Features

Clean Interface: Developed using Java Swing for simple user interaction.

Itemized Billing: Handles Burger, Pizza, Pasta, and Coffee with price and quantity input.

Auto Calculations: Computes total, tax (10%), and grand total instantly.

Bill Summary: Displays formatted results in a scrollable text area.

File Saving: Exports bills to /Data/bills.txt.

Validation: Prevents negative or invalid inputs.

Interactive Buttons: Color change on hover for better UX.

Clear Button: Resets all inputs and results easily.

Technologies Used

Java SE (JDK 8+)

Java Swing (javax.swing, java.awt)

Java I/O (java.io)

Project Structure
RestaurantBillingSystem/
│
├── src/
│   └── GUI/
│       ├── RestaurantBillingSystemGUI.java
│       └── Start.java
│
├── Images/
│   ├── burger.png
│   ├── pizza.png
│   ├── pasta.png
│   └── coffee.png
│
└── Data/
    └── bills.txt

How to Run

Clone the repository:

git clone https://github.com/yourusername/RestaurantBillingSystem.git


Open in Eclipse, IntelliJ, or NetBeans.

Ensure all images are in /Images/.

Run Start.java.

Enter quantities and click Generate Bill.

Example Output
===================== RESTAURANT BILL =====================
Food Item: Burger ($5) x Quantity: (2) = $10
Food Item: Pizza  ($8) x Quantity: (1) = $8
Food Item: Pasta  ($6) x Quantity: (3) = $18
Food Item: Coffee ($3) x Quantity: (2) = $6
-----------------------------------------------------------
Total: $42
Tax (10%): $4.2
Grand Total: $46.2
-----------------------------------------------------------
Thank you for dining with us!

Author

Sadat Noor
CSE Student, American International University–Bangladesh (AIUB)
Final Term Project
