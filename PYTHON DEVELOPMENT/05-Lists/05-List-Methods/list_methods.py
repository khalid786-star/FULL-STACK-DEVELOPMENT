# Purpose: Demonstrate append(), insert(), remove(), pop(), and sort() on lists.
scores = [78, 65, 90]
print("=== List Methods ===")
print("Initial:", scores)

scores.append(84)
scores.insert(1, 72)
scores.remove(65)
scores.sort()

print("Sorted final scores:", scores)
print("Highest score (pop):", scores.pop())

# Expected Output:
# === List Methods ===
# Initial: [78, 65, 90]
# Sorted final scores: [72, 78, 84, 90]
# Highest score (pop): 90
