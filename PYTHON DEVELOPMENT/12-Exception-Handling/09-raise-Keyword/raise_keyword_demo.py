# Purpose: Demonstrate using the raise keyword when input marks exceed 100.
def set_marks(marks):
    if marks < 0 or marks > 100:
        raise ValueError("Marks must be between 0 and 100")
    return marks


print("=== raise Keyword ===")
try:
    set_marks(120)
except ValueError as err:
    print("Validation failed:", err)

# Expected Output:
# === raise Keyword ===
# Validation failed: Marks must be between 0 and 100
