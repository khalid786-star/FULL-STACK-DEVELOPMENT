# Purpose: Run the else block only when no exception occurs in try.
print("=== try-except-else Block ===")
try:
    score = int("92")
except ValueError:
    print("Invalid marks")
else:
    print("Conversion succeeded! Marks =", score)

# Expected Output:
# === try-except-else Block ===
# Conversion succeeded! Marks = 92
