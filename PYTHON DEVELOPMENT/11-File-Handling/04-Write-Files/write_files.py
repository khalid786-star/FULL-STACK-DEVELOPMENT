# Purpose: Write student records into a text file using write() and read back.
import os
import tempfile

temp_path = os.path.join(tempfile.gettempdir(), "py_write_demo.txt")
try:
    with open(temp_path, "w", encoding="utf-8") as f:
        chars = f.write("101,Asha,CSE\n102,Ravi,ECE\n")
    with open(temp_path, "r", encoding="utf-8") as f:
        saved = f.read().strip()

    print("=== Write Files ===")
    print("Characters written:", chars)
    print(saved)
finally:
    if os.path.exists(temp_path):
        os.remove(temp_path)

# Expected Output:
# === Write Files ===
# Characters written: 26
# 101,Asha,CSE
# 102,Ravi,ECE
