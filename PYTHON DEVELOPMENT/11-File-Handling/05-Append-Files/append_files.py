# Purpose: Append extra data to an existing file without erasing previous lines.
import os
import tempfile

temp_path = os.path.join(tempfile.gettempdir(), "py_append_demo.txt")
try:
    with open(temp_path, "w", encoding="utf-8") as f:
        f.write("Record 1: Java\n")
    with open(temp_path, "a", encoding="utf-8") as f:
        f.write("Record 2: Python\n")
    with open(temp_path, "r", encoding="utf-8") as f:
        print("=== Append Files ===")
        print(f.read().strip())
finally:
    if os.path.exists(temp_path):
        os.remove(temp_path)

# Expected Output:
# === Append Files ===
# Record 1: Java
# Record 2: Python
