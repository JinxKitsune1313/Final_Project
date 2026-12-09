-- Create sample data to populate every table
INSERT INTO roomInfo (name, type, capacity)
VALUES
    ('Fitness Hall A', 'Studio', 25),
    ('Fitness Hall B', 'Studio', 30),
    ('Zen Zone', 'Yoga Studio', 15),
    ('Weights Room', 'Training Room', 20),
    ('Spinning Hall', 'Training Room', 25);

INSERT INTO room (name)
VALUES
    ('Fitness Hall A'),
    ('Fitness Hall B'),
    ('Zen Zone'),
    ('Weights Room'),
    ('Spinning Hall');

INSERT INTO trainer (id)
VALUES
    (DEFAULT),
    (DEFAULT),
    (DEFAULT),
    (DEFAULT),
    (DEFAULT);

INSERT INTO recurringAvailability (tid, startDate, endDate, weekday, startTime, endTime)
VALUES
    (1, '2026-12-01', '2026-12-31', 'Tuesday', '16:00', '18:00'),
    (2, '2026-10-14', '2028-01-01', 'Friday', '09:00', '13:00'),
    (2, '2026-07-01', '2026-08-08', 'Monday', '12:00', '15:00'),
    (3, '2026-01-01', '2026-12-31', 'Wednesday', '06:00', '14:00'),
    (5, '2025-03-15', '2027-03-15', 'Tuesday', '09:00', '17:00');

INSERT INTO oneTimeAvailability (tid, date, startTime, endTime)
VALUES
    (1, '2026-08-09', '15:30', '17:30'),
    (3, '2026-12-23', '15:00', '16:45'),
    (4, '2026-12-30', '16:00', '17:00'),
    (4, '2027-01-12', '07:00', '12:00'),
    (5, '2026-12-18', '09:15', '14:00');

INSERT INTO class (name, capacity, date, startTime, endTime, rid)
VALUES
    ('Beginner Yoga', 10, '2026-12-01', '16:00', '17:00', 3),
    ('Cardio Pump-Up', 20, '2027-01-12', '08:00', '08:30', 4),
    ('Beginner Yoga', 10, '2026-12-23', '15:45', '16:45', 3),
    ('Karate', 26, '2026-12-18', '09:30', '10:30', 2),
    ('High-Intensity Spinning', 25, '2027-03-15', '12:00', '13:00', 5);

INSERT INTO assigned (tid, cid)
VALUES
    (1, 1),
    (4, 2),
    (3, 3),
    (2, 4),
    (5, 4),
    (5, 5);

INSERT INTO memberInfo (email, firstName, lastName, dob, gender)
VALUES
    ('oobeliskoberon@email.com', 'Oobelisk', 'Oberon', '2020-04-13', 'Man'),
    ('acebiscotti@email.com', 'Ace', 'Biscotti', '1998-08-19', 'Man'),
    ('acevisconti@email.com', 'Ace', 'Visconti', '2003-10-07', 'Man'),
    ('neakarlsson@email.com', 'Nea', 'Karlsson', '1998-08-19', 'Woman'),
    ('mabelpines@email.com', 'Mabel', 'Pines', '2010-09-17', 'Woman');

INSERT INTO member (email)
VALUES
    ('oobeliskoberon@email.com'),
    ('acebiscotti@email.com'),
    ('acevisconti@email.com'),
    ('neakarlsson@email.com'),
    ('mabelpines@email.com');

INSERT INTO registered (cid, mid)
VALUES
    (2, 1),
    (3, 2),
    (4, 1),
    (4, 5),
    (5, 4);

INSERT INTO fitnessGoal (mid, goalType, targetValue)
VALUES
    (1, 'Target weight', '70kg'),
    (2, 'Target weight', '60kg'),
    (2, 'Resting heart rate', '80bpm'),
    (3, 'Resting heart rate', '85bpm'),
    (5, 'Target height', '170cm');

INSERT INTO healthMetric (mid, date, time, height, weight, heartRate)
VALUES
    (1, '2026-12-07', '08:03', 164, 74.2, 105),
    (2, '2026-11-26', '13:09', NULL, 72.8, NULL),
    (2, '2026-11-29', '09:57', NULL, 65, 96),
    (2, '2026-11-29', '14:28', NULL, 64.7, 92),
    (5, '2026-12-03', '16:42', 154, NULL, NULL);