# Purpose: Import standard library math and datetime modules cleanly.
import math
from math import pow as power_of

radius = 7
area = math.pi * power_of(radius, 2)

print("=== Modules and Import Statements ===")
print("Square root of 64:", math.sqrt(64))
print("Circle area (r=7):", round(area, 2))

# Expected Output:
# === Modules and Import Statements ===
# Square root of 64: 8.0
# Circle area (r=7): 153.94
