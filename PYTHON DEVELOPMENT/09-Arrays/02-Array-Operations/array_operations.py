# Purpose: Append, insert, remove, and reverse items in an integer array.
import array

nums = array.array("i", [10, 20, 30])
nums.append(40)
nums.insert(1, 15)
nums.remove(30)

print("=== Array Operations ===")
print("Updated array:", nums.tolist())
print("Sum of elements:", sum(nums))

# Expected Output:
# === Array Operations ===
# Updated array: [10, 15, 20, 40]
# Sum of elements: 85
