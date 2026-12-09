-- Create all the tables
CREATE TABLE roomInfo (
    name TEXT PRIMARY KEY,
    type TEXT NOT NULL,
    capacity INT NOT NULL
);

CREATE TABLE room (
    id SERIAL PRIMARY KEY,
    name TEXT UNIQUE NOT NULL REFERENCES roomInfo (name)
);

CREATE TABLE trainer (
    id SERIAL PRIMARY KEY
);

CREATE TABLE recurringAvailability (
    tid INT NOT NULL REFERENCES trainer (id),
    startDate DATE NOT NULL CHECK (startDate >= '2025-01-01'),  -- make sure all records are from after the club opened
    endDate DATE NOT NULL,
    weekday VARCHAR(9) NOT NULL CHECK (weekday IN ('Monday', 'Tuesday', 'Wednesday', 'Thursday', 'Friday', 'Saturday', 'Sunday')),
    startTime TIME NOT NULL CHECK (startTime >= '06:00' AND startTime < '18:00'),   -- make sure availability follows the club's hours of operation
    endTime TIME NOT NULL CHECK (endTime > '06:00' AND endTime <= '18:00'), -- make sure availability follows the club's hours of operation
    PRIMARY KEY (tid, startDate, endDate, weekday, startTime, endTime),
    CHECK (startDate < endDate),
    CHECK (startTime < endTime)
);

CREATE TABLE oneTimeAvailability (
    tid INT NOT NULL REFERENCES trainer (id),
    date DATE NOT NULL CHECK (date >= '2025-01-01'),    -- make sure all records are from after the club opened
    startTime TIME NOT NULL CHECK (startTime >= '06:00' AND startTime < '18:00'),   -- make sure availability follows the club's hours of operation
    endTime TIME NOT NULL CHECK (endTime > '06:00' AND endTime <= '18:00'), -- make sure availability follows the club's hours of operation
    PRIMARY KEY (tid, date, startTime, endTime),
    CHECK (startTime < endTime)
);

CREATE TABLE class (
    id SERIAL PRIMARY KEY,
    name TEXT NOT NULL,
    capacity INT NOT NULL,
    date DATE NOT NULL CHECK (date >= '2025-01-01'),    -- make sure all records are from after the club opened
    startTime TIME NOT NULL CHECK (startTime >= '06:00' AND startTime < '18:00'),    -- make sure availability follows the club's hours of operation
    endTime TIME NOT NULL CHECK (endTime > '06:00' AND endTime <= '18:00'),  -- make sure availability follows the club's hours of operation
    rid INT NOT NULL REFERENCES room (id),
    CHECK (startTime < endTime)
);

CREATE TABLE assigned (
    tid INT NOT NULL REFERENCES trainer (id),
    cid INT NOT NULL REFERENCES class (id),
    PRIMARY KEY (tid, cid)
);

CREATE TABLE memberInfo (
    email TEXT PRIMARY KEY,
    firstName TEXT NOT NULL,
    lastName TEXT NOT NULL,
    dob DATE NOT NULL CHECK (dob <= CURRENT_DATE),  -- ensure the dob is valid
    gender TEXT NOT NULL
);

CREATE TABLE member (
    id SERIAL PRIMARY KEY,
    email TEXT UNIQUE NOT NULL REFERENCES memberInfo (email) ON UPDATE CASCADE
);

CREATE TABLE registered (
    cid INT NOT NULL REFERENCES class (id),
    mid INT NOT NULL REFERENCES member (id),
    PRIMARY KEY (cid, mid)
);

CREATE TABLE fitnessGoal (
    mid INT NOT NULL REFERENCES member (id),
    goalType TEXT NOT NULL,
    targetValue TEXT NOT NULL,
    PRIMARY KEY (mid, goalType)
);

CREATE TABLE healthMetric (
    mid INT NOT NULL REFERENCES member (id),
    date DATE NOT NULL DEFAULT CURRENT_DATE CHECK (date >= '2025-01-01' AND date <= CURRENT_DATE),   -- make sure records can't be made for before the club was opened or a future date
    time TIME NOT NULL DEFAULT CURRENT_TIME,
    height FLOAT,
    weight FLOAT,
    heartRate INT,
    PRIMARY KEY (mid, date, time),
    CHECK (date < CURRENT_DATE OR time <= CURRENT_TIME),    -- make sure records can't be made for a future time
    CHECK (height IS NOT NULL OR weight IS NOT NULL OR heartRate IS NOT NULL)
);

-- Create a view for available classes
CREATE VIEW availableClasses AS
SELECT DISTINCT(class.id) 
FROM class LEFT OUTER JOIN registered reg1 ON class.id = reg1.cid 
WHERE class.capacity > (
	SELECT COUNT(*) FROM registered reg2 WHERE reg1.cid = reg2.cid
);

-- Create an index for member ids
CREATE INDEX mid_index
ON member (id);