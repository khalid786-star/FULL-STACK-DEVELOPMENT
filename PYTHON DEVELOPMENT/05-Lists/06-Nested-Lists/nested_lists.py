# Purpose: Store and traverse a 2D matrix represented as nested lists.
matrix = [
    [1, 2, 3],
    [4, 5, 6]
]

print("=== Nested Lists (2D Matrix) ===")
for row in matrix:
    print("Row:", row)
print("Element [1][2]:", matrix[1][2])

# Expected Output:
# === Nested Lists (2D Matrix) ===
# Row: [1, 2, 3]
# Row: [4, 5, 6]
# Element [1][2]: 6
