# Purpose: Inherit features from two parent classes in one child class.
class Academic:
    def academic_score(self):
        return 85


class Sports:
    def sports_bonus(self):
        return 5


class Result(Academic, Sports):
    def total_score(self):
        return self.academic_score() + self.sports_bonus()


print("=== Multiple Inheritance ===")
res = Result()
print("Total Score (Academic + Sports):", res.total_score())

# Expected Output:
# === Multiple Inheritance ===
# Total Score (Academic + Sports): 90
