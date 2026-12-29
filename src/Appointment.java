public class Appointment {
    private Patient patient;
    private Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        this.patient = patient;
        this.doctor = doctor;
        this.details = new AppointmentDetails(date, time, room);
    }

    public void displayInfo() {
        System.out.println("Patient: " + patient.getShortInfo());
        System.out.println("Doctor: " + doctor.getShortInfo() + ", " + doctor.getSpecialization());
        System.out.println(details);
        System.out.println();
    }
}
