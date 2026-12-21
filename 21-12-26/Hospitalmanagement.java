// Abstract Base Class
abstract class Patient {
    // Patient ID must remain unchanged after registration
    final String patientId;
    protected String name;

    // Constructor
    Patient(String patientId, String name) {
        this.patientId = patientId;
        this.name = name;
    }

    // Abstract method: Treatment charge differs by patient category
    public abstract double calculateTreatmentCharge();

    // Common display format - final so subclasses cannot alter it
    public final void displayPatientRecord() {
        System.out.println("----------------------------------------");
        System.out.println("Patient ID       : " + patientId);
        System.out.println("Patient Name     : " + name);
        System.out.println("Category         : " + this.getClass().getSimpleName());
        System.out.println("Treatment Charge : ₹" + calculateTreatmentCharge());
    }
}

// Subclass 1: Inpatient
class Inpatient extends Patient {
    private int daysAdmitted;
    private double roomChargePerDay;
    private double medicineCharge;

    Inpatient(String patientId, String name, int daysAdmitted, double roomChargePerDay, double medicineCharge) {
        super(patientId, name);
        this.daysAdmitted = daysAdmitted;
        this.roomChargePerDay = roomChargePerDay;
        this.medicineCharge = medicineCharge;
    }

    // Inpatient rule: (Room charge * days) + Medicine charge
    @Override
    public double calculateTreatmentCharge() {
        return (daysAdmitted * roomChargePerDay) + medicineCharge;
    }
}

// Subclass 2: Outpatient
class Outpatient extends Patient {
    private double consultationFee;
    private double testFee;

    Outpatient(String patientId, String name, double consultationFee, double testFee) {
        super(patientId, name);
        this.consultationFee = consultationFee;
        this.testFee = testFee;
    }

    // Outpatient rule: Consultation fee + Diagnostic test fee
    @Override
    public double calculateTreatmentCharge() {
        return consultationFee + testFee;
    }
}

// Driver Class
public class Hospitalmanagement {
    public static void main(String[] args) {
        // Parent references demonstrating runtime polymorphism
        Patient inpatient = new Inpatient("PAT-101", "Arjun Kumar", 4, 2500.0, 3200.0);
        Patient outpatient = new Outpatient("PAT-202", "Priya Sharma", 600.0, 1200.0);

        System.out.println("=== Hospital Patient Records ===");
        inpatient.displayPatientRecord();
        outpatient.displayPatientRecord();
    }
}