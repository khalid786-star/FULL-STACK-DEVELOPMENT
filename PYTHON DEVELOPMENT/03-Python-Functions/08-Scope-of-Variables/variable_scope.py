# Purpose: Show LEGB scope order and explicit global modification inside a function.
counter = 10


def increment_counter():
    global counter
    counter += 5
    local_msg = "Updated cleanly"
    print(local_msg, "-> counter inside:", counter)


print("=== Scope of Variables ===")
print("Initial counter:", counter)
increment_counter()
print("Final counter:", counter)

# Expected Output:
# === Scope of Variables ===
# Initial counter: 10
# Updated cleanly -> counter inside: 15
# Final counter: 15
