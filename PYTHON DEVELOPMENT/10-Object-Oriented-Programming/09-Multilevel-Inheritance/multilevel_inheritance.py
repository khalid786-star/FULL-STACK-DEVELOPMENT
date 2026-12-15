# Purpose: Demonstrate three-level inheritance (Grandparent -> Parent -> Child).
class College:
    def college_info(self):
        print("College: Government Polytechnic")


class Department(College):
    def dept_info(self):
        print("Department: CSE")


class Student(Department):
    def student_info(self):
        print("Student: Imran")


print("=== Multilevel Inheritance ===")
stu = Student()
stu.college_info()
stu.dept_info()
stu.student_info()

# Expected Output:
# === Multilevel Inheritance ===
# College: Government Polytechnic
# Department: CSE
# Student: Imran
