# Purpose: Demonstrate formatted output with print() and sample user input reading.
import io
import sys

# Sample input simulated cleanly for non-interactive verification
sample_input = "Kiran\n3\n"
original_stdin = sys.stdin
sys.stdin = io.StringIO(sample_input)
try:
    name = input()
    year = int(input())
finally:
    sys.stdin = original_stdin

print("=== Input and Output ===")
print(f"Student Name: {name}")
print(f"Study Year: {year}")

# Expected Output:
# === Input and Output ===
# Student Name: Kiran
# Study Year: 3
