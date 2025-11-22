public class Patient {

    private String patientId;
    private String name;
    private String contact;
    private String medicalHistory;

    public Patient(String patientId, String name, String contact, String medicalHistory) {
        this.patientId = patientId;
        this.name = name;
        this.contact = contact;
        this.medicalHistory = medicalHistory;
    }

    public String getPatientId() {
        return patientId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getMedicalHistory() {
        return medicalHistory;
    }

    public void setMedicalHistory(String medicalHistory) {
        this.medicalHistory = medicalHistory;
    }

    @Override
    public String toString() {
        return "Patient{" +
                "patientId='" + patientId + '\'' +
                ", name='" + name + '\'' +
                ", contact='" + contact + '\'' +
                ", medicalHistory='" + medicalHistory + '\'' +
                '}';
    }
}
