# Purpose: Demonstrate catching a runtime division error safely (while keeping valid syntax).
# Note: A syntax error (like missing ':') prevents execution before running;
# a runtime error happens while valid syntax executes.

print("=== Syntax vs Runtime Errors ===")
try:
    result = 50 / 0
except ZeroDivisionError as err:
    print("Caught runtime error:", err)

# Expected Output:
# === Syntax vs Runtime Errors ===
# Caught runtime error: division by zero
