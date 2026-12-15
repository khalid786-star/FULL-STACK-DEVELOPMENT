# Purpose: Share a class variable across all instances of a class.
class Student:
    department = "Computer Engineering"  # Shared class variable

    def __init__(self, name):
        self.name = name


s1 = Student("Kiran")
s2 = Student("Divya")

print("=== Class Variables ===")
print(s1.name, "->", s1.department)
print(s2.name, "->", s2.department)

# Expected Output:
# === Class Variables ===
# Kiran -> Computer Engineering
# Divya -> Computer Engineering
