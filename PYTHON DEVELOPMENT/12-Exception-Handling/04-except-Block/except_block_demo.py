# Purpose: Catch an exception cleanly in an except block.
marks = [80, 90]

print("=== except Block ===")
try:
    print(marks[4])
except IndexError as err:
    print("Caught in except block:", err)

# Expected Output:
# === except Block ===
# Caught in except block: list index out of range
