# Purpose: Compare a global variable with a local variable inside a function.
college = "SVGPTC"


def show_details():
    department = "Computer Engineering"  # Local variable
    print("Inside function -> College:", college, "| Dept:", department)


print("=== Local and Global Variables ===")
show_details()
print("Outside function -> College:", college)

# Expected Output:
# === Local and Global Variables ===
# Inside function -> College: SVGPTC | Dept: Computer Engineering
# Outside function -> College: SVGPTC
