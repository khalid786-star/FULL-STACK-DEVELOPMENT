<?php
session_start();
$_SESSION['student'] = 'Khalid';
echo 'Session created for ' . htmlspecialchars($_SESSION['student'], ENT_QUOTES, 'UTF-8');
?>
