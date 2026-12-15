<?php
if (isset($_GET['topic'])) {
    $topic = trim($_GET['topic']);
    echo 'Topic searched: ' . htmlspecialchars($topic, ENT_QUOTES, 'UTF-8');
}
?>
