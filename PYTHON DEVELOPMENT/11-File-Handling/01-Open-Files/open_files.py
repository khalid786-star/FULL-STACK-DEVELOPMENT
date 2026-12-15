# Purpose: Safely open a temporary text file using a context manager and inspect its state.
import os
import tempfile

temp_path = os.path.join(tempfile.gettempdir(), "py_open_demo.txt")
try:
    with open(temp_path, "w", encoding="utf-8") as f:
        f.write("Python File Demo\n")
        print("=== Open Files ===")
        print("File opened for writing. Closed inside with-block?", f.closed)
    print("Closed after with-block?", f.closed)
finally:
    if os.path.exists(temp_path):
        os.remove(temp_path)

# Expected Output:
# === Open Files ===
# File opened for writing. Closed inside with-block? False
# Closed after with-block? True
