# Purpose: Call a user-defined function multiple times with different values.
def print_square(number):
    print(f"Square of {number} = {number * number}")


print("=== Calling Functions ===")
print_square(4)
print_square(7)

# Expected Output:
# === Calling Functions ===
# Square of 4 = 16
# Square of 7 = 49
