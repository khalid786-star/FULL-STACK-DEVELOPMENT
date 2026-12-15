<?php
// Topic 05: Handling select dropdown and radio inputs safely
$branch = trim($_POST['branch'] ?? 'CSE');
echo 'Selected branch: ' . htmlspecialchars($branch, ENT_QUOTES, 'UTF-8');
?>
