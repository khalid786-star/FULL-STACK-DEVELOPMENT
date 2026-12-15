# Purpose: Calculate the sum of first N natural numbers using a while loop.
n = 5
i = 1
total = 0

while i <= n:
    total += i
    i += 1

print("=== while Loop Sum ===")
print("N =", n)
print("Sum of 1 to 5 =", total)

# Expected Output:
# === while Loop Sum ===
# N = 5
# Sum of 1 to 5 = 15
