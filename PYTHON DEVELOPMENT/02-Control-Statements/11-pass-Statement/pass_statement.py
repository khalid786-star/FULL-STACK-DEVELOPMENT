# Purpose: Show how pass acts as a placeholder inside an empty loop branch.
print("=== pass Statement ===")
for num in [1, 2, 3, 4]:
    if num == 2:
        pass  # Placeholder reserved for future logic
    else:
        print("Processed:", num)

# Expected Output:
# === pass Statement ===
# Processed: 1
# Processed: 3
# Processed: 4
