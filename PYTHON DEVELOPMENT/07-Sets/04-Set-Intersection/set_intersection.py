# Purpose: Find common elements between two sets using intersection().
java_club = {"Asha", "Ravi", "Imran"}
python_club = {"Ravi", "Imran", "Priya"}
common = java_club.intersection(python_club)

print("=== Set Intersection ===")
print("Students in both clubs:", sorted(common))

# Expected Output:
# === Set Intersection ===
# Students in both clubs: ['Imran', 'Ravi']
