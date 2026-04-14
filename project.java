// Doctor Class
class Doctor {
    String name;
    String specialization;

    Doctor(String n, String s) {
        name = n;
        specialization = s;
    }

    void showDoctor() {
        System.out.println("Doctor: " + name + ", Specialization: " + specialization);
    }
}

// Patient Class
class Patient {
    String name;
    int age;

    Patient(String n, int a) {
        name = n;
        age = a;
    }

    void showPatient() {
        System.out.println("Patient: " + name + ", Age: " + age);
    }
}

// Appointment Class
class Appointment {
    Doctor doctor;
    Patient patient;
    String time;
    boolean booked;

    Appointment(Doctor d, Patient p, String t) {
        doctor = d;
        patient = p;
        time = t;
        booked = false;
    }

    void book() {
        if (!booked) {
            booked = true;
            System.out.println("Appointment Booked at " + time);
        } else {
            System.out.println("Already Booked!");
        }
    }

    void cancel() {
        if (booked) {
            booked = false;
            System.out.println("Appointment Cancelled");
        } else {
            System.out.println("No booking to cancel!");
        }
    }

    void showAppointment() {
        doctor.showDoctor();
        patient.showPatient();
        System.out.println("Time: " + time);
        System.out.println("Status: " + (booked ? "Booked" : "Available"));
    }
}

// Main Class
public class project {
    public static void main(String[] args) {

        Doctor d1 = new Doctor("Dr. Sharma", "Cardiologist");
        Patient p1 = new Patient("Rahul", 22);

        Appointment a1 = new Appointment(d1, p1, "10:00 AM");

        a1.showAppointment();
        a1.book();
        a1.showAppointment();
        a1.cancel();
        a1.showAppointment();
    }
}
