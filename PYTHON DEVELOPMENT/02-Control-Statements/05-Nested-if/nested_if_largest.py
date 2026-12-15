# Purpose: Find the largest of three numbers using nested if statements.
a = 24
b = 42
c = 19

if a >= b:
    if a >= c:
        largest = a
    else:
        largest = c
else:
    if b >= c:
        largest = b
    else:
        largest = c

print("=== Nested if Largest of Three ===")
print("Numbers:", a, b, c)
print("Largest Number:", largest)

# Expected Output:
# === Nested if Largest of Three ===
# Numbers: 24 42 19
# Largest Number: 42
