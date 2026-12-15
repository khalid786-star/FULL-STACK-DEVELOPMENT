<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset=\"UTF-8\">
  <title>HTML + PHP Form</title>
</head>
<body>
  <form method="post" action="">
    Name: <input type="text" name="name" required>
    <button type="submit">Greet</button>
  </form>
  <?php
  if ($_SERVER['REQUEST_METHOD'] === 'POST' && isset($_POST['name'])) {
      echo '<p>Hello, ' . htmlspecialchars(trim($_POST['name']), ENT_QUOTES, 'UTF-8') . '</p>';
  }
  ?>
</body>
</html>
