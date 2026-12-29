package smartAcademicCompanion;

import java.util.ArrayList;

public class Semester {
    private ArrayList<Student> students = new ArrayList<>();
    private boolean registrationOpen = true;

    public void closeRegistration(){
        registrationOpen=false;
    }
}
