# Purpose: Add and remove items in a Python set using add() and discard().
skills = {"HTML", "CSS"}
skills.add("Python")
skills.discard("CSS")

print("=== Add and Remove Set Elements ===")
print("Updated set:", sorted(skills))

# Expected Output:
# === Add and Remove Set Elements ===
# Updated set: ['HTML', 'Python']
