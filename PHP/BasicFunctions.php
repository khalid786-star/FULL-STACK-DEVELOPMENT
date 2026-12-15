<?php
function calculateTotal(int $m1, int $m2, int $m3): int
{
    return $m1 + $m2 + $m3;
}

$total = calculateTotal(82, 78, 90);
$average = $total / 3;

echo "Total Marks = $total
";
echo "Average = " . number_format($average, 2) . "
";
?>
