# Purpose: Find elements present in set A but not in set B using difference().
registered = {"101", "102", "103", "104"}
submitted = {"101", "103"}
pending = registered.difference(submitted)

print("=== Set Difference ===")
print("Pending roll numbers:", sorted(pending))

# Expected Output:
# === Set Difference ===
# Pending roll numbers: ['102', '104']
