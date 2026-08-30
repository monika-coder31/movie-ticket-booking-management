# Movie Ticket Booking Management Application

Java 17 + Maven + MySQL + JDBC console project.

## Features
- View movies and shows
- View seat availability
- Book tickets
- View booking history
- Cancel bookings
- Transaction-safe seat reservation
- DAO / Service / Model architecture

## Setup
1. Install Java 17+, Maven and MySQL 8+.
2. Run `database/movie_booking.sql` in MySQL.
3. Edit database credentials in `DBConnection.java`.
4. Run `mvn clean compile` and `mvn exec:java`.

## GitHub
```bash
git init
git add .
git commit -m "Initial commit - Movie Ticket Booking Management Application"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/movie-ticket-booking-management.git
git push -u origin main
```
