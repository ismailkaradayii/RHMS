import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Doctor {
    private String sickName;       
    private LocalDate date;        
    private String scheduleFollow; 

    
    private String doctorName;
    private List<String> comments;
    private List<LocalDate> reservations;

    public Doctor(String doctorName) {
        this.doctorName = doctorName;
        this.comments = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }


    public void addComment(String comment) {
        comments.add(comment);
        System.out.println("Doctor " + doctorName + " added comment: " + comment);
    }

    public void addReservation(LocalDate reservationDate, String sickName) {
        this.sickName = sickName;
        this.date = reservationDate;
        this.scheduleFollow = "Follow up visit for " + sickName + " on " + reservationDate;
        reservations.add(reservationDate);
        System.out.println("Reservation added for " + sickName + " on " + reservationDate);
    }

    
    public void writer(Alert alert, String recommendation) {
        String fullComment = "For alert " + alert.getAlertId() +
                ": " + recommendation;
        addComment(fullComment);
    }

    public String getDoctorName() {
        return doctorName;
    }

    public String getSickName() {
        return sickName;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getScheduleFollow() {
        return scheduleFollow;
    }
}
