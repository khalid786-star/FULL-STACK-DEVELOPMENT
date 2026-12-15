# Purpose: Stop searching a list as soon as the target value is found using break.
numbers = [10, 25, 30, 45, 60]
target = 30

print("=== break Statement ===")
for num in numbers:
    if num == target:
        print("Found target:", num, "-> stopping loop")
        break
    print("Checked:", num)

# Expected Output:
# === break Statement ===
# Checked: 10
# Checked: 25
# Found target: 30 -> stopping loop
