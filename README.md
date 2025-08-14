# Desi_Cars - Rent-A-Car Application

A full-stack car rental application with React frontend and Spring Boot backend.

## Project Overview

Desi_Cars is a comprehensive car rental application that allows users to:
- Register and login
- Browse available cars
- Book cars for specific dates
- View booking history
- Return or cancel bookings

Administrators can:
- Manage the car fleet (add, edit, delete cars)
- Set car prices
- View and manage all bookings

## Technologies Used

### Frontend
- React.js
- React Router for navigation
- CSS for styling
- Axios for API calls

### Backend
- Spring Boot
- Spring Security with JWT Authentication
- Spring Data JPA
- MySQL Database

## Prerequisites

To run this application, you need:

1. Node.js and npm (for the frontend)
2. Java 11 or higher
3. Maven
4. MySQL Database

## Setup Instructions

### Database Setup

1. Install MySQL if you haven't already
2. Create a database named `rentacar`
3. Configure the database connection in `backend/src/main/resources/application.properties` if needed

### Backend Setup

1. Navigate to the backend directory:
   ```
   cd backend
   ```

2. Build the application:
   ```
   mvn clean install
   ```

3. Run the application:
   ```
   mvn spring-boot:run
   ```

The backend will start on http://localhost:8080

### Frontend Setup

1. Navigate to the frontend directory:
   ```
   cd frontend
   ```

2. Install dependencies:
   ```
   npm install
   ```

3. Start the development server:
   ```
   npm start
   ```

The frontend will start on http://localhost:3000

## Default Users

The application comes with two pre-configured users:

1. Admin User:
   - Email: admin@desi-cars.com
   - Password: admin123

2. Regular User:
   - Email: user@desi-cars.com
   - Password: user123

## API Endpoints

### Authentication
- POST /api/auth/login - Authenticate a user
- POST /api/auth/register - Register a new user

### Cars
- GET /api/cars - Get all cars
- GET /api/cars/available - Get available cars
- GET /api/cars/{id} - Get car by ID
- POST /api/cars - Add a new car (admin only)
- PUT /api/cars/{id} - Update a car (admin only)
- DELETE /api/cars/{id} - Delete a car (admin only)
- PUT /api/cars/{id}/price - Update car price (admin only)
- PUT /api/cars/{id}/availability - Update car availability (admin only)

### Bookings
- GET /api/bookings - Get user's bookings
- GET /api/bookings/{id} - Get booking by ID
- POST /api/bookings - Create a new booking
- PUT /api/bookings/{id} - Update booking status
- GET /api/bookings/admin - Get all bookings (admin only)
- DELETE /api/bookings/{id} - Cancel a booking (admin only)

## Project Structure

### Frontend Structure
```
frontend/
├── public/
├── src/
│   ├── components/
│   │   ├── admin/
│   │   │   ├── AdminDashboard.jsx
│   │   │   ├── AdminCarManagement.jsx
│   │   │   └── AdminBookingManagement.jsx
│   │   ├── BookingHistory.jsx
│   │   ├── CarDetail.jsx
│   │   ├── CarList.jsx
│   │   ├── Dashboard.jsx
│   │   └── LoginRegister.jsx
│   ├── services/
│   │   ├── auth.service.js
│   │   ├── car.service.js
│   │   └── booking.service.js
│   ├── App.js
│   └── index.js
└── package.json
```

### Backend Structure
```
backend/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── desi/
│   │   │           └── rentacar/
│   │   │               ├── config/
│   │   │               ├── controller/
│   │   │               ├── model/
│   │   │               ├── payload/
│   │   │               ├── repository/
│   │   │               ├── security/
│   │   │               ├── service/
│   │   │               └── RentACarApplication.java
│   │   └── resources/
│   │       └── application.properties
└── pom.xml
```

## License

This project is licensed under the MIT License.
