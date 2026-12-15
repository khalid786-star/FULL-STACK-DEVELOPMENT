<?php
// Safe database connection helper reading credentials from environment variables first.
$host = getenv('DB_HOST') ?: 'localhost';
$user = getenv('DB_USER') ?: 'root';
$pass = getenv('DB_PASS') ?: '';
$name = getenv('DB_NAME') ?: 'college_db';

$conn = mysqli_connect($host, $user, $pass, $name);

if (!$conn) {
    die('Database connection failed: ' . mysqli_connect_error());
}
?>
