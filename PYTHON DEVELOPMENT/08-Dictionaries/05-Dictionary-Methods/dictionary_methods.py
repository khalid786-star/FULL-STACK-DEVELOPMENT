# Purpose: Use keys(), values(), and items() to inspect a dictionary.
marks = {"Maths": 88, "Python": 94, "DBMS": 85}

print("=== Dictionary Methods ===")
print("Keys:", list(marks.keys()))
print("Values:", list(marks.values()))
for subject, score in marks.items():
    print(f"  {subject}: {score}")

# Expected Output:
# === Dictionary Methods ===
# Keys: ['Maths', 'Python', 'DBMS']
# Values: [88, 94, 85]
#   Maths: 88
#   Python: 94
#   DBMS: 85
