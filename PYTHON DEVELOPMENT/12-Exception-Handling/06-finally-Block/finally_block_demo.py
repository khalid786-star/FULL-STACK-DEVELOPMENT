# Purpose: Ensure cleanup code in finally always runs whether an error happens or not.
print("=== finally Block ===")
try:
    val = 20 / 0
except ZeroDivisionError:
    print("Error handled: zero division")
finally:
    print("Finally block always executes!")

# Expected Output:
# === finally Block ===
# Error handled: zero division
# Finally block always executes!
