# Purpose: Inspect module-level global and function-level local namespace keys.
course = "Python"


def sample_scope():
    lab_room = 204
    print("Local namespace keys:", sorted(locals().keys()))


print("=== Namespaces Demo ===")
sample_scope()
print("Is 'course' in globals():", "course" in globals())

# Expected Output:
# === Namespaces Demo ===
# Local namespace keys: ['lab_room']
# Is 'course' in globals(): True
