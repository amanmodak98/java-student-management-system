-- Sample seed data
INSERT INTO student (id, first_name, last_name, date_of_birth, email, roll_number, course, created_at, updated_at)
VALUES
  (DEFAULT, 'Aman', 'Kumar', '2000-06-15', 'aman@example.com', 'RN-1001', 'Computer Science', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
  (DEFAULT, 'Sara', 'Lee', '2001-01-25', 'sara@example.com', 'RN-1002', 'Mathematics', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
  (DEFAULT, 'Omar', 'Ali', '1999-03-10', 'omar@example.com', 'RN-1003', 'Physics', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Marks for the students
INSERT INTO mark (id, subject, score, student_id)
VALUES
  (DEFAULT, 'Algorithms', 92, (SELECT id FROM student WHERE email='aman@example.com')),
  (DEFAULT, 'Databases', 88, (SELECT id FROM student WHERE email='aman@example.com')),
  (DEFAULT, 'Calculus', 77, (SELECT id FROM student WHERE email='sara@example.com')),
  (DEFAULT, 'Linear Algebra', 83, (SELECT id FROM student WHERE email='sara@example.com')),
  (DEFAULT, 'Optics', 69, (SELECT id FROM student WHERE email='omar@example.com')),
  (DEFAULT, 'Quantum Mechanics', 74, (SELECT id FROM student WHERE email='omar@example.com'));
