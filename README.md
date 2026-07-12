# Bank Management System

A simple console-based Bank Management System built in Java to demonstrate core Object-Oriented Programming (OOP) concepts as part of my coursework assignment.

## About the Project

This project simulates basic banking operations — creating a customer account, depositing money, withdrawing money, checking balance, and viewing account details — through a menu-driven console application.

## OOP Concepts Demonstrated

**1. Classes and Objects**
- `Person` — represents a generic customer with a name and age.
- `BankAccount` — represents a bank account, built on top of `Person`.
- An object of `BankAccount` is created in `main()` to run the program.

**2. Encapsulation**
- The fields `name`, `age`, `accountNumber`, and `balance` are all declared `private`.
- Access to `name` and `age` is controlled through public getter and setter methods (`getName()`, `setName()`, `getAge()`, `setAge()`) in the `Person` class, so data can't be modified directly from outside the class.

**3. Inheritance**
- `BankAccount extends Person`, so a bank account "is a" person's account — it inherits the name/age fields and behavior of `Person` and adds banking-specific fields (`accountNumber`, `balance`) and methods on top.

**4. Functions (Methods)**
- Each operation is broken into its own method: `createAccount()`, `deposit()`, `withdraw()`, `checkBalance()`, and `displayDetails()`, keeping the code modular and easy to follow.

## Features

| Menu Option | Description |
|---|---|
| 1. Create Account | Registers a new customer with name, age, account number, and initial balance |
| 2. Deposit Money | Adds a valid amount to the account balance |
| 3. Withdraw Money | Deducts a valid amount, with checks for insufficient funds |
| 4. Check Balance | Displays the current account balance |
| 5. Display Account Details | Shows full customer and account information |
| 6. Exit | Ends the program |

The program also includes basic input validation, such as:
- Preventing deposits/withdrawals of zero or negative amounts
- Preventing withdrawals that exceed the current balance
- Preventing any transaction before an account has been created

## How to Run

1. Make sure Java (JDK 8 or above) is installed on your system.
2. Compile the program:
   ```
   javac BankManagementSystem.java
   ```
3. Run the compiled program:
   ```
   java BankManagementSystem
   ```
4. Follow the on-screen menu to interact with the system.

## Sample Flow

```
=== Bank Management System ===
1. Create Account
2. Deposit Money
3. Withdraw Money
4. Check Balance
5. Display Account Details
6. Exit
Enter your choice (1-6): 1
Enter Customer Name: Rahul Sharma
Enter Age: 21
Enter Account Number: AC1023
Enter Initial Balance: 5000
Account successfully created!
```

## Tech Stack

- **Language:** Java
- **Concepts Used:** OOP (Classes, Objects, Encapsulation, Inheritance), Java Scanner for user input
