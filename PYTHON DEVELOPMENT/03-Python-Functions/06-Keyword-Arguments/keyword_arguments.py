# Purpose: Pass arguments by parameter name using keyword arguments.
def show_student(name, roll_no, semester):
    print(f"Name: {name} | Roll No: {roll_no} | Semester: {semester}")


print("=== Keyword Arguments ===")
show_student(semester=4, name="Divya", roll_no=108)

# Expected Output:
# === Keyword Arguments ===
# Name: Divya | Roll No: 108 | Semester: 4
