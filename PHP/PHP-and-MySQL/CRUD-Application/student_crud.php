<?php
// Purpose: Prepared-statement CRUD operations with structured browser output summary.
$host = getenv('DB_HOST') ?: 'localhost';
$user = getenv('DB_USER') ?: 'root';
$pass = getenv('DB_PASS') ?: '';
$name = getenv('DB_NAME') ?: 'college_db';

function createStudent($conn, $studentName, $marks) {
    $stmt = mysqli_prepare($conn, 'INSERT INTO students (name, marks) VALUES (?, ?)');
    mysqli_stmt_bind_param($stmt, 'si', $studentName, $marks);
    return mysqli_stmt_execute($stmt);
}

function readStudents($conn) {
    $result = mysqli_query($conn, 'SELECT id, name, marks FROM students ORDER BY id');
    return mysqli_fetch_all($result, MYSQLI_ASSOC);
}

function updateStudent($conn, $id, $marks) {
    $stmt = mysqli_prepare($conn, 'UPDATE students SET marks = ? WHERE id = ?');
    mysqli_stmt_bind_param($stmt, 'ii', $marks, $id);
    return mysqli_stmt_execute($stmt);
}

function deleteStudentRecord($conn, $id) {
    $stmt = mysqli_prepare($conn, 'DELETE FROM students WHERE id = ?');
    mysqli_stmt_bind_param($stmt, 'i', $id);
    return mysqli_stmt_execute($stmt);
}
?>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset=\"UTF-8\">
  <title>PHP MySQL CRUD Application</title>
</head>
<body>
  <h2>Student CRUD Operations (MySQLi Prepared Statements)</h2>
  <ul>
    <li><strong>CREATE:</strong> <code>createStudent($conn, 'Asha', 88)</code></li>
    <li><strong>READ:</strong> <code>readStudents($conn)</code></li>
    <li><strong>UPDATE:</strong> <code>updateStudent($conn, 1, 92)</code></li>
    <li><strong>DELETE:</strong> <code>deleteStudentRecord($conn, 1)</code></li>
  </ul>
</body>
</html>
