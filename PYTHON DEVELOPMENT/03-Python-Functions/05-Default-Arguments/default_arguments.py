# Purpose: Demonstrate default parameter values in Python functions.
def greet_student(name, branch="CSE"):
    print(f"Hello {name}, Branch: {branch}")


print("=== Default Arguments ===")
greet_student("Meena")
greet_student("Arun", "ECE")

# Expected Output:
# === Default Arguments ===
# Hello Meena, Branch: CSE
# Hello Arun, Branch: ECE
