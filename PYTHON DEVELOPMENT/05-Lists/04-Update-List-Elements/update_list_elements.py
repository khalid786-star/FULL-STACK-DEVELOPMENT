# Purpose: Modify single elements and slices inside a mutable Python list.
colors = ["Red", "Green", "Blue", "Yellow"]
print("=== Update List Elements ===")
print("Before:", colors)

colors[1] = "Dark Green"
colors[2:4] = ["Cyan", "Orange"]
print("After:", colors)

# Expected Output:
# === Update List Elements ===
# Before: ['Red', 'Green', 'Blue', 'Yellow']
# After: ['Red', 'Dark Green', 'Cyan', 'Orange']
