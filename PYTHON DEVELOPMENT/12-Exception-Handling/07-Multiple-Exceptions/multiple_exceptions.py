# Purpose: Handle multiple exception types using separate except handlers.
def divide_item(values, idx, divisor):
    try:
        return values[idx] / divisor
    except IndexError:
        return "Error: index not found"
    except ZeroDivisionError:
        return "Error: division by zero"


print("=== Multiple Exceptions ===")
print("Case 1 (IndexError):", divide_item([10, 20], 4, 2))
print("Case 2 (ZeroDivisionError):", divide_item([10, 20], 1, 0))

# Expected Output:
# === Multiple Exceptions ===
# Case 1 (IndexError): Error: index not found
# Case 2 (ZeroDivisionError): Error: division by zero
