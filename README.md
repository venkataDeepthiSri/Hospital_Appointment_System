# Healthcare Appointment System

## Overview
A full-stack healthcare appointment booking system.

- **Backend:** Java (Servlets + JDBC) + Maven WAR
- **Frontend:** React
- **Database:** MySQL
- Allows patients to book appointments, see confirmation, and view all appointments.

## Setup

### Backend
1. Install MySQL and create DB:
```sql
CREATE DATABASE healthcare_db;
USE healthcare_db;
CREATE TABLE appointments (
  id INT PRIMARY KEY AUTO_INCREMENT,
  patient_name VARCHAR(100),
  doctor_name VARCHAR(100),
  specialization VARCHAR(100),
  date DATE,
  time VARCHAR(20)
);
