# Hotel Reservation System

A console-based Hotel Reservation System developed using Java.  
This project simulates a real-world hotel booking workflow with clear separation between customer and admin responsibilities.

---

## Overview

The Hotel Reservation System allows customers to create accounts, view available rooms, book rooms for specific dates, and view their reservations.  
An admin role is responsible for managing hotel rooms by adding them dynamically.

The project is designed to demonstrate clean object-oriented design, use of Java collections, and a layered architecture.

---

## Features

### Customer Features
- Create a customer account
- View all available hotel rooms
- Book a room using check-in and check-out dates
- View personal reservations using registered email

### Admin Features
- Secure admin access using a password
- Add rooms dynamically
- Define room number, room type, and price per night

---

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Java Collections Framework
- IntelliJ IDEA
- Git and GitHub

---

## Project Structure

src
├── model
│ ├── Customer.java
│ ├── Room.java
│ ├── RoomType.java
│ └── Reservation.java
│
├── service
│ ├── CustomerService.java
│ └── ReservationService.java
│
└── HotelApplication.java

---

## How to Run the Project

1. Clone the repository:
git clone https://github.com/navyaSree0528/hotel-reservation-system.git

2. Open the project in IntelliJ IDEA (or any Java IDE)

3. Run the file:
HotelApplication.java

4. Interact with the system using the console-based menu.

---

## Admin Access

To access admin functionality:

1. Select **Admin Menu** from the main menu
2. Enter the admin password:
admin123

Admin users can:
- Add rooms
- Set room type (SINGLE / DOUBLE)
- Set price per night

---

## Design Principles Followed

- Separation of concerns using Model and Service layers
- No business logic inside the main application class
- Use of collections for managing customers, rooms, and reservations
- Console-based user interaction with clear prompts
- Role-based logic for admin and customer operations

---

## Limitations

- Data is stored in memory (no database)
- No availability or date overlap checking
- No authentication system for customers
- Console-based interface only

---

## Future Enhancements

- Prevent double booking with date overlap validation
- Persistent storage using files or a database
- Input validation improvements
- Authentication and role-based authorization
- Graphical or web-based user interface

---

## Author

**Navya Sree**  
GitHub: https://github.com/navyaSree0528

---

## License

This project is intended for learning and educational purposes.
