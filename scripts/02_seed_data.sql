-- Medical Appointment System - Seed Data
-- Sample data for testing and demonstration
-- Version 1.0
-- Date: 2025-01-21

-- Insert sample patients
INSERT INTO users (user_id, email, password, first_name, last_name, phone_number, role, is_active) VALUES
('patient-001', 'john.doe@email.com', 'hashed_password_1', 'John', 'Doe', '555-0101', 'PATIENT', true),
('patient-002', 'jane.smith@email.com', 'hashed_password_2', 'Jane', 'Smith', '555-0102', 'PATIENT', true),
('patient-003', 'robert.johnson@email.com', 'hashed_password_3', 'Robert', 'Johnson', '555-0103', 'PATIENT', true),
('patient-004', 'emily.davis@email.com', 'hashed_password_4', 'Emily', 'Davis', '555-0104', 'PATIENT', true),
('patient-005', 'michael.wilson@email.com', 'hashed_password_5', 'Michael', 'Wilson', '555-0105', 'PATIENT', true);

-- Insert patient details
INSERT INTO patients (user_id, date_of_birth, gender, blood_type, allergies, emergency_contact, emergency_contact_phone) VALUES
('patient-001', '1985-03-15', 'Male', 'O+', 'Penicillin', 'Mary Doe', '555-0201'),
('patient-002', '1990-07-22', 'Female', 'A+', 'None', 'Tom Smith', '555-0202'),
('patient-003', '1978-11-08', 'Male', 'B+', 'Pollen', 'Lisa Johnson', '555-0203'),
('patient-004', '1995-05-30', 'Female', 'AB-', 'Latex', 'David Davis', '555-0204'),
('patient-005', '1982-09-12', 'Male', 'A-', 'Shellfish', 'Sarah Wilson', '555-0205');

-- Insert sample doctors
INSERT INTO users (user_id, email, password, first_name, last_name, phone_number, role, is_active) VALUES
('doctor-001', 'dr.sarah.connor@hospital.com', 'hashed_password_6', 'Sarah', 'Connor', '555-1001', 'DOCTOR', true),
('doctor-002', 'dr.james.mitchell@hospital.com', 'hashed_password_7', 'James', 'Mitchell', '555-1002', 'DOCTOR', true),
('doctor-003', 'dr.maria.garcia@hospital.com', 'hashed_password_8', 'Maria', 'Garcia', '555-1003', 'DOCTOR', true),
('doctor-004', 'dr.david.chen@hospital.com', 'hashed_password_9', 'David', 'Chen', '555-1004', 'DOCTOR', true),
('doctor-005', 'dr.lisa.patel@hospital.com', 'hashed_password_10', 'Lisa', 'Patel', '555-1005', 'DOCTOR', true);

-- Insert doctor details
INSERT INTO doctors (user_id, specialization, license_number, years_of_experience, education, consultation_fee, consultation_hours_start, consultation_hours_end, rating, total_reviews) VALUES
('doctor-001', 'Cardiology', 'MD-CARD-12345', 15, 'Harvard Medical School, MD', '$200', '09:00', '17:00', 4.8, 127),
('doctor-002', 'Dermatology', 'MD-DERM-23456', 10, 'Johns Hopkins University, MD', '$150', '08:00', '16:00', 4.6, 89),
('doctor-003', 'Pediatrics', 'MD-PEDI-34567', 12, 'Stanford University, MD', '$180', '10:00', '18:00', 4.9, 156),
('doctor-004', 'Orthopedics', 'MD-ORTH-45678', 8, 'Yale School of Medicine, MD', '$220', '08:30', '17:30', 4.5, 73),
('doctor-005', 'Neurology', 'MD-NEUR-56789', 20, 'Mayo Clinic, MD, PhD', '$250', '09:00', '16:00', 4.9, 201);

