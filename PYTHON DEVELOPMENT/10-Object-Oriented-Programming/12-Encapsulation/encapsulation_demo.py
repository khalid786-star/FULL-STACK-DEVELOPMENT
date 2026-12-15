# Purpose: Protect balance state with getter/setter-style deposit method.
class BankAccount:
    def __init__(self, initial_balance):
        self._balance = initial_balance

    def deposit(self, amount):
        if amount > 0:
            self._balance += amount

    def get_balance(self):
        return self._balance


acc = BankAccount(1000)
acc.deposit(500)
print("=== Encapsulation ===")
print("Updated Balance:", acc.get_balance())

# Expected Output:
# === Encapsulation ===
# Updated Balance: 1500
