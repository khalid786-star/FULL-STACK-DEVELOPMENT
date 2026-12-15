# Purpose: Demonstrate implicit and explicit type conversion (int, float, str).
num_int = 10
num_float = 4.5
implicit_sum = num_int + num_float

marks_text = "85"
bonus = 5
total_marks = int(marks_text) + bonus

print("=== Type Conversion ===")
print("Implicit int + float:", implicit_sum, "->", type(implicit_sum).__name__)
print("Explicit str to int sum:", total_marks, "->", type(total_marks).__name__)
print("Converted back to str:", str(total_marks))

# Expected Output:
# === Type Conversion ===
# Implicit int + float: 14.5 -> float
# Explicit str to int sum: 90 -> int
# Converted back to str: 90
