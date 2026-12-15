<?php
// Purpose: Prepared statement DELETE helper with structured browser HTML output.
function deleteStudent($conn, $rollNo) {
    $stmt = mysqli_prepare($conn, 'DELETE FROM students WHERE roll_no = ?');
    if (!$stmt) return false;
    mysqli_stmt_bind_param($stmt, 'i', $rollNo);
    $ok = mysqli_stmt_execute($stmt);
    mysqli_stmt_close($stmt);
    return $ok;
}
?>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset=\"UTF-8\">
  <title>PHP MySQL Delete Record</title>
</head>
<body>
  <h2>Deleting Student Record (Prepared Statement)</h2>
  <p>Uses <code>mysqli_prepare()</code> with <code>DELETE FROM students WHERE roll_no = ?</code>.</p>
  <p><strong>Sample Output:</strong> Deleted student record for Roll No <code>105</code> safely.</p>
</body>
</html>
