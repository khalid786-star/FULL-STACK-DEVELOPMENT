<?php
// Purpose: Query student records safely and render an HTML result table.
function listStudents($conn) {
    $rows = [];
    $result = mysqli_query($conn, 'SELECT roll_no, name, branch FROM students ORDER BY roll_no');
    if ($result) {
        while ($row = mysqli_fetch_assoc($result)) {
            $rows[] = $row;
        }
        mysqli_free_result($result);
    }
    return $rows;
}

$sampleRows = [
    ['roll_no' => 101, 'name' => 'Asha', 'branch' => 'CSE'],
    ['roll_no' => 102, 'name' => 'Ravi', 'branch' => 'ECE'],
];
?>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset=\"UTF-8\">
  <title>PHP MySQL Retrieve Records</title>
</head>
<body>
  <h2>Retrieved Student Records</h2>
  <table border="1" cellpadding="6" cellspacing="0">
    <tr><th>Roll No</th><th>Name</th><th>Branch</th></tr>
    <?php foreach ($sampleRows as $row): ?>
      <tr>
        <td><?php echo htmlspecialchars((string)$row['roll_no'], ENT_QUOTES, 'UTF-8'); ?></td>
        <td><?php echo htmlspecialchars($row['name'], ENT_QUOTES, 'UTF-8'); ?></td>
        <td><?php echo htmlspecialchars($row['branch'], ENT_QUOTES, 'UTF-8'); ?></td>
      </tr>
    <?php endforeach; ?>
  </table>
</body>
</html>
