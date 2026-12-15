# Purpose: Apply common built-in string methods.
text = "  diploma computer engineering  "

print("=== String Methods ===")
print("Stripped:", text.strip())
print("Upper:", text.strip().upper())
print("Title:", text.strip().title())
print("Replaced:", text.strip().replace("engineering", "science"))

# Expected Output:
# === String Methods ===
# Stripped: diploma computer engineering
# Upper: DIPLOMA COMPUTER ENGINEERING
# Title: Diploma Computer Engineering
# Replaced: diploma computer science
