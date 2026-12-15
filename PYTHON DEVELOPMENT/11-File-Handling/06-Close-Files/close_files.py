# Purpose: Explicitly call close() in a try-finally block to release file handles.
import os
import tempfile

temp_path = os.path.join(tempfile.gettempdir(), "py_close_demo.txt")
f = None
try:
    f = open(temp_path, "w", encoding="utf-8")
    f.write("Closed explicitly")
finally:
    if f is not None:
        f.close()
    print("=== Close Files ===")
    print("Is file handle closed?", f.closed if f else True)
    if os.path.exists(temp_path):
        os.remove(temp_path)

# Expected Output:
# === Close Files ===
# Is file handle closed? True
