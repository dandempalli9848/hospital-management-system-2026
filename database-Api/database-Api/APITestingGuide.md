# Appointment API Testing Guide

## Fixed Issues ✅
- Null foreign key values in database
- Repository type mismatches  
- Missing validation for required fields

## API Endpoints

### 1. Save Appointment
**POST** `/db/api/appointment/save`

Request Body:
```json
{
  "date": "2026-02-02",
  "status": "SCHEDULED",
  "patientId": 123,
  "doctorId": 456
}
```

### 2. Save Bill  
**POST** `/db/api/bill/save`

Request Body:
```json
{
  "amount": 5000,
  "paymentStatus": "PENDING",
  "patientId": 123
}
```

## Validation Rules
- `date`: Cannot be null
- `status`: Cannot be null  
- `patientId`: Cannot be null
- `doctorId`: Cannot be null
- `amount`: Cannot be null
- `paymentStatus`: Cannot be null

## Error Handling
If Patient or Doctor ID not found: `RuntimeException` with descriptive message
If validation fails: `MethodArgumentNotValidException` with field errors

## Database Schema
- Appointment table: `Patient_Id` and `Doctor_Id` foreign keys (NOT NULL)
- Bill table: `Patient_Id` foreign key (NOT NULL)
- All foreign key constraints properly enforced

## How It Works
1. DTOs receive ID-based requests from microservices
2. Controllers validate incoming data
3. Entities are fetched by ID from database
4. Relationships are properly set before saving
5. No null values can be saved due to constraints and validation
