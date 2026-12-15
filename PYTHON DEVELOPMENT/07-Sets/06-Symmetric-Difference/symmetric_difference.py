# Purpose: Find items present in either set but not in both.
set_a = {1, 2, 3, 4}
set_b = {3, 4, 5, 6}
result = set_a.symmetric_difference(set_b)

print("=== Symmetric Difference ===")
print("Symmetric Difference:", sorted(result))

# Expected Output:
# === Symmetric Difference ===
# Symmetric Difference: [1, 2, 5, 6]
