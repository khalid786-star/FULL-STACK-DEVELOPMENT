# Purpose: Place risky integer division inside a try block.
print("=== try Block ===")
numerator = 100
denominator = 5
try:
    quotient = numerator // denominator
    print(f"{numerator} // {denominator} = {quotient}")
except ZeroDivisionError:
    print("Cannot divide by zero")

# Expected Output:
# === try Block ===
# 100 // 5 = 20
