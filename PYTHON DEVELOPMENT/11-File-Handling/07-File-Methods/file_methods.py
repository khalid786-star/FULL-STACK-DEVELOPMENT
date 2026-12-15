# Purpose: Use tell() and seek() to inspect and reposition the file cursor.
import os
import tempfile

temp_path = os.path.join(tempfile.gettempdir(), "py_methods_demo.txt")
try:
    with open(temp_path, "w", encoding="utf-8") as f:
        f.write("DiplomaCSE")
    with open(temp_path, "r", encoding="utf-8") as f:
        first_chunk = f.read(7)
        pos = f.tell()
        f.seek(0)
        full_text = f.read()

    print("=== File Methods (tell, seek) ===")
    print("First 7 chars:", first_chunk, "| Cursor at:", pos)
    print("After seek(0):", full_text)
finally:
    if os.path.exists(temp_path):
        os.remove(temp_path)

# Expected Output:
# === File Methods (tell, seek) ===
# First 7 chars: Diploma | Cursor at: 7
# After seek(0): DiplomaCSE
