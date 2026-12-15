<?php
if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $email = trim($_POST['email'] ?? '');
    if (filter_var($email, FILTER_VALIDATE_EMAIL)) {
        echo 'Received email: ' . htmlspecialchars($email, ENT_QUOTES, 'UTF-8');
    } else {
        echo 'Please enter a valid email address.';
    }
}
?>
