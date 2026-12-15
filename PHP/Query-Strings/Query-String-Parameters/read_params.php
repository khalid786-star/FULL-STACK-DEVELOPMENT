<?php
$course = trim($_GET['course'] ?? 'None');
echo 'Query parameter course = ' . htmlspecialchars($course, ENT_QUOTES, 'UTF-8');
?>
