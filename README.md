# Traffic Controller System

## Project Overview

Traffic Controller System is a Java-based desktop application designed to simulate traffic management, parking operations, and vehicle-related complaint handling. It provides separate interfaces for administrators and users with MySQL database integration.

## Key Features

- User registration and login
- Admin and user dashboards
- Traffic light simulation and signal control
- Traffic signal logging and statistics
- Parking availability and slot booking
- Vehicle-related complaint submission
- User management with CRUD operations
- Traffic diversion management
- Database connectivity using JDBC

## Technologies Used

- Java 17
- Java Swing and AWT
- JDBC
- MySQL
- Eclipse IDE

## Project Structure

- `src/Frontend/` - Graphical user interfaces
- `src/backend/` - Business logic and database operations
- `src/BackendCode/` - Additional backend implementation

## Database

The application uses a MySQL database named `traffic_system`.

Main database tables:

- users
- parking_info
- user_bookings
- complaints
- traffic_logs

## How to Run

1. Clone the repository.
2. Import the project into Eclipse IDE.
3. Configure JDK 17.
4. Add MySQL Connector/J to the build path.
5. Create the MySQL database and required tables.
6. Configure local database credentials in DBConnection.java.
7. Resolve any package or class-name inconsistencies.
8. Run Frontend/LoginPage.java.

## Concepts Implemented

- Object-Oriented Programming
- Event Handling
- Exception Handling
- JDBC Connectivity
- SQL Queries
- CRUD Operations
- Graphical User Interface Development

## Future Improvements

- Password hashing and improved authentication
- Real-time traffic sensor integration
- Improved reporting and analytics
- External database configuration

## Disclaimer

This project is an educational simulation of a traffic management system.
