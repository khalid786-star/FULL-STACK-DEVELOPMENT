# Purpose: Define a basic Student class and create an object instance.
class Student:
    college = "Diploma Polytechnic"

    def show(self, name, branch):
        print(f"Name: {name} | Branch: {branch} | College: {self.college}")


print("=== Classes and Objects ===")
s1 = Student()
s1.show("Khalid", "CSE")

# Expected Output:
# === Classes and Objects ===
# Name: Khalid | Branch: CSE | College: Diploma Polytechnic
