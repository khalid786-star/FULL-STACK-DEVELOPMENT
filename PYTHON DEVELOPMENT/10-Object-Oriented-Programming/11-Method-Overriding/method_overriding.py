# Purpose: Override a parent class method in a child class.
class Shape:
    def draw(self):
        print("Drawing a generic shape")


class Circle(Shape):
    def draw(self):
        print("Drawing a Circle")


print("=== Method Overriding ===")
c = Circle()
c.draw()

# Expected Output:
# === Method Overriding ===
# Drawing a Circle