-- Insert doctor availability (example: Dr. Sarah Connor's schedule)
INSERT INTO doctor_availability (doctor_id, day_of_week, start_time, end_time, is_available) VALUES
('doctor-001', 'MONDAY', '09:00:00', '17:00:00', true),
('doctor-001', 'TUESDAY', '09:00:00', '17:00:00', true),
('doctor-001', 'WEDNESDAY', '09:00:00', '17:00:00', true),
('doctor-001', 'THURSDAY', '09:00:00', '17:00:00', true),
('doctor-001', 'FRIDAY', '09:00:00', '17:00:00', true),
('doctor-002', 'MONDAY', '08:00:00', '16:00:00', true),
('doctor-002', 'WEDNESDAY', '08:00:00', '16:00:00', true),
('doctor-002', 'FRIDAY', '08:00:00', '16:00:00', true),
('doctor-003', 'TUESDAY', '10:00:00', '18:00:00', true),
('doctor-003', 'THURSDAY', '10:00:00', '18:00:00', true),
('doctor-003', 'SATURDAY', '10:00:00', '14:00:00', true);

-- Insert sample appointments
INSERT INTO appointments (appointment_id, patient_id, doctor_id, appointment_date_time, status, reason, notes) VALUES
('appt-001', 'patient-001', 'doctor-001', '2025-01-25 10:00:00', 'SCHEDULED', 'Routine checkup', 'Patient reports chest discomfort'),
('appt-002', 'patient-002', 'doctor-002', '2025-01-26 14:30:00', 'CONFIRMED', 'Skin rash consultation', 'Rash appeared 3 days ago'),
('appt-003', 'patient-003', 'doctor-003', '2025-01-27 11:00:00', 'SCHEDULED', 'Child vaccination', 'Annual vaccination for 5-year-old'),
('appt-004', 'patient-004', 'doctor-004', '2025-01-28 15:00:00', 'CONFIRMED', 'Knee pain', 'Pain after sports injury'),
('appt-005', 'patient-005', 'doctor-005', '2025-01-29 09:30:00', 'SCHEDULED', 'Headache consultation', 'Persistent headaches for 2 weeks'),
('appt-006', 'patient-001', 'doctor-001', '2025-01-15 10:00:00', 'COMPLETED', 'Follow-up', 'Post-surgery checkup'),
('appt-007', 'patient-002', 'doctor-003', '2025-01-18 13:00:00', 'COMPLETED', 'General consultation', NULL),
('appt-008', 'patient-003', 'doctor-002', '2025-01-20 16:00:00', 'CANCELLED', 'Skin consultation', 'Patient cancelled due to work');

-- Insert sample notifications
INSERT INTO notifications (user_id, appointment_id, message, notification_type, is_read) VALUES
('patient-001', 'appt-001', 'Your appointment with Dr. Sarah Connor is scheduled for Jan 25, 2025 at 10:00 AM', 'EMAIL', true),
('patient-002', 'appt-002', 'Dr. James Mitchell has confirmed your appointment for Jan 26, 2025', 'SMS', true),
('patient-003', 'appt-003', 'Reminder: Your appointment is tomorrow at 11:00 AM', 'EMAIL', false),
('patient-004', 'appt-004', 'Your appointment has been confirmed', 'EMAIL', false),
('doctor-001', 'appt-001', 'New appointment scheduled with John Doe', 'EMAIL', true);

-- Insert sample reviews
INSERT INTO reviews (appointment_id, patient_id, doctor_id, rating, comment) VALUES
('appt-006', 'patient-001', 'doctor-001', 5, 'Excellent doctor! Very thorough and caring.'),
('appt-007', 'patient-002', 'doctor-003', 5, 'Great with children. Highly recommend!'),
('appt-008', 'patient-003', 'doctor-002', 4, 'Professional and knowledgeable. Wait time was a bit long.');

-- Print summary
DO $$
BEGIN
    RAISE NOTICE 'Database seeded successfully!';
    RAISE NOTICE 'Created % users', (SELECT COUNT(*) FROM users);
    RAISE NOTICE 'Created % patients', (SELECT COUNT(*) FROM patients);
    RAISE NOTICE 'Created % doctors', (SELECT COUNT(*) FROM doctors);
    RAISE NOTICE 'Created % appointments', (SELECT COUNT(*) FROM appointments);
    RAISE NOTICE 'Created % notifications', (SELECT COUNT(*) FROM notifications);
    RAISE NOTICE 'Created % reviews', (SELECT COUNT(*) FROM reviews);
END $$;
