# Password Validator Project

## Overview

This is a simple Java console application that validates a user's password based on basic security rules. The program accepts a username and password from the user and checks whether the password satisfies the required conditions.

## Features

* Accepts username and password as input.
* Validates password using a separate `SecurityValidator` class.
* Displays whether the password is **VALID** or **INVALID**.

## Password Validation Rules

A password is considered valid if it:

1. Has a minimum length of **8 characters**.
2. Contains at least **one digit (0-9)**.
3. Contains at least **one uppercase letter (A-Z)**.

## Project Structure

```
PasswordValidatorProject/
│
├── MainApp.java
├── SecurityValidator.java
├── UserAccount.java
└── README.md
```

## How to Run

1. Compile the Java files:

   ```
   javac MainApp.java SecurityValidator.java UserAccount.java
   ```

2. Run the application:

   ```
   java MainApp
   ```

## Sample Output

```
Enter Username: Manikesh
Enter Password: Hello123

Password is VALID
```

### Invalid Example

```
Enter Username: Manikesh
Enter Password: hello

Password is INVALID
```

## Classes

### MainApp

* Takes user input.
* Creates a `UserAccount` object.
* Uses `SecurityValidator` to check password validity.
* Prints the validation result.

### SecurityValidator

* Contains the `isValid(UserAccount user)` method.
* Checks password length, presence of a digit, and presence of an uppercase letter.

### UserAccount

* Stores the username and password.
* Provides getter methods to access user information.

## Technologies Used

* Java
* Object-Oriented Programming (OOP)
* Scanner Class for user input

## Author

**Manikesh Kumar**
