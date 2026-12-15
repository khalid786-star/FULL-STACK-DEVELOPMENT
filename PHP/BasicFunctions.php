<?php
function calculateTotal($m1, $m2, $m3)
{
    return $m1 + $m2 + $m3;
}

$total = calculateTotal(82, 78, 90);
$average = $total / 3;

echo "Total Marks = $total\n";
echo "Average = " . number_format($average, 2) . "\n";
// Output: Total Marks = 250 / Average = 83.33
?>
