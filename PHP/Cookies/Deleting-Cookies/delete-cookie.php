<?php
// Expire the cookie by setting its expiration timestamp in the past.
setcookie('student_theme', '', time() - 3600, '/');
echo "Cookie 'student_theme' deleted.";
?>
