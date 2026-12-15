<?php
// Prepared statement example for inserting a student record safely.
function insertStudent($conn, string $name, string $branch): bool {
    $stmt = mysqli_prepare($conn, 'INSERT INTO students (name, branch) VALUES (?, ?)');
    if (!$stmt) return false;
    mysqli_stmt_bind_param($stmt, 'ss', $name, $branch);
    $ok = mysqli_stmt_execute($stmt);
    mysqli_stmt_close($stmt);
    return $ok;
}
?>
