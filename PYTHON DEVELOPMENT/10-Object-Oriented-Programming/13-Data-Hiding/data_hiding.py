# Purpose: Use double-underscore private attributes in a class.
class ExamResult:
    def __init__(self, marks):
        self.__marks = marks  # Private attribute

    def show_marks(self):
        print("Secured Marks:", self.__marks)


res = ExamResult(91)
print("=== Data Hiding ===")
res.show_marks()
print("Direct attribute __marks visible publicly?", hasattr(res, "__marks"))

# Expected Output:
# === Data Hiding ===
# Secured Marks: 91
# Direct attribute __marks visible publicly? False
