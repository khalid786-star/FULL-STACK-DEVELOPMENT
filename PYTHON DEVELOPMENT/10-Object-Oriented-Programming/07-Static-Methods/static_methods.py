# Purpose: Create a utility @staticmethod that does not depend on self or cls.
class MathHelper:
    @staticmethod
    def is_even(num):
        return num % 2 == 0


print("=== Static Methods ===")
print("Is 14 even?", MathHelper.is_even(14))
print("Is 9 even?", MathHelper.is_even(9))

# Expected Output:
# === Static Methods ===
# Is 14 even? True
# Is 9 even? False
