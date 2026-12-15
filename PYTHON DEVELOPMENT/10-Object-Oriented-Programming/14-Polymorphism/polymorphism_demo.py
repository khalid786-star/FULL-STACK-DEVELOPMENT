# Purpose: Call the same method name across two different classes cleanly.
class Dog:
    def speak(self):
        return "Bark"


class Cat:
    def speak(self):
        return "Meow"


print("=== Polymorphism ===")
for animal in (Dog(), Cat()):
    print(type(animal).__name__, "says:", animal.speak())

# Expected Output:
# === Polymorphism ===
# Dog says: Bark
# Cat says: Meow
