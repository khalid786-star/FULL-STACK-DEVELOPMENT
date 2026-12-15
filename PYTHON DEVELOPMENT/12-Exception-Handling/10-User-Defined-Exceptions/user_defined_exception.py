# Purpose: Define and raise a custom exception class inheriting from Exception.
class InsufficientBalanceError(Exception):
    pass


def withdraw(balance, amount):
    if amount > balance:
        raise InsufficientBalanceError("Insufficient account balance")
    return balance - amount


print("=== User-Defined Exception ===")
try:
    withdraw(500, 900)
except InsufficientBalanceError as err:
    print("Custom exception caught:", err)

# Expected Output:
# === User-Defined Exception ===
# Custom exception caught: Insufficient account balance
