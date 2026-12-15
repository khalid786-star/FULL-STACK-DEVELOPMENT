-- Simple student enrollment join query for Full-Stack DB practice.
CREATE TABLE courses (
    course_id INTEGER PRIMARY KEY,
    course_name TEXT NOT NULL
);

CREATE TABLE enrollments (
    enroll_id INTEGER PRIMARY KEY,
    student_name TEXT NOT NULL,
    course_id INTEGER NOT NULL,
    FOREIGN KEY (course_id) REFERENCES courses(course_id)
);

INSERT INTO courses VALUES (1, 'Web Development'), (2, 'Java Programming');
INSERT INTO enrollments VALUES (1, 'Asha', 1), (2, 'Ravi', 2);

SELECT e.student_name, c.course_name
FROM enrollments e
INNER JOIN courses c ON e.course_id = c.course_id;
