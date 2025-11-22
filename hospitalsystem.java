import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class HospitalSystem {

    
    private String sickName;
    private String doctorName;
    private LocalDate date;

    
    private List<Patient> patients;
    private List<Doctor> doctors;
    private List<Alert> alerts;

    public HospitalSystem() {
        this.patients = new ArrayList<>();
        this.doctors = new ArrayList<>();
        this.alerts = new ArrayList<>();
    }

    
    public void addUser(Patient sick) {
        patients.add(sick);
        this.sickName = sick.getName();
        System.out.println("New patient added: " + sick.getName());
    }

    public void addDoctor(Doctor doctor) {
        doctors.add(doctor);
        this.doctorName = doctor.getDoctorName();
        System.out.println("New doctor added: " + doctor.getDoctorName());
    }

    
    public Alert takeInfo(Patient patient, String severity, String message) {
        this.sickName = patient.getName();
        this.date = LocalDate.now();

        Alert alert = new Alert(alerts.size() + 1, severity, message, "PENDING");
        alerts.add(alert);

        System.out.println("System received abnormal data for patient: " + patient.getName());
        System.out.println("Alert created: " + alert);

        return alert;
    }

    
    public void foundEmptyRez() {
        System.out.println("Checking patients without reservations...");

        for (Patient p : patients) {
            boolean hasReservation = doctors.stream()
                    .anyMatch(d -> p.getName().equals(d.getSickName()));

            if (!hasReservation) {
                System.out.println("No reservation found for patient: " + p.getName());
            }
        }
    }

    public List<Patient> getPatients() {
        return patients;
    }

    public List<Doctor> getDoctors() {
        return doctors;
    }

    public List<Alert> getAlerts() {
        return alerts;
    }
}
