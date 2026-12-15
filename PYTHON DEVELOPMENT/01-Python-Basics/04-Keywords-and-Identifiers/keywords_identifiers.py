# Purpose: Show valid Python identifiers and list Python reserved keywords cleanly.
import keyword

student_name = "Asha"
roll_no = 101

print("=== Keywords and Identifiers ===")
print("Valid identifiers -> student_name:", student_name, "| roll_no:", roll_no)
print("Total Python keywords:", len(keyword.kwlist))
print("First five keywords:", keyword.kwlist[:5])

# Expected Output:
# === Keywords and Identifiers ===
# Valid identifiers -> student_name: Asha | roll_no: 101
# Total Python keywords: ...
# First five keywords: ['False', 'None', 'True', 'and', 'as']
