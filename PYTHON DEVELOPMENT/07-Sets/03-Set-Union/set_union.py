# Purpose: Combine unique items from two sets using union().
lab_a = {"Asha", "Ravi", "Kiran"}
lab_b = {"Kiran", "Meena", "Divya"}
all_students = lab_a.union(lab_b)

print("=== Set Union ===")
print("Lab A:", sorted(lab_a))
print("Lab B:", sorted(lab_b))
print("Union (All unique):", sorted(all_students))

# Expected Output:
# === Set Union ===
# Lab A: ['Asha', 'Kiran', 'Ravi']
# Lab B: ['Divya', 'Kiran', 'Meena']
# Union (All unique): ['Asha', 'Divya', 'Kiran', 'Meena', 'Ravi']
