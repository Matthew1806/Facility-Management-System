# Facility Management System (FMS)

A Java-based console application for managing facility reservations with role-based access control and approval workflows.

## Features

### User Roles
- **Super Admin**: Full system access including building/room management and user account management
- **Admin**: Manage reservations, approve/reject requests, and manage regular user accounts
- **Regular User**: Create, view, update, and delete their own reservations

### Core Functionality
- **Reservation Management**: Create, view, update, and delete facility reservations
- **Approval Workflow**: Reservations start as PENDING and require admin approval
- **Building & Room Management**: Organize facilities by buildings and rooms
- **User Management**: Role-based account creation and management
- **Cancellation Support**: Press 0 to cancel operations during updates/deletes

### Reservation Status
- `PENDING` - Awaiting admin review
- `APPROVED` - Approved by admin
- `REJECTED` - Rejected by admin

## Sample Accounts

| Username | Password | Role |
|----------|----------|------|
| errolmatthew | errolmatthew | Regular User |
| jamesethan | jamesethan | Regular User |
| dianna | dianna | Regular User |
| angelo | angelo | Regular User |
| admin | admin123 | Admin |
| superadmin | super123 | Super Admin |

## Technologies
- Java SE
- Object-Oriented Programming (OOP) principles
- Design Patterns: Singleton, Single Responsibility Principle (SRP)

## How to Run

1. Compile all Java files:
```bash
javac *.java
```

2. Run the application:
```bash
java Main
```

## Project Structure
- **Model Classes**: `User`, `Admin`, `SuperAdmin`, `RegularUser`, `Reservation`, `Building`, `ReservationStatus`
- **Service Classes**: `ReservationService`, `FacilityService`, `UserService`, `AdminMenuService`
- **Manager Classes**: `ReservationManager`, `FacilityManager`, `UserManager`, `AdminManager`
- **Utility Classes**: `InputValidator`, `DisplayHelper`, `SelectionHelper`, `Utility`
- **Core Classes**: `GlobalStore`, `AuthenticationService`, `ApplicationStartup`, `FMSLogin`, `Main`

## Contributors
- Errol Matthew
- James Ethan
- Dianna
- Angelo
