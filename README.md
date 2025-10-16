# Secure Banking Application

## Description
This Java console application implements core banking operations using Object-Oriented Programming. It features secure user login, comprehensive account management, and transaction processing. All data is persistently stored using a file-based system.

## Student Details
- **Name:** Runyararo Claire Kaparipari
- **Registration Number:** H240775R

## Features
- **User Authentication**: Secure login system with password hashing
- **Account Management**: Create new bank accounts and view account balances
- **Transactions**: Deposit and withdraw funds with validation
- **Data Persistence**: All data (user credentials, account details, transaction history) persisted to text files and loaded on application start




## File Descriptions
- **users.txt**: Stores user credentials in format: `username|hashedPassword|salt`
- **accounts.txt**: Stores account details in format: `accountNumber|username|balance`
- **transactions.txt**: Stores transaction history in format: `timestamp|username|type|amount|accountNumber`

## Security Features
- Password hashing using SHA-256 with per-user salt
- Input validation and sanitization
- Secure random number generation for account numbers
- Synchronized transaction methods to prevent race conditions

## How to Compile and Run
1. Ensure Java JDK 11+ is installed
2. Navigate to the project directory
3. Compile the application:
   ```bash
   javac -d bin src/banking/*.java

java -cp bin banking.Main