
class Patient {
    String name;
    int age;
    private double bloodPressure;

    static int totalPatients = 0;

    // Default constructor
    Patient() {
        this("Unknown", 0, 120);
    }

    // Parameterized constructor
    Patient(String name, int age, double bloodPressure) {
        this.name = name;
        this.age = age;
        setBloodPressure(bloodPressure);
        totalPatients++;
    }

    // Copy constructor
    Patient(Patient other) {
        this(other.name, other.age, other.bloodPressure);
    }

    // Static method
    static void patientCount() {
        System.out.println("Total Patients: " + totalPatients);
    }

    // Getter
    public double getBloodPressure() {
        return bloodPressure;
    }

    // Setter
    public void setBloodPressure(double bloodPressure) {
        if (bloodPressure > 0) {
            this.bloodPressure = bloodPressure;
        } else {
            System.out.println("Invalid blood pressure");
        }
    }

    void display() {
        System.out.println("Patient Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Blood Pressure: " + bloodPressure);
    }

    // Method overloading
    void logSymptom(String symptom) {
        System.out.println("Symptom: " + symptom);
    }

    void logSymptom(String symptom, int severity) {
        System.out.println("Symptom: " + symptom);
        System.out.println("Severity: " + severity + "/10");
    }

    void logSymptom(String symptom, double temperature) {
        System.out.println("Symptom: " + symptom);
        System.out.println("Temperature: " + temperature);
    }

    // Patient books an appointment
    Appointment bookAppointment(Doctor doctor, String date) {
        Appointment appointment =
                new Appointment(this, doctor, date);

        System.out.println(name + " booked an appointment.");

        return appointment;
    }
}


// Parent class
class Doctor {
    String name;
    String specialization;
    int age;

    final int hospitalId = 101;

    Doctor(String name, String specialization, int age) {
        this.name = name;
        this.specialization = specialization;
        this.age = age;
    }

    void login() {
        System.out.println("Doctor logged in");
    }

    void updateRecord() {
        System.out.println("Updating general doctor record");
    }

    final void hospitalRules() {
        System.out.println("Follow hospital rules");
    }

    void display() {
        System.out.println("Doctor Name: " + name);
        System.out.println("Specialization: " + specialization);
        System.out.println("Age: " + age);
    }
}


// Child class
class Cardiologist extends Doctor {

    Cardiologist(String name, String specialization, int age) {
        super(name, specialization, age);
    }

    // Method overriding
    @Override
    void login() {
        System.out.println("Cardiologist logged in");
    }

    // Overriding with super
    @Override
    void updateRecord() {
        super.updateRecord();
        System.out.println("Updating cardiology-specific record");
    }

    void performHeartCheckup() {
        System.out.println("Performing heart checkup");
    }
}


// Has-A relationship
class Appointment {
    Patient patient;
    Doctor doctor;
    String date;

    Appointment(Patient patient, Doctor doctor, String date) {
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
    }

    void displayDetails() {
        System.out.println("--- Appointment Details ---");
        System.out.println("Patient: " + patient.name);
        System.out.println("Doctor: " + doctor.name);
        System.out.println("Specialization: " + doctor.specialization);
        System.out.println("Date: " + date);
    }
}


public class Main {
    public static void main(String[] args) {

        // SESSION 1–5: Patient
        Patient p1 = new Patient();

        p1.display();
        p1.logSymptom("Headache");
        p1.logSymptom("Fever", 7);
        p1.logSymptom("Fever", 102.5);

        Patient p2 = new Patient("Sathvik", 21, 120);

        Patient p3 = new Patient(p2);

        p2.setBloodPressure(130);
        System.out.println("Updated BP: " + p2.getBloodPressure());

        Patient.patientCount();

        // SESSION 6: Appointment
        Doctor doctor1 = new Doctor("Dr. Rao", "Cardiology", 56);

        Appointment appointment = p2.bookAppointment(doctor1, "2026-12-05");

        appointment.displayDetails();

        // SESSION 7–8: Inheritance and overriding
        Cardiologist cardiologist = new Cardiologist("Dr. Kumar", "Cardiology", 45);

        cardiologist.display();
        cardiologist.login();
        cardiologist.updateRecord();
        cardiologist.performHeartCheckup();

        // final method and variable
        cardiologist.hospitalRules();

        System.out.println("Hospital ID: " + cardiologist.hospitalId);
    }
}
