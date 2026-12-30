package smartAcademicCompanion;

public class Course {
    private String name;
    private int accreditedUnits;
    private int chaptersCount;
    private int totalLectures;
    private Professor professor;

    public String getName() {
        return name;
    }

    public Course(String name, int accreditedUnits, int chaptersCount, int totalLectures, Professor professor) {
        this.name = name;
        this.accreditedUnits = accreditedUnits;
        this.chaptersCount = chaptersCount;
        this.totalLectures = totalLectures;
        this.professor = professor;
    }

    public int calculateDifficulty() {
        if (accreditedUnits == 4) {
            return 3;
        } else if (accreditedUnits == 3) {
            if (chaptersCount > 10 || totalLectures > 16) {
                return 2;
            } else {
                return 1;
            }
        }
        return 0;
    }

    public int getReviewDays() {
        if (calculateDifficulty() == 3) {
            return 4;
        }
        return calculateDifficulty();
    }
}
