-- Clean up existing null data to allow foreign key constraints
-- Run these commands in MySQL before restarting the application

USE Hospital;

-- Delete appointment records with null foreign keys
DELETE FROM appointment WHERE patient_id IS NULL OR doctor_id IS NULL;

-- Delete bill records with null foreign keys  
DELETE FROM bill WHERE patient_id IS NULL;

-- Optional: If you want to see what will be deleted first
-- SELECT * FROM appointment WHERE patient_id IS NULL OR doctor_id IS NULL;
-- SELECT * FROM bill WHERE patient_id IS NULL;
