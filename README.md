# flight-management-system
# Flight Management System

A desktop application built with Java Swing to manage flight bookings, passengers, and schedules.

## Features

- User login and registration
- Search flights by source, destination, and date
- Book and cancel tickets
- View booking history
- Admin panel to add, update, and delete flights
- [Add or remove features to match your project]

## Tech Stack

- **Language:** Java
- **GUI:** Java Swing
- **Database:** [MySQL / SQLite / file-based storage]
- **Connectivity:** JDBC
- **IDE:** [NetBeans / IntelliJ / Eclipse]

## Screenshots

![Login Page](screenshots/login.png)
![Booking Page](screenshots/booking.png)

## How to Run

1. Clone the repository:
   ```
   git clone https://github.com/YOUR-USERNAME/flight-management-system.git
   ```
2. Open the project in your IDE.
3. Set up the database:
   - Import `database.sql` into MySQL
   - Update the username and password in `DBConnection.java`
4. Add the MySQL JDBC connector to the project libraries.
5. Run `Main.java`.

## Project Structure

```
src/
 ├── ui/         # Swing screens
 ├── dao/        # Database operations
 ├── model/      # Classes like Flight, Passenger, Booking
 └── Main.java
```

## Future Improvements

- Online payment integration
- Email confirmation for bookings
- Seat selection

## Author

**[Your Name]**
[LinkedIn link] | [Email]
