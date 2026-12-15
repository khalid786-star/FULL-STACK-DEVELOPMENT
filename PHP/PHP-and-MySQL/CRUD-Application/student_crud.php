<?php
$host = getenv('DB_HOST') ?: 'localhost';
$user = getenv('DB_USER') ?: 'root';
$pass = getenv('DB_PASS') ?: '';
$name = getenv('DB_NAME') ?: 'college_db';

function createStudent(mysqli $conn, string $studentName, int $marks): bool
{
    $stmt = mysqli_prepare($conn, 'INSERT INTO students (name, marks) VALUES (?, ?)');
    mysqli_stmt_bind_param($stmt, 'si', $studentName, $marks);
    return mysqli_stmt_execute($stmt);
}

function readStudents(mysqli $conn): array
{
    $result = mysqli_query($conn, 'SELECT id, name, marks FROM students ORDER BY id');
    return mysqli_fetch_all($result, MYSQLI_ASSOC);
}

function updateStudent(mysqli $conn, int $id, int $marks): bool
{
    $stmt = mysqli_prepare($conn, 'UPDATE students SET marks = ? WHERE id = ?');
    mysqli_stmt_bind_param($stmt, 'ii', $marks, $id);
    return mysqli_stmt_execute($stmt);
}

function deleteStudent(mysqli $conn, int $id): bool
{
    $stmt = mysqli_prepare($conn, 'DELETE FROM students WHERE id = ?');
    mysqli_stmt_bind_param($stmt, 'i', $id);
    return mysqli_stmt_execute($stmt);
}

echo "CRUD example defines mysqli_prepare() helpers for CREATE, READ, UPDATE, and DELETE.";
?>
