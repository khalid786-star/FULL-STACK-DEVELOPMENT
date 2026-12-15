# Purpose: Remove dictionary entries cleanly using pop() and del.
config = {"theme": "light", "font": "Arial", "temp": "unused"}
print("=== Remove Dictionary Elements ===")
print("Before:", config)

removed = config.pop("temp")
print("Removed value:", removed)
print("After:", config)

# Expected Output:
# === Remove Dictionary Elements ===
# Before: {'theme': 'light', 'font': 'Arial', 'temp': 'unused'}
# Removed value: unused
# After: {'theme': 'light', 'font': 'Arial'}
