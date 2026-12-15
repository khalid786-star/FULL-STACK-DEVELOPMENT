# Purpose: Demonstrate tuple packing, unpacking, and variable swapping.
student = ("Khalid", 60, "CSE")
name, roll_no, branch = student

a = 5
b = 9
a, b = b, a

print("=== Tuple Assignment ===")
print("Unpacked -> Name:", name, "| Roll:", roll_no, "| Branch:", branch)
print("After swap -> a:", a, "| b:", b)

# Expected Output:
# === Tuple Assignment ===
# Unpacked -> Name: Khalid | Roll: 60 | Branch: CSE
# After swap -> a: 9 | b: 5
