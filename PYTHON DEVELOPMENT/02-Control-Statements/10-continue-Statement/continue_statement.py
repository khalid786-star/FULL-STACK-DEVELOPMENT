# Purpose: Skip printing multiples of 3 using the continue statement.
print("=== continue Statement (1 to 6, skip 3) ===")
for i in range(1, 7):
    if i == 3:
        continue
    print("Value:", i)

# Expected Output:
# === continue Statement (1 to 6, skip 3) ===
# Value: 1
# Value: 2
# Value: 4
# Value: 5
# Value: 6
