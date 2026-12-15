<?php
// Topic 04: Basic form field validation before processing
$student = trim($_POST['student'] ?? '');
if ($student === '') {
    echo 'Name cannot be empty.';
} else {
    echo 'Validated: ' . htmlspecialchars($student, ENT_QUOTES, 'UTF-8');
}
?>
