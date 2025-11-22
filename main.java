import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        
        HospitalSystem system = new HospitalSystem();

        
        Doctor doctor = new Doctor("Dr. Princilla Olawale");
        system.addDoctor(doctor);

        Patient patient = new Patient(
                "P001",
                "Ismail Karadayi",
                "+90 533 836 9108",
                "Hypertension, Diabetes"
        );
        system.addUser(patient);

    
        Alert alert = system.takeInfo(
                patient,
                "HIGH",
                "Blood pressure is above the safe threshold."
        );

        
        doctor.writer(alert, "Increase daily monitoring and adjust medication.");
        alert.setStatus("SENT");

        
        doctor.addReservation(LocalDate.now().plusDays(7), patient.getName());

        
        system.foundEmptyRez();

        
        alert.markResolved();
        System.out.println("Final alert state: " + alert);
    }
}
