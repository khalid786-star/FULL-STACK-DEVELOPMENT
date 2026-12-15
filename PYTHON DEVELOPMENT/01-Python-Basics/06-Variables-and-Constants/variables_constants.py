# Purpose: Demonstrate dynamic variables and uppercase constant naming convention.
MAX_MARKS = 100
student_name = "Rahul"
subject_marks = 86

percentage = (subject_marks / MAX_MARKS) * 100

print("=== Variables and Constants ===")
print("Student:", student_name)
print("Marks:", subject_marks, "out of", MAX_MARKS)
print("Percentage:", percentage, "%")

# Expected Output:
# === Variables and Constants ===
# Student: Rahul
# Marks: 86 out of 100
# Percentage: 86.0 %
