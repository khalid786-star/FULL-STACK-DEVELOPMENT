# Purpose: Demonstrate write ('w'), append ('a'), and read ('r') file modes.
import os
import tempfile

temp_path = os.path.join(tempfile.gettempdir(), "py_modes_demo.txt")
try:
    with open(temp_path, "w", encoding="utf-8") as f:
        f.write("Line 1: Mode w\n")
    with open(temp_path, "a", encoding="utf-8") as f:
        f.write("Line 2: Mode a\n")
    with open(temp_path, "r", encoding="utf-8") as f:
        content = f.read().strip()

    print("=== File Modes (w, a, r) ===")
    print(content)
finally:
    if os.path.exists(temp_path):
        os.remove(temp_path)

# Expected Output:
# === File Modes (w, a, r) ===
# Line 1: Mode w
# Line 2: Mode a
