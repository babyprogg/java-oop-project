# Database Scripts

## Execution Order

Run the SQL scripts in the following order:

### 1. Create Tables
\`\`\`bash
psql -U postgres -d medical_appointments -f 01_create_tables.sql
\`\`\`

This script creates:
- All database tables (users, patients, doctors, appointments, etc.)
- Indexes for optimal query performance
- Foreign key constraints for data integrity
- Triggers for automatic timestamp updates
- Table comments for documentation

### 2. Seed Data
\`\`\`bash
psql -U postgres -d medical_appointments -f 02_seed_data.sql
\`\`\`

This script populates the database with:
- 5 sample patients with complete profiles
- 5 sample doctors with specializations
- 8 sample appointments (various statuses)
- Doctor availability schedules
- Sample notifications
- Sample reviews

## Database Setup Instructions

### Step 1: Install PostgreSQL
Make sure PostgreSQL is installed and running on your system.

### Step 2: Create Database
\`\`\`bash
createdb -U postgres medical_appointments
\`\`\`

Or using psql:
\`\`\`sql
CREATE DATABASE medical_appointments;
\`\`\`

### Step 3: Run Migration Scripts
Execute the scripts in order as shown above.

### Step 4: Verify Installation
\`\`\`bash
psql -U postgres -d medical_appointments
\`\`\`

Then run:
\`\`\`sql
-- Check tables
\dt

-- Check data
SELECT COUNT(*) FROM users;
SELECT COUNT(*) FROM appointments;
SELECT * FROM doctors LIMIT 5;
\`\`\`

## Database Schema Overview

### Core Tables

1. **users** - Base table for all system users
   - Stores common user information
   - Uses role-based access (PATIENT, DOCTOR, ADMIN)
   - Implements soft delete with is_active flag

2. **patients** - Patient-specific information
   - Extends users table via user_id foreign key
   - Stores medical history, allergies, blood type
   - Emergency contact information

3. **doctors** - Doctor-specific information
   - Extends users table via user_id foreign key
   - Specialization, license number, experience
   - Rating system based on patient reviews

4. **appointments** - Medical appointments
   - Links patients and doctors
   - Tracks appointment status lifecycle
   - Stores consultation notes and prescriptions

5. **doctor_availability** - Doctor schedules
   - Weekly availability by day
   - Start and end times for consultations
   - Enables appointment booking validation

6. **notifications** - System notifications
   - Email, SMS, and push notifications
   - Read/unread status tracking
   - Links to related appointments

7. **reviews** - Patient feedback
   - 1-5 star rating system
   - Comments and feedback
   - Updates doctor average rating

## Design Features

### Indexes
- Email lookup (users)
- Date range queries (appointments)
- Specialization search (doctors)
- Status filtering (appointments)

### Constraints
- Email uniqueness
- License number uniqueness
- Valid roles (PATIENT, DOCTOR, ADMIN)
- Valid appointment status
- Rating bounds (1-5)

### Triggers
- Automatic updated_at timestamp updates
- Ensures data consistency

### Foreign Keys
- Cascading deletes where appropriate
- Referential integrity enforcement

## Sample Queries

### Find available doctors by specialization
\`\`\`sql
SELECT u.first_name, u.last_name, d.specialization, d.rating
FROM doctors d
JOIN users u ON d.user_id = u.user_id
WHERE d.specialization = 'Cardiology'
  AND u.is_active = true
ORDER BY d.rating DESC;
\`\`\`

### Get patient appointment history
\`\`\`sql
SELECT a.appointment_date_time, a.status, a.reason,
       u.first_name || ' ' || u.last_name as doctor_name,
       d.specialization
FROM appointments a
JOIN users u ON a.doctor_id = u.user_id
JOIN doctors d ON d.user_id = u.user_id
WHERE a.patient_id = 'patient-001'
ORDER BY a.appointment_date_time DESC;
\`\`\`

### Get doctor schedule for today
\`\`\`sql
SELECT a.appointment_date_time, a.status,
       u.first_name || ' ' || u.last_name as patient_name,
       a.reason
FROM appointments a
JOIN users u ON a.patient_id = u.user_id
WHERE a.doctor_id = 'doctor-001'
  AND DATE(a.appointment_date_time) = CURRENT_DATE
ORDER BY a.appointment_date_time;
\`\`\`

## Modifications

If you need to modify the schema after initial setup, create a new migration script:

\`\`\`
03_add_feature_name.sql
04_modify_table_name.sql
\`\`\`

Always:
1. Document changes in script comments
2. Test on development database first
3. Back up production data before running
4. Include rollback instructions
\`\`\`
