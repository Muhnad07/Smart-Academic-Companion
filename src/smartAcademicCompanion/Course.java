package smartAcademicCompanion;

import java.util.ArrayList;

public class Course {
    private String name;
    private int accreditedUnits;
    private int chaptersCount;
    private int totalLectures;
    private Professor professor;
    private ArrayList<Chapter> chapters = new ArrayList<>();
    private ArrayList<Assignment> assignments = new ArrayList<>();
    private Exam exam;

    public Course(String name, int accreditedUnits, int chaptersCount, int totalLectures, Professor professor) {
        this.name = name;
        this.professor = professor;
        this.accreditedUnits = accreditedUnits;
        this.chaptersCount = chaptersCount;
        this.totalLectures = totalLectures;
        for (int i = 1; i <= chaptersCount; i++) {
            Chapter chapter = new Chapter(i, this);
        }
    }

    public String getName() {
        return name;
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

    public void addAssignment(String title, int dueDay) {
        Assignment assignment = new Assignment(title, dueDay);
        assignments.add(assignment);
    }

    public void addExam(int examDay) {
        Exam exam = new Exam(examDay);
    }
}
