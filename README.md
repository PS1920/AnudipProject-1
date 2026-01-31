1. INTRODUCTION

The Hotel Room Booking System is a console-based (CLI) application developed using Core Java, JDBC, and MySQL.
The purpose of this project is to automate basic hotel room booking operations such as viewing available rooms, booking rooms, checking out rooms, and viewing booking details.

This project demonstrates how Java applications interact with relational databases using JDBC (Java Database Connectivity) and follows a layered architecture for better modularity and maintainability.

2. OBJECTIVES OF THE PROJECT

The main objectives of this project are:

To understand JDBC connectivity with MySQL

To implement a menu-driven CLI application

To apply Object-Oriented Programming (OOP) concepts

To perform CRUD operations using Java

To design a project using layered architecture

To handle real-world scenarios like booking and checkout

3. SCOPE OF THE PROJECT

This project can be used in:

Small hotels and lodges (basic simulation)

Academic mini-projects

Learning database connectivity using Java

Demonstrating Java backend concepts

Future scope includes:

Login authentication

Role-based access (Admin / Customer)

Bill calculation

GUI using JavaFX or Swing

Web application using Spring Boot

4. TECHNOLOGIES USED
Technology	Description
Java	Core Java (JDK 8 or above)
JDBC	Java Database Connectivity
MySQL	Relational Database
IDE	Eclipse / IntelliJ / VS Code
OS	Windows / Linux
5. SYSTEM ARCHITECTURE

The project follows a layered architecture to separate responsibilities.

Layers Used:

DTO (Data Transfer Object)

DAO (Data Access Object – Interface)

DAO Implementation (JDBC Logic)

Service Layer (Business Logic)

Main Layer (CLI Interaction)

Architecture Flow:
User
 ↓
Main Layer
 ↓
Service Layer
 ↓
DAO Interface
 ↓
DAO Implementation
 ↓
MySQL Database

6. MODULE DESCRIPTION
6.1 HotelDTO (Merged DTO)

Acts as a data carrier between layers

Contains both room details and booking details

Avoids the need for multiple DTO classes

Attributes:

Room Number

Room Type

Price

Availability

Customer Name

Check-in Date

Check-out Date

6.2 HotelDAO (DAO Interface)

Declares database-related methods

Provides abstraction between application logic and database

Methods:

getAvailableRooms()

bookRoom()

checkoutRoom()

getAllBookings()

6.3 HotelDAOImpl (DAO Implementation)

Contains all JDBC logic

Establishes database connection

Executes SQL queries

Performs CRUD operations

Responsibilities:

Fetch available rooms

Insert booking details

Update room availability

Retrieve booking records

6.4 HotelService (Service Layer)

Handles business logic

Acts as a bridge between Main and DAO layers

Improves maintainability and reusability

6.5 HotelMain (Main Layer)

Entry point of the application

Displays menu to the user

Accepts user input

Calls service layer methods

7. DATABASE DESIGN
7.1 Database Name
hoteldb

7.2 Tables
Rooms Table
CREATE TABLE rooms (
    room_no INT PRIMARY KEY,
    type VARCHAR(20),
    price DOUBLE,
    available BOOLEAN
);

Bookings Table
CREATE TABLE bookings (
    booking_id INT AUTO_INCREMENT PRIMARY KEY,
    room_no INT,
    customer_name VARCHAR(50),
    checkin_date DATE,
    checkout_date DATE
);

7.3 Table Description
Rooms Table
Column	Data Type	Description
room_no	INT	Room number
type	VARCHAR	Room type
price	DOUBLE	Room price
available	BOOLEAN	Availability status
Bookings Table
Column	Data Type	Description
booking_id	INT	Unique booking ID
room_no	INT	Room number
customer_name	VARCHAR	Customer name
checkin_date	DATE	Check-in date
checkout_date	DATE	Check-out date
8. FUNCTIONAL REQUIREMENTS

View available rooms

Book a room

Checkout a room

View booking details

Exit application

9. NON-FUNCTIONAL REQUIREMENTS

Simple CLI interface

Fast database response

Reliable connectivity

Platform independent

Easy maintenance

10. MENU FLOW
1. View Rooms
2. Book Room
3. Checkout
4. View Bookings
5. Exit

11. SAMPLE OUTPUT
1.View Rooms 2.Book Room 3.Checkout 4.View Bookings 5.Exit
Choose: 1
101 | Single | ₹1500
102 | Double | ₹2500

12. ERROR HANDLING

Database connection failure handling

No rooms available scenario

Invalid room number handling

No booking found message

13. LIMITATIONS

No authentication

No billing calculation

CLI-based interface only

Single-user system

14. FUTURE ENHANCEMENTS

Login system

Bill generation

Payment gateway integration

GUI using JavaFX

Web application using Spring Boot

Cloud database integration

15. CONCLUSION

The Hotel Room Booking System successfully demonstrates the use of Core Java, JDBC, and MySQL in building a real-world, menu-driven application.
It effectively applies OOP concepts, layered architecture, and database operations, making it ideal for academic and learning purposes.

16. REFERENCES

Java Documentation

MySQL Documentation

JDBC API Reference

17. AUTHOR DETAILS

Name: Your Name
Project Type: Mini Project
Technology: Core Java, JDBC, MySQL
