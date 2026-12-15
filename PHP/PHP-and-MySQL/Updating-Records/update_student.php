<?php
function updateStudentBranch($conn, int $rollNo, string $branch): bool {
    $stmt = mysqli_prepare($conn, 'UPDATE students SET branch = ? WHERE roll_no = ?');
    if (!$stmt) return false;
    mysqli_stmt_bind_param($stmt, 'si', $branch, $rollNo);
    $ok = mysqli_stmt_execute($stmt);
    mysqli_stmt_close($stmt);
    return $ok;
}
?>
