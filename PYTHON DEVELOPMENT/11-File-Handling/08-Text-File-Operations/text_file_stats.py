# Purpose: Count lines and words in a text file.
import os
import tempfile

temp_path = os.path.join(tempfile.gettempdir(), "py_stats_demo.txt")
try:
    with open(temp_path, "w", encoding="utf-8") as f:
        f.write("Python programming lab\nDiploma CSE students\n")

    with open(temp_path, "r", encoding="utf-8") as f:
        lines = f.readlines()

    word_count = sum(len(line.split()) for line in lines)
    print("=== Text File Operations ===")
    print("Total lines:", len(lines))
    print("Total words:", word_count)
finally:
    if os.path.exists(temp_path):
        os.remove(temp_path)

# Expected Output:
# === Text File Operations ===
# Total lines: 2
# Total words: 6
