# Purpose: Validate negative age by raising ValueError explicitly.
def verify_age(age):
    if age < 0:
        raise ValueError("Age cannot be negative")
    return f"Valid age: {age}"


print("=== Raising Exceptions ===")
try:
    print(verify_age(-3))
except ValueError as err:
    print("Caught raised error:", err)

# Expected Output:
# === Raising Exceptions ===
# Caught raised error: Age cannot be negative
