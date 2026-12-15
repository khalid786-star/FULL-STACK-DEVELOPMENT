# Purpose: Handle common built-in ValueError and IndexError exceptions.
print("=== Built-in Exceptions ===")
try:
    number = int("abc")
except ValueError:
    print("Handled ValueError: cannot convert 'abc' to int")

try:
    items = [10, 20]
    print(items[5])
except IndexError:
    print("Handled IndexError: list index out of range")

# Expected Output:
# === Built-in Exceptions ===
# Handled ValueError: cannot convert 'abc' to int
# Handled IndexError: list index out of range
