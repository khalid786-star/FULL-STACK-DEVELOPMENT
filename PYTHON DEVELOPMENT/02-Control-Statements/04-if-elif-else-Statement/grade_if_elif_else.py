# Purpose: Assign student grade using if-elif-else ladder.
marks = 78

if marks >= 90:
    grade = "A+"
elif marks >= 75:
    grade = "A"
elif marks >= 60:
    grade = "B"
elif marks >= 35:
    grade = "C"
else:
    grade = "Fail"

print("=== Grade Calculator (if-elif-else) ===")
print("Marks:", marks)
print("Grade:", grade)

# Expected Output:
# === Grade Calculator (if-elif-else) ===
# Marks: 78
# Grade: A
