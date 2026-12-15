# Purpose: Inherit properties and methods from one parent class to one child class.
class Person:
    def __init__(self, name):
        self.name = name


class Student(Person):
    def __init__(self, name, roll_no):
        super().__init__(name)
        self.roll_no = roll_no

    def show(self):
        print(f"Student: {self.name} (Roll No: {self.roll_no})")


print("=== Single Inheritance ===")
s = Student("Meena", 104)
s.show()

# Expected Output:
# === Single Inheritance ===
# Student: Meena (Roll No: 104)
