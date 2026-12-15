# Purpose: Create typed integer arrays using Python's built-in array module.
import array

marks = array.array("i", [75, 82, 90, 68])

print("=== Array Creation ===")
print("Type code:", marks.typecode)
print("Array elements:", marks.tolist())

# Expected Output:
# === Array Creation ===
# Type code: i
# Array elements: [75, 82, 90, 68]
