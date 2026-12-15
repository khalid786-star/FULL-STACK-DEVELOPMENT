# Purpose: Slice ranges of items from a Python list.
nums = [10, 20, 30, 40, 50, 60]

print("=== List Slicing ===")
print("Original:", nums)
print("First three [:3]:", nums[:3])
print("Index 2 to 4 [2:5]:", nums[2:5])
print("Every second element [::2]:", nums[::2])

# Expected Output:
# === List Slicing ===
# Original: [10, 20, 30, 40, 50, 60]
# First three [:3]: [10, 20, 30]
# Index 2 to 4 [2:5]: [30, 40, 50]
# Every second element [::2]: [10, 30, 50]
