-- CSC584 Individual Assignment 2 - database.sql
-- Database : StudentProfilesDB

CREATE TABLE Profile (
    studentID    VARCHAR(20)  PRIMARY KEY,
    name         VARCHAR(100) NOT NULL,
    programme    VARCHAR(100) NOT NULL,
    email        VARCHAR(100) NOT NULL,
    hobbies      VARCHAR(255),
    introduction VARCHAR(500)
);

-- Sample record (optional)
INSERT INTO Profile (studentID, name, programme, email, hobbies, introduction)
VALUES ('2026138509', 'Muhammad Danial Hakimi', 'CS240', 'student@gmail.com',
        'Gaming, Music, Coding', 'I love subject CSC584.');