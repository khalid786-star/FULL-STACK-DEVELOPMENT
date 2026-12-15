# Purpose: Display core Python built-in data types and their runtime classes.
roll_no = 60
cgpa = 8.75
branch = "CSE"
is_active = True
subjects = ["Python", "Java", "DBMS"]

print("=== Built-in Data Types ===")
print("roll_no:", roll_no, "->", type(roll_no).__name__)
print("cgpa:", cgpa, "->", type(cgpa).__name__)
print("branch:", branch, "->", type(branch).__name__)
print("is_active:", is_active, "->", type(is_active).__name__)
print("subjects:", subjects, "->", type(subjects).__name__)

# Expected Output:
# === Built-in Data Types ===
# roll_no: 60 -> int
# cgpa: 8.75 -> float
# branch: CSE -> str
# is_active: True -> bool
# subjects: ['Python', 'Java', 'DBMS'] -> list
