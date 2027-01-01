package smartAcademicCompanion;

import java.util.ArrayList;

public class College {
    public static final int ACCUMULATION_LIMIT = 3;
    public static final int ABSENCE_LIMIT = 3;
    public static final int EXAM_NOTICE_DAYS = 10;
    private Semester semesters;
    private ArrayList<Student> students = new ArrayList<>();
    private ArrayList<Professor> professors = new ArrayList<>();
    private ArrayList<Course> courses = new ArrayList<>();

    public College() {
        semesters = new Semester();
    }

    public boolean isCourseExists(Course course) {
        for (Course course1 : courses) {
            if (course.getName().equals(course1.getName())) {
                return true;
            }
        }
        return false;
    }

    public boolean isProfessorExists(Professor professor) {
        for (Professor professor1 : professors) {
            if (professor1 == professor) {
                return true;
            }
        }
        return false;
    }

    public boolean isStudentExists(Student student) {
        for (Student student1 : students) {
            if (student1 == student) {
                return true;
            }
        }
        return false;
    }

    public void addCourse(String name, int accreditedUnits, int chaptersCount, int totalLectures, Professor professor) {
        Course course = new Course(name, accreditedUnits, chaptersCount, totalLectures, professor);
        if (!isCourseExists(course)) {
            courses.add(course);
        }
    }

    public void addProfessor(Professor professor) {
        if (!isProfessorExists(professor)) {
            professors.add(professor);
        }
    }

    public void addStudent(Student student) {
        if (!isStudentExists(student)) {
            students.add(student);
        }
    }
}
