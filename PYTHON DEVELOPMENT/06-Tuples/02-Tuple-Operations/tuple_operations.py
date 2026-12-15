# Purpose: Demonstrate tuple concatenation, count(), index(), and membership.
t1 = (10, 20, 30)
t2 = (20, 40)
combined = t1 + t2

print("=== Tuple Operations ===")
print("Combined:", combined)
print("Count of 20:", combined.count(20))
print("Index of 30:", combined.index(30))
print("Is 40 present:", 40 in combined)

# Expected Output:
# === Tuple Operations ===
# Combined: (10, 20, 30, 20, 40)
# Count of 20: 2
# Index of 30: 2
# Is 40 present: True
