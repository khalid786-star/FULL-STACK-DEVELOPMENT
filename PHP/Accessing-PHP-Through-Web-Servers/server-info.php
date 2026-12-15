<?php
echo "Server Software: " . htmlspecialchars($_SERVER['SERVER_SOFTWARE'] ?? 'CLI', ENT_QUOTES, 'UTF-8') . "\n";
?>
