package smartAcademicCompanion;

import java.util.ArrayList;

public class Semester {
    private ArrayList<Student> students = new ArrayList<>();
    private boolean registrationOpen = true;

    public boolean register(Student student, Course course) {
        if (registrationOpen) {
            if (student.isRegisteredIn(course)) {
                return false;
            }
            boolean found = false;
            for (Student student1 : students) {
                if (student1 == student) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                students.add(student);
            }
            student.addCourse(course);
            return true;
        }
        return false;
    }

    public void closeRegistration() {
        registrationOpen = false;
    }

    public ArrayList<Student> getStudentsOf(Course course) {
        ArrayList<Student> students1 = new ArrayList<>();
        for (Student student : students) {
            if (student.isRegisteredIn(course))
                students1.add(student);
        }
        return new ArrayList<>(students1);
    }
}
//تقريبا كملت كل شي يخص الكلاس هذا