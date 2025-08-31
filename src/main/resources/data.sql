INSERT INTO patient (id, name, gender, mail, blood_group, created_at) VALUES
(1, 'Aarav Sharma', 'M', 'aarav.sharma@example.com', 'O_POSITIVE', CURRENT_DATE),
(2, 'Diya Patel', 'F', 'diya.patel@example.com', 'A_POSITIVE', CURRENT_DATE),
(3, 'Dishant Verma', 'M', 'dishant.verma@example.com', 'A_POSITIVE', CURRENT_DATE),
(4, 'Neha Iyer', 'F', 'neha.iyer@example.com', 'AB_POSITIVE', CURRENT_DATE),
(5, 'Kabir Singh', 'M', 'kabir.singh@example.com', 'O_POSITIVE', CURRENT_DATE);
--
-- Insert Doctors
INSERT INTO doctor (id, name, specialization, email, created_at)
VALUES
    (1, 'Dr. Rakesh Mehta', 'Cardiology', 'rakesh.mehta@example.com', CURRENT_DATE),
    (2, 'Dr. Sneha Kapoor', 'Dermatology', 'sneha.kapoor@example.com', CURRENT_DATE),
    (3, 'Dr. Arjun Nair', 'Orthopedics', 'arjun.nair@example.com', CURRENT_DATE);

---- Insert Appointments
--INSERT INTO appointment (id, appointment_time, reason, patint_id, doctor_id)
--VALUES
--  (1, '2025-07-01 10:30:00', 'General Checkup', 2, 1),
--  (2, '2025-07-02 11:00:00', 'Skin Rash', 2, 2),
--  (3, '2025-07-03 09:45:00', 'Knee Pain', 3, 3),
--  (4, '2025-07-04 14:00:00', 'Follow-up Visit', 1, 1),
--  (5, '2025-07-05 16:15:00', 'Consultation', 4, 1),
--  (6, '2025-07-06 08:30:00', 'Allergy Treatment', 5, 2);
