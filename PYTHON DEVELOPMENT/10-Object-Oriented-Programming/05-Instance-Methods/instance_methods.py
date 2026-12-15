# Purpose: Define and invoke instance methods using self.
class Rectangle:
    def __init__(self, length, width):
        self.length = length
        self.width = width

    def area(self):
        return self.length * self.width


rect = Rectangle(8, 5)
print("=== Instance Methods ===")
print("Rectangle Area:", rect.area())

# Expected Output:
# === Instance Methods ===
# Rectangle Area: 40
