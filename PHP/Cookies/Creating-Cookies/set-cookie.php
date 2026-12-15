<?php
// Store a user preference cookie for 1 hour (HttpOnly enabled).
setcookie('student_theme', 'light', time() + 3600, '/', '', false, true);
echo "Cookie 'student_theme' has been configured.";
?>
