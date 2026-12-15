<?php
$host = getenv('DB_HOST') ?: 'localhost';
$user = getenv('DB_USER') ?: 'root';
$pass = getenv('DB_PASS') ?: '';
$name = getenv('DB_NAME') ?: 'college_db';

$conn = mysqli_connect($host, $user, $pass, $name);
if (!$conn) {
    die('Connection error: ' . mysqli_connect_error());
}
echo 'Connected successfully';
mysqli_close($conn);
?>
