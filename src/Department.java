public class Department {
    private String name = "Not assigned";
    private Doctor[] doctors;

    public Department(String name, Doctor[] doctors) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        }
        this.doctors = doctors;
    }

    public void displayInfo() {
        System.out.println("Department: " + name);
        for (int i = 0; i < doctors.length; i++) {
            System.out.println("  " + doctors[i].getShortInfo() + ", " + doctors[i].getSpecialization());
        }
    }
}
