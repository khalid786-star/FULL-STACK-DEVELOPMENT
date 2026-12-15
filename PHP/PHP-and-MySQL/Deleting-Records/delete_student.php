<?php
// Prepared statement example for deleting one student safely by roll number.
function deleteStudent($conn, int $rollNo): bool {
    $stmt = mysqli_prepare($conn, 'DELETE FROM students WHERE roll_no = ?');
    if (!$stmt) return false;
    mysqli_stmt_bind_param($stmt, 'i', $rollNo);
    $ok = mysqli_stmt_execute($stmt);
    mysqli_stmt_close($stmt);
    return $ok;
}
?>
