# Purpose: Return a computed factorial value from a function.
def factorial(n):
    result = 1
    for i in range(1, n + 1):
        result *= i
    return result


print("=== Return Statement ===")
fact_5 = factorial(5)
print("Factorial of 5 =", fact_5)

# Expected Output:
# === Return Statement ===
# Factorial of 5 = 120
