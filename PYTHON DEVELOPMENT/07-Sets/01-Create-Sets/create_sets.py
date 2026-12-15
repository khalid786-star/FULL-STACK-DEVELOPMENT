# Purpose: Show how sets automatically store unique unordered values.
numbers = {10, 20, 30, 20, 10, 40}

print("=== Create Sets ===")
print("Unique elements:", sorted(numbers))
print("Total unique items:", len(numbers))

# Expected Output:
# === Create Sets ===
# Unique elements: [10, 20, 30, 40]
# Total unique items: 4
