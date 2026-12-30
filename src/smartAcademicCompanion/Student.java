package smartAcademicCompanion;

import java.util.ArrayList;

public class Student extends Person {
    private ArrayList<Course> courses = new ArrayList<>();

    public Student(String name, int id) {
        super(name, id);
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void register(Course course, Semester semester) {
        semester.register(this, course);
    }

    public boolean isRegisteredIn(Course course) {
        for (Course course1 : courses) {
            if (course1 == course)
                return true;
        }
        return false;
    }

    @Override
    public void displayinfo() {
    }
}
