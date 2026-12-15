# Purpose: Pass positional arguments to a function and display the result.
def add_numbers(first, second):
    total = first + second
    print(f"{first} + {second} = {total}")


print("=== Function Arguments ===")
add_numbers(18, 22)

# Expected Output:
# === Function Arguments ===
# 18 + 22 = 40
