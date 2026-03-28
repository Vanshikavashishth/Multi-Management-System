# Multi-Management System Backend

A robust Spring Boot monolithic application encompassing 8 distinct real-world management domains. Built using Java 17, Spring Boot, Spring Data JPA, and MySQL.

## Features & Modules Included

1. **Library Management**: Issue/Return Books, View Author Books.
2. **Hospital Management**: Book Doctor/Patient Appointments, Manage Appointments.
3. **Shopping System**: Customer Ordering, Product Management, Total Bill Calculations.
4. **College Management**: Student Enrollment, Faculty Course Assignments.
5. **Movie Booking System**: Theater Allocation, Movie Ticket Bookings, Seat Availability.
6. **Banking System**: Account Creation, Deposit/Withdrawals, Transaction History Tracking.
7. **Food Delivery System**: Restaurant Order Placements, Order Tracking.
8. **Employee Leave Management**: Leave Requests, Manager Approvals/Rejections.

## Technology Stack
* Java 17
* Spring Boot 3.2+
* Spring Data JPA (Hibernate)
* Spring Web (REST APIs)
* MySQL Database
* Lombok

## Setup Instructions

1. **Database Setup**
   Ensure your MySQL server is running. Create a database called `management_db`:
   ```sql
   CREATE DATABASE management_db;
   ```

2. **Database Credentials**
   By default, the application uses `root` as both the username and password. If your MySQL setup differs, update `src/main/resources/application.properties`:
   ```properties
   spring.datasource.username=root
   spring.datasource.password=your_password
   ```

3. **Running the Application**
   Navigate to the project directory and run using Maven (or your IDE):
   ```bash
   mvn spring-boot:run
   ```
   Upon starting, Spring Boot will seamlessly auto-generate over 20+ tables corresponding to the Entities mapping perfectly isolated tables for each system.

## API Endpoints (Postman Testing)
The application exposes completely isolated REST APIs on `http://localhost:8080/api/` for each domain. Example endpoints include:
* `/api/library/issue` (POST)
* `/api/hospital/doctor` (POST)
* `/api/shopping/order` (POST)
... and dozens more! See the specific Controller classes in each module package for complete details.
