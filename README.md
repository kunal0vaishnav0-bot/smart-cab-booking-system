# Smart Cab Booking System

A layered, console-based **Smart Adaptive Cab Booking System** built in **Java** with **MySQL (JDBC)**, featuring priority-queue driver matching, automatic cab recommendations, coordinate-based distance estimation across 40 Ahmedabad locations, multithreaded booking execution, and role-based dashboards.

## Features

### Customer Portal
- Register and log in with input validation (`InputValidator`, custom exceptions)
- Book rides across 40 predefined Ahmedabad locations with automatic distance calculation
- Automatic cab type recommendation based on passenger and luggage counts:
  - **Mini** (up to 4 passengers, 2 luggage) — ₹50 base + ₹12/km
  - **Sedan** (up to 4 passengers, 3 luggage) — ₹70 base + ₹15/km
  - **SUV** (up to 7 passengers, 6 luggage) — ₹120 base + ₹20/km
  - **Luxury** (fallback tier) — ₹250 base + ₹35/km
- Multithreaded booking dispatch (`BookingThread`) and instant console receipt (`ReceiptGenerator`)
- Payment mode selection (UPI, Credit/Debit Card, Cash)
- View ride history, export `CustomerReport.txt`, submit feedback & complaints, and save emergency contacts

### Driver Portal
- Register and log in using mobile number and license number
- View profile, rating, experience, and completed rides
- View assigned bookings, mark rides as completed, and toggle `AVAILABLE` / `BUSY` status

### Admin Portal
- View registered customers, drivers, cabs, and all bookings
- View live system statistics (counts, ride statuses, and completed-ride revenue)
- Export summary report (`AdminReport.txt`)

## Adaptive Driver Allocation

Drivers are ranked using a custom linked-list **`DriverPriorityQueue`** powered by `SuitabilityCalculator`:

```text
score = (rating × 10) + (experience × 2) + (30 if capacity matched) + (20 if luggage matched)
```

Only available drivers whose assigned cab meets passenger capacity are enqueued; the highest-scoring driver is assigned to the booking.

## Project Structure

```text
src/
├── app/            # Entry point (Main1.java)
├── dao/            # JDBC Data Access Objects
├── database/       # MySQL connection helper (DBConnection.java)
├── datastructure/  # Custom linked-list DriverPriorityQueue & SuitabilityCalculator
├── exception/      # Custom validation & booking exceptions
├── Fare/           # Fare calculation logic
├── menu/           # CLI menus & role-based dashboards
├── model/          # Domain models (Booking, Cab, CabType, Customer, Driver, ...)
├── report/         # Console receipt & text report generators
├── service/        # Business logic (booking, driver allocation, payments, ...)
├── thread/         # Multithreaded booking execution & simulation
├── utility/        # Ahmedabad locations/distances, ID & booking code generators
└── validation/     # Input and booking validators
```

## Prerequisites

- **Java JDK** 11+ (tested with OpenJDK)
- **MySQL Server** 8.x
- **MySQL Connector/J** (`mysql-connector-j-8.0.33.jar` or compatible)

## Database Setup

1. Create a MySQL database named `smart_cab_booking`.
2. Update the connection credentials in `src/database/DBConnection.java` if your MySQL server does not use `root` with an empty password.
3. Ensure the following tables exist (with the columns referenced in `src/dao/`):
   - `Customer` (`customer_id`, `customer_code`, `first_name`, `last_name`, `gender`, `mobile`, `email`, `password`, `address`)
   - `Driver` (`driver_id`, `driver_code`, `first_name`, `last_name`, `mobile`, `license_number`, `experience`, `rating`, `completed_rides`, `complaints`, `driver_status`)
   - `CabType` (`cab_type_id`, `cab_type_name`) — seeded with IDs 1–4 for Mini, Sedan, SUV, and Luxury
   - `Cab` (`cab_id`, `vehicle_number`, `cab_type_id`, `driver_id`, `cab_status`)
   - `Booking` (`booking_id`, `booking_code`, `customer_id`, `driver_id`, `cab_id`, `pickup_location`, `drop_location`, `booking_date`, `passenger_count`, `luggage_count`, `estimated_distance`, `estimated_fare`, `booking_status`)
   - `Payment` (`payment_id`, `booking_id`, `amount`, `payment_mode`, `payment_status`, `payment_date`)
   - `Feedback` (`booking_id`, `customer_id`, `rating`, `comments`)
   - `Complaint` (`booking_id`, `customer_id`, `driver_id`, `complaint_text`, `complaint_date`, `complaint_status`)
   - `EmergencyContact` (`customer_id`, `contact_name`, `relation_name`, `mobile`)

## Compile & Run

From the repository root (replace the JAR path with your local copy of `mysql-connector-j-8.0.33.jar`):

```bash
# Windows (PowerShell)
$files = Get-ChildItem -Path src -Filter *.java -Recurse | ForEach-Object { $_.FullName }
javac -cp "path\to\mysql-connector-j-8.0.33.jar" -d out $files
java -cp "out;path\to\mysql-connector-j-8.0.33.jar" app.Main1
```

```bash
# macOS / Linux
javac -cp "path/to/mysql-connector-j-8.0.33.jar" -d out $(find src -name "*.java")
java -cp "out:path/to/mysql-connector-j-8.0.33.jar" app.Main1
```
