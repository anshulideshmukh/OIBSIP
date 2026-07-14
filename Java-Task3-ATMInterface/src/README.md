# 🏧 ATM Interface

A console-based **ATM Interface** developed using **Java** and **Object-Oriented Programming (OOP)** concepts as part of the **Oasis Infobyte Java Development Internship**.

This application simulates the basic functionalities of an ATM, allowing users to securely log in using a User ID and PIN, perform banking operations, and view transaction history.

---

## 📌 Features

- 🔐 User Login (User ID & PIN)
- 🔒 Maximum 3 Login Attempts
- 💰 Check Account Balance
- 💵 Deposit Money
- 💸 Withdraw Money
- 🔁 Transfer Money
- 📜 Transaction History
- 🚪 Quit Application
- 📂 Uses ArrayList for Transaction Storage
- 🧩 Object-Oriented Programming (OOP)

---

## 🛠 Technologies Used

- Java
- VS Code
- Object-Oriented Programming
- ArrayList
- Scanner Class

---

## 📁 Project Structure

```
Java-Task3-ATMInterface
│
├── src
│   ├── Main.java
│   ├── ATM.java
│   ├── Account.java
│   ├── Bank.java
│   └── Transaction.java
│
├── README.md
├── screenshot1.png
├── screenshot2.png
├── screenshot3.png
├── screenshot4.png
└── screenshot5.png
```

---

## 📂 Class Description

### Main.java

Starts the application.

### ATM.java

Handles the complete ATM interface including menu, login, deposit, withdrawal, transfer, balance inquiry, and transaction history.

### Account.java

Stores user information including User ID, PIN, and account balance.

### Bank.java

Manages user accounts and stores transaction records.

### Transaction.java

Represents each banking transaction along with date, amount, and transaction type.

---

## 👤 Default Login Credentials

| User ID | PIN | Balance |
|---------|-----|---------|
| user01 | 1234 | ₹10000 |
| user02 | 5678 | ₹8000 |
| user03 | 1111 | ₹5000 |

---

## ▶️ How to Compile

```bash
javac src/*.java
```

For PowerShell:

```bash
javac src\Account.java src\Transaction.java src\Bank.java src\ATM.java src\Main.java
```

---

## ▶️ How to Run

```bash
java -cp src Main
```

---

## 💻 Sample Output

```
=================================
      WELCOME TO JAVA ATM
=================================

Enter User ID : user01
Enter PIN : 1234

Login Successful!

============== ATM MENU ==============

1. Transaction History
2. Withdraw
3. Deposit
4. Transfer
5. Check Balance
6. Quit

Enter your choice :
```

---

## 📸 Screenshots

Include screenshots of:

- Login Screen
- Deposit
- Withdraw
- Transfer
- Transaction History
- Check Balance

---

## 📚 OOP Concepts Used

- Classes and Objects
- Constructors
- Encapsulation
- Methods
- ArrayList
- Method Calling
- Object Interaction

---

## 🚀 Future Enhancements

- Database Integration
- Password Encryption
- Account Creation
- Mini Statement Export
- Interest Calculation
- GUI using Java Swing
- File Handling
- Multiple User Support

---

## 🎯 Learning Outcomes

This project helped strengthen understanding of:

- Java Programming
- Object-Oriented Programming
- Collections Framework (ArrayList)
- Console-Based Application Development
- Banking System Logic
- Modular Programming

---

## 👩‍💻 Author

**Anshuli Deshmukh**

Java Development Intern  
Oasis Infobyte

---

## 📄 License

This project is developed for educational purposes as part of the **Oasis Infobyte Java Development Internship**.