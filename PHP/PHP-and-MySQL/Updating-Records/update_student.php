<?php
// Purpose: Prepared statement UPDATE helper with structured browser HTML output.
function updateStudentBranch($conn, $rollNo, $branch) {
    $stmt = mysqli_prepare($conn, 'UPDATE students SET branch = ? WHERE roll_no = ?');
    if (!$stmt) return false;
    mysqli_stmt_bind_param($stmt, 'si', $branch, $rollNo);
    $ok = mysqli_stmt_execute($stmt);
    mysqli_stmt_close($stmt);
    return $ok;
}
?>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset=\"UTF-8\">
  <title>PHP MySQL Update Record</title>
</head>
<body>
  <h2>Updating Student Record (Prepared Statement)</h2>
  <p>Uses <code>mysqli_prepare()</code> with <code>UPDATE students SET branch = ? WHERE roll_no = ?</code>.</p>
  <p><strong>Sample Output:</strong> Updated Roll No <code>102</code> branch to <em>CSE</em>.</p>
</body>
</html>
