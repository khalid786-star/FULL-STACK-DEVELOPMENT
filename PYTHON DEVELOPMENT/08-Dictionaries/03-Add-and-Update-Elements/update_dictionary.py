# Purpose: Add new keys and update existing values in a dictionary.
book = {"title": "Python Basics", "price": 250}
print("=== Add and Update Dictionary ===")
print("Before:", book)

book["price"] = 280
book["author"] = "Rao"
print("After:", book)

# Expected Output:
# === Add and Update Dictionary ===
# Before: {'title': 'Python Basics', 'price': 250}
# After: {'title': 'Python Basics', 'price': 280, 'author': 'Rao'}
