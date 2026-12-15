# Purpose: Show that instance variables store separate state per object.
class Account:
    def __init__(self, holder, balance):
        self.holder = holder
        self.balance = balance


a1 = Account("Asha", 1500)
a2 = Account("Ravi", 2800)

print("=== Instance Variables ===")
print(a1.holder, "Balance:", a1.balance)
print(a2.holder, "Balance:", a2.balance)

# Expected Output:
# === Instance Variables ===
# Asha Balance: 1500
# Ravi Balance: 2800
