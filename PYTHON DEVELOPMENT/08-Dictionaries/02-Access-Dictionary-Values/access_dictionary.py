# Purpose: Retrieve dictionary values safely using key lookup and get().
subject_codes = {"Python": "CM401", "Java": "CM402", "DBMS": "CM403"}

print("=== Access Dictionary Values ===")
print("Python Code:", subject_codes["Python"])
print("Cloud Code (with default):", subject_codes.get("Cloud", "Not Assigned"))

# Expected Output:
# === Access Dictionary Values ===
# Python Code: CM401
# Cloud Code (with default): Not Assigned
