# Purpose: Initialize object attributes automatically using __init__().
class Book:
    def __init__(self, title, price):
        self.title = title
        self.price = price

    def display(self):
        print(f"Book: {self.title} | Price: Rs.{self.price}")


print("=== Constructors (__init__) ===")
b1 = Book("Python Programming", 320)
b1.display()

# Expected Output:
# === Constructors (__init__) ===
# Book: Python Programming | Price: Rs.320
