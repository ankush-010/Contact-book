📒 Contact Book Application (Java)

A simple Contact Book Management System built in Java that allows users to add, view, search, and delete contacts through a command-line interface. This project demonstrates the use of Object-Oriented Programming (OOP) concepts, collections, and user input handling in Java.

📌 Features
➕ Add new contacts
📋 View all saved contacts
🔍 Search contacts by name
❌ Delete contacts
📱 Store phone numbers and email addresses
🗂 Uses ArrayList for dynamic storage
🎨 User-friendly menu-driven interface
📂 Project Structure
Contactbook.java
│
├── Contact Class
│   ├── name
│   ├── phone
│   ├── email
│   ├── getters
│   └── toString()
│
└── Contactbook Class
    ├── Add Contact
    ├── View Contacts
    ├── Search Contact
    ├── Delete Contact
    └── Exit Application
🚀 Getting Started
Prerequisites
Java JDK 8 or higher
VS Code / IntelliJ IDEA / Eclipse / Command Prompt
Compile the Program
javac Contactbook.java
Run the Program
java Contactbook
🎮 Menu Options
----------------------------------------
  1. Add Contact
  2. View All Contacts
  3. Search Contact
  4. Delete Contact
  5. Exit
----------------------------------------
💻 Sample Output
Main Menu
========================================
           Contact Book App
========================================

----------------------------------------
  1. Add Contact
  2. View All Contacts
  3. Search Contact
  4. Delete Contact
  5. Exit
----------------------------------------
Choose an option:
Adding a Contact
--- Add New Contact ---
Enter Name  : John Doe
Enter Phone : 9876543210
Enter Email : john@email.com

Contact "John Doe" added successfully!
Viewing Contacts
--- All Contacts (3) ---
[1] Name : Alice Johnson      | Phone : 9876543210 | Email : alice@email.com
[2] Name : Bob Smith          | Phone : 9123456789 | Email : bob@email.com
[3] Name : John Doe           | Phone : 9876543210 | Email : john@email.com
Searching a Contact
Enter name to search: john

--- Search Results ---
Name : John Doe | Phone : 9876543210 | Email : john@email.com
Deleting a Contact
Enter name to delete: john doe

Contact "John Doe" deleted successfully!
🛠 Technologies Used
Java
Object-Oriented Programming (OOP)
ArrayList
Scanner Class
String Manipulation
📚 Concepts Practiced
Classes and Objects
Encapsulation
ArrayList Collections
User Input Handling
Loops and Conditional Statements
Method Creation
String Searching and Comparison
🎯 Learning Outcomes

By building this project, you will learn:

How to design classes in Java
Managing data using collections
Creating menu-driven applications
Searching and deleting records
Working with user input efficiently
🔮 Future Enhancements
✏️ Edit Existing Contacts
💾 Save Contacts to File/Database
📤 Import & Export Contacts
📞 Phone Number Validation
📧 Email Validation
🖥 GUI Version using Java Swing or JavaFX
🔐 User Authentication System
