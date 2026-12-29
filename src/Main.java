import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Patient p1 = new Patient("Aruzhan Sadykova", 25, "Flu", 5000);
        Patient p2 = new Patient("Daniyar Akhmetov", 40, "Asthma", 12000);
        Patient p3 = new Patient();
        p3.setName("Ivan Petrov");
        p3.setAge(33);
        p3.setDiagnosis("Migraine");

        Doctor d1 = new Doctor("Aigerim Nurlanova", 45, "Therapist", 400000);
        Doctor d2 = new Doctor("Sergey Kim", 38, "Neurologist", 450000);
        Doctor d3 = new Doctor();
        d3.setName("Marat Ospanov");
        d3.setAge(50);
        d3.setSpecialization("Pulmonologist");
        d3.setSalary(500000);

        Patient[] patients = {p1, p2, p3};
        Doctor[] doctors = {d1, d2, d3};
        Person[] people = {p1, p2, p3, d1, d2, d3};

        Department[] departments = {
                new Department("Therapy", new Doctor[]{d1, d3}),
                new Department("Neurology", new Doctor[]{d2})
        };

        Appointment[] appointments = {
                new Appointment(p1, d1, "10.01.2027", "10:00", "101"),
                new Appointment(p2, d3, "11.01.2027", "11:30", "205"),
                new Appointment(p3, d2, "12.01.2027", "15:00", "310")
        };

        System.out.println("All people:");
        for (int i = 0; i < people.length; i++) {
            people[i].displayInfo();
        }

        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);
        int choice = -1;

        while (choice != 0) {
            System.out.println();
            System.out.println("1 - Patients");
            System.out.println("2 - Doctors");
            System.out.println("3 - Departments");
            System.out.println("4 - Appointments");
            System.out.println("5 - Find person by ID");
            System.out.println("6 - Add charge");
            System.out.println("7 - Pay bill");
            System.out.println("8 - Update specialization");
            System.out.println("0 - Exit");
            System.out.print("Choose: ");
            choice = readInt(scanner);

            if (choice == 1) {
                for (int i = 0; i < patients.length; i++) {
                    patients[i].displayInfo();
                }
            } else if (choice == 2) {
                for (int i = 0; i < doctors.length; i++) {
                    doctors[i].displayInfo();
                }
            } else if (choice == 3) {
                for (int i = 0; i < departments.length; i++) {
                    departments[i].displayInfo();
                }
            } else if (choice == 4) {
                for (int i = 0; i < appointments.length; i++) {
                    appointments[i].displayInfo();
                }
            } else if (choice == 5) {
                System.out.print("ID: ");
                Person person = findPerson(people, readInt(scanner));
                if (person == null) {
                    System.out.println("Error: person not found");
                } else {
                    person.displayInfo();
                }
            } else if (choice == 6 || choice == 7) {
                System.out.print("Patient ID: ");
                Person person = findPerson(patients, readInt(scanner));
                if (person == null) {
                    System.out.println("Error: patient not found");
                } else {
                    Billable bill = (Patient) person;
                    System.out.print("Amount: ");
                    double amount = readDouble(scanner);
                    boolean success;
                    if (choice == 6) {
                        success = bill.addCharge(amount);
                    } else {
                        success = bill.payBill(amount);
                    }
                    if (success) {
                        System.out.println("Success");
                    } else {
                        System.out.println("Error: invalid amount");
                    }
                    person.displayInfo();
                }
            } else if (choice == 8) {
                System.out.print("Doctor ID: ");
                Person person = findPerson(doctors, readInt(scanner));
                if (person == null) {
                    System.out.println("Error: doctor not found");
                } else {
                    System.out.print("New specialization: ");
                    Doctor doctor = (Doctor) person;
                    if (doctor.setSpecialization(scanner.nextLine())) {
                        System.out.println("Success");
                    } else {
                        System.out.println("Error: specialization is blank");
                    }
                }
            } else if (choice != 0) {
                System.out.println("Error: wrong menu option");
            }
        }
        System.out.println("Goodbye!");
    }

    private static int readInt(Scanner scanner) {
        if (!scanner.hasNextInt()) {
            scanner.nextLine();
            return -1;
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private static double readDouble(Scanner scanner) {
        if (!scanner.hasNextDouble()) {
            scanner.nextLine();
            return -1;
        }
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }

    private static Person findPerson(Person[] people, int id) {
        for (int i = 0; i < people.length; i++) {
            if (people[i].getId() == id) {
                return people[i];
            }
        }
        return null;
    }
}
