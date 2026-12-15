# Purpose: Modify class state using the @classmethod decorator and cls.
class Course:
    college_name = "Polytechnic Institute"

    @classmethod
    def change_college(cls, new_name):
        cls.college_name = new_name


print("=== Class Methods ===")
print("Before:", Course.college_name)
Course.change_college("Govt Polytechnic CSE")
print("After:", Course.college_name)

# Expected Output:
# === Class Methods ===
# Before: Polytechnic Institute
# After: Govt Polytechnic CSE
