# Purpose: Print a right-angled star triangle using nested for loops.
rows = 4

print("=== Nested Loops Star Pattern ===")
for i in range(1, rows + 1):
    line = ""
    for j in range(i):
        line += "* "
    print(line.strip())

# Expected Output:
# === Nested Loops Star Pattern ===
# *
# * *
# * * *
# * * * *
