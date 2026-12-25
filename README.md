# DCIT 201 Assignment 1 – Object-Oriented Programming in Java

## Student Information

- **Name:** Walter Oliver Quarshie
- **Student ID:** 22488525
- **Course:** DCIT 201 – Programming I
- **Programming Language:** Java

## GitHub Repository

[View my GitHub repository](https://github.com/Wal-ter-ash/dcit201-assignment1-java-22488525)

## Project Structure

I divided the assignment into four folders. Each folder contains the Java files for one question.

| Folder | Topic | Files |
|---|---|---|
| `q1-encapsulation` | Encapsulation | `MoMoWallet`, `WalletTest` |
| `q2-inheritance` | Inheritance | `Vehicle`, `Trotro`, `Taxi`, `IntercityBus`, `VipBus`, `VehicleTest` |
| `q3-polymorphism` | Polymorphism | `Employee`, `HourlyEmployee`, `CommissionEmployee`, `Intern`, `Payroll`, `PayrollTest` |
| `q4-abstraction` | Abstraction | `Notification`, `Schedulable`, `SmsNotification`, `EmailNotification`, `PushNotification`, `NotificationService`, `NotificationTest` |

All files are `.java` files. The main folder also has `.gitignore` and this `README.md`.

---

## Question 1: Encapsulation – Mobile Money Wallet

### Description

For this question, I created a mobile money wallet using a class called `MoMoWallet`. The class stores the owner's name, phone number, PIN and wallet balance.

I used private variables to protect the wallet information. The user has to use the available methods to perform transactions.

The program can:

- Deposit money.
- Withdraw money.
- Transfer money to another wallet.
- Change a PIN.
- Check whether a phone number and PIN are valid.
- Prevent withdrawals above the daily limit of GHS 5,000.
- Count successful transactions.
- Display wallet information with a masked phone number.

### How to Run

From the main project folder:

```powershell
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output

```text
INITIAL WALLET INFORMATION:
Quarshie Bernard (024****567): GHS 0.00
Asamoah Elizabeth (055****543): GHS 0.00

DEPOSIT TESTS:
Valid deposit to wallet1: true
Invalid deposit to wallet2: false
Wallet1 balance after deposit: 1000.0

WITHDRAWAL TESTS:
Withdrawal with incorrect PIN: false
Valid withdrawal: true
Withdrawal exceeding balance: false
Wallet1 balance after withdrawals: 700.0

TRANSFER TESTS:
Transfer with incorrect PIN: false
Valid transfer: true
Wallet1 balance after transfer: 500.0
Wallet2 balance after transfer: 200.0

DAILY WITHDRAWAL LIMIT TESTS:
Deposit GHS 6000: true
Withdrawal exceeding daily limit: false
Wallet1 balance: 6500.0

PIN CHANGE TESTS:
Change PIN with incorrect old PIN: false
Change PIN with correct old PIN: true
Withdrawal using old PIN: false
Withdrawal using new PIN: true

INVALID PHONE NUMBER TEST:
Invalid phone number rejected: Invalid phone number format. Phone number must start with '0' and be followed by exactly 9 digits.

TRANSACTION COUNT TESTS:
Wallet1 transactions: 5
Wallet2 transactions: 1

INVALID PIN TEST:
Invalid PIN rejected: Invalid PIN format. PIN must be exactly 4 digits.

INVALID TRANSFER TESTS:
Transfer to the same wallet: false
Transfer to a null wallet: false

ZERO DEPOSIT TEST:
Deposit of zero: false

FINAL WALLET INFORMATION:
Quarshie Bernard (024****567): GHS 6400.00
Asamoah Elizabeth (055****543): GHS 200.00
```

### Questions and Answers

#### 1. Why does the class have no setBalance() and no getPin()?

I did not create a `setBalance()` method because I don't want the balance to be changed directly. The balance should only change when a deposit, withdrawal or transfer is made.

I also did not create a `getPin()` method because the PIN is private information. Allowing other classes to access it could make the wallet less secure.

#### 2. What could go wrong if balance were public?

If balance were public, another class could change it without making a proper transaction. For example, someone could increase the balance without depositing money.

This could cause incorrect balances and security problems. Keeping it private helps protect the wallet information.

---

## Question 2: Inheritance – Transport Fare System

### Description

For this question, I created a transport system to demonstrate inheritance. I used `Vehicle` as the parent class, and the other classes (`Trotro`, `Taxi`, `IntercityBus` and `VipBus`) inherit from it.

Each type of vehicle calculates its fare according to its own requirements. For example, a trotro charges GHS 0.80 per kilometre in addition to its base fare. A taxi with air conditioning adds an extra 20% to its normal fare. A VIP bus uses 1.5 times the normal fare calculation.

### Class Hierarchy

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### How to Run

From the main project folder:

```powershell
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Accra
Fare for 20 km: GHS 21.00

Reg: GR-5678-24 | Capacity: 4 | Air Conditioned: Yes
Fare for 20 km: GHS 48.00

Reg: AS-1234-25 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 60.00

Reg: GT-9876-25 | Capacity: 30 | Company: VIP Jeoun | WiFi: Available
Fare for 20 km: GHS 120.00
```

### Questions and Answers

#### 1. What happens if Taxi tries to override getRegistrationNumber()?

The `getRegistrationNumber()` method in the `Vehicle` class is declared as `final`. This means a child class cannot override it. When I tried to override it in the `Taxi` class, Java gave me a compilation error.

#### 2. Compiler Error

```text
Taxi.java:30: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
        public String getRegistrationNumber() {
                      ^
  overridden method is final
1 error
```

This shows that the `final` keyword prevents a subclass from changing that method.

---

## Question 3: Polymorphism – Staff Payroll System

### Description

For this question, I created a payroll system for different types of employees. I used `Employee` as the parent class. The other employee classes are `HourlyEmployee`, `CommissionEmployee` and `Intern`.

Each employee type has its own role, and hourly and commission employees calculate their pay differently. I also used method overloading for the bonus calculations and method overriding for the different employee types.

### How to Run

From the main project folder:

```powershell
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output

```text
===== EMPLOYEE PAYROLL =====
Staff ID: EMP001 | Name: Kwame Darlington | Role: Salaried | Pay: GHS3000.00
Staff ID: EMP002 | Name: Quarshie Elkanah | Role: Hourly | Pay: GHS3500.00
Staff ID: EMP003 | Name: Omaboe Juilet | Role: Commission | Pay: GHS2500.00
Staff ID: EMP004 | Name: Ofori Bernard | Role: Intern | Pay: GHS1200.00

Total Payroll: GHS 10200.00

10% Bonus for Kwame: GHS 300.00
15% Bonus for Kwame: GHS 450.00

===== EMPLOYEE DESCRIPTIONS =====
Kwame Darlington is on a fixed amount
Quarshie Elkanah worked 170.0 hours
Omaboe Juilet sold GHS 10000.00
Ofori Bernard is on a fixed amount
```

### Questions and Answers

#### 1. What is compile-time polymorphism?

Compile-time polymorphism happens when methods have the same name but different parameters. This is called method overloading.

In my program, I overloaded the `calculateBonus()` method. One version takes an employee as its parameter, while the other takes an employee and a percentage. Java uses the arguments to decide which version to run.

#### 2. What is runtime polymorphism?

Runtime polymorphism happens when child classes have their own versions of a method from the parent class. Java decides which version to run based on the actual object being used.

#### 3. Why does printing an Employee[] array show the correct role and pay for each employee?

The `Employee[]` array can hold different types of employee objects because they all inherit from the `Employee` class.

When I print an employee, the `toString()` method calls `getRole()` and `calculatePay()`. Where a child class overrides these methods, Java uses the version that belongs to the actual object. That is why each employee displays the correct role and pay.

---

## Question 4: Abstraction – Student Notification System

### Description

For this question, I created a notification system using an abstract class called `Notification` and an interface called `Schedulable`. The notification types are `SmsNotification`, `EmailNotification` and `PushNotification`.

The `Notification` class contains information that is common to all notifications, such as the recipient and message. Each notification type has its own way of checking the recipient and calculating the cost.

SMS costs GHS 0.05 for every 160 characters or part of 160 characters. Email and push notifications are free. SMS and email implement the `Schedulable` interface so they can be scheduled.

### How to Run

From the main project folder:

```powershell
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output

```text
===== SENDING NOTIFICATIONS =====
SMS to 0241234567: This is a long SMS message tha... (GHS 0.10)
Email to walash@example.com: Your registration has been con... (GHS 0.00)
Push to tok_12345678: You have a new notification. (GHS 0.00)
FAILED: invalid recipient 123456789

Total cost of valid notifications: GHS 0.10

===== SCHEDULING NOTIFICATIONS =====
SMS to 0241234567 scheduled for 2026-12-25 09:00
Email to walash@example.com scheduled for 2026-12-25 09:00
```

### Questions and Answers

#### 1. Why is Notification abstract?

I made `Notification` abstract because it is a general class for all the notification types. It contains information and methods that are shared by SMS, email and push notifications. However, each notification type needs to provide its own implementation of some methods, such as checking the recipient and calculating the cost.

An object cannot be created directly from this abstract class. Instead, objects are created from its child classes.

#### 2. Why is Schedulable an interface instead of an abstract class?

I used an interface because scheduling is a feature that only some notification types have. SMS and email can be scheduled, but push notifications do not implement scheduling in my program.

An interface allows classes to use a particular feature without having to inherit from the same parent class.

#### 3. What is the difference between an abstract class and an interface?

An abstract class can have variables, constructors, normal methods and abstract methods. A class can only extend one parent class.

An interface is used to define methods that a class agrees to implement. A class can implement more than one interface.

#### 4. What happens if you try to create an object of Notification?

Java does not allow me to create an object directly from an abstract class. When I tested this, the compiler gave me the following error:

```text
NotificationTest.java:12: error: Notification is abstract; cannot be instantiated
    Notification notification = new Notification(
                                ^
1 error
```

This is because `Notification` is abstract. I have to create an object from one of its concrete child classes instead.

---

## AI Usage Statement

I used Claude and ChatGPT while working on this assignment. Both tools provided code examples that helped me understand what I needed to do and how to approach the questions. I also used some of the code they provided. They helped me understand the Java concepts and work through errors I encountered during coding.

I compiled and ran the programs to check that they worked as expected.

---

## Conclusion

This assignment helped me practise the four main object-oriented programming concepts in Java.

- **Encapsulation:** I used private variables to protect data and methods to control access to it.
- **Inheritance:** I created child classes that reuse features from a parent class.
- **Polymorphism:** I used method overloading and overriding to allow methods to behave differently.
- **Abstraction:** I used an abstract class and an interface to organise common features and behaviour.

All four questions were written in separate folders and tested independently.