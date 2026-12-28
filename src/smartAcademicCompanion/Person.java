package smartAcademicCompanion;

public abstract class Person {
    private final String name;
    private final int id;

    public Person(String name, int id) {
        this.name = validateName(name);
        this.id = validateId(id);
    }

    private static int validateId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("الرقم التعريفي غير صحيح");
        }
        return id;
    }

    private static String validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("الأسم المدخل غير صحيح");
        }
        return name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public abstract void displayinfo();
}
