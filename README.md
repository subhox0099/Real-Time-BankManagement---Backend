# 🏦 Console Banking System in Java

A **menu-driven console-based banking application** built using **Core Java** that supports
account management, secure PIN verification, transaction tracking, and an admin panel for account control.

---

## ✨ Features

### 👤 User Features
- Create bank account with minimum balance validation
- Secure PIN-based authentication (SHA-256 hashing)
- Deposit and withdraw money
- Daily withdrawal limit enforcement
- View transaction history with date & time

### 🛡️ Admin Features
- Admin login with credentials
- View all user accounts
- Freeze / Unfreeze accounts
- Prevent frozen accounts from transactions

---

## 🧠 Concepts Used

- Core Java
- Object-Oriented Programming (OOP)
- Encapsulation & Abstraction
- Enums for account & transaction states
- Streams API for transaction filtering
- Dependency Injection (Constructor-based)
- Secure hashing using SHA-256
- Java Time API (`LocalDate`, `LocalDateTime`)

---

## 🗂️ Project Structure


src/
└── org.example
├── Account.java
├── AccountRepo.java
├── AccountService.java
├── AdminPanel.java
├── BankApp.java
├── Transaction.java
├── TransactionType.java
├── AccountStatus.java
└── PinUtil.java



---

## ▶️ How to Run

1. Clone the repository
```bash
2. git clone https://github.com/your-username/Banking-System-Java.git
3. Open in IntelliJ / VS Code / Eclipse

Run:
BankApp.java

🔐 Admin Credentials (Demo)
Admin ID: 12345
PIN: 1234

🚀 Future Enhancements

File / Database persistence

Spring Boot REST API

Role-based authentication

Unit testing with JUnit

Web / Mobile frontend integration

👨‍💻 Author

Subhojit Chatterjee
BCA Student | Aspiring Java Backend Developer

📧 Email: subhojeetchatterjee0248@gmail.com

🔗 GitHub: https://github.comsubhox0099


