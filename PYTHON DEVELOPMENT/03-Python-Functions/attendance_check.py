# Simple attendance percentage helper for diploma students.
def calculate_attendance(attended_classes, total_classes):
    if total_classes <= 0:
        return 0.0
    return round((attended_classes / total_classes) * 100, 2)


print("Attendance %:", calculate_attendance(42, 50))
