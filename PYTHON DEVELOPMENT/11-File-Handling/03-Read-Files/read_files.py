# Purpose: Read text file contents line by line cleanly.
import os
import tempfile

temp_path = os.path.join(tempfile.gettempdir(), "py_read_demo.txt")
try:
    with open(temp_path, "w", encoding="utf-8") as f:
        f.write("HTML\nCSS\nPython\n")

    with open(temp_path, "r", encoding="utf-8") as f:
        lines = [line.strip() for line in f.readlines()]

    print("=== Read Files ===")
    print("Lines read:", lines)
finally:
    if os.path.exists(temp_path):
        os.remove(temp_path)

# Expected Output:
# === Read Files ===
# Lines read: ['HTML', 'CSS', 'Python']
