<?php
function listStudents($conn): array {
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
?>
