<?php
// Purpose: Prepared statement INSERT helper with structured browser HTML demonstration.
function insertStudent($conn, $name, $branch) {
    $stmt = mysqli_prepare($conn, 'INSERT INTO students (name, branch) VALUES (?, ?)');
    if (!$stmt) return false;
    mysqli_stmt_bind_param($stmt, 'ss', $name, $branch);
    $ok = mysqli_stmt_execute($stmt);
    mysqli_stmt_close($stmt);
    return $ok;
}
?>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset=\"UTF-8\">
  <title>PHP MySQL Insert Record</title>
</head>
<body>
  <h2>Inserting Student Record (Prepared Statement)</h2>
  <p>Uses <code>mysqli_prepare()</code> with bound parameters <code>('ss', $name, $branch)</code> to safely insert new rows.</p>
  <p><strong>Sample Output:</strong> Inserted student <em>Asha (CSE)</em> into <code>students</code>.</p>
</body>
</html>
