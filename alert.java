public class Alert {

    private int alertId;
    private String severity;   
    private String message;
    private String status;     

    public Alert(int alertId, String severity, String message, String status) {
        this.alertId = alertId;
        this.severity = severity;
        this.message = message;
        this.status = status;
    }

    public int getAlertId() {
        return alertId;
    }

    public void setAlertId(int alertId) {
        this.alertId = alertId;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void markResolved() {
        this.status = "RESOLVED";
    }

    @Override
    public String toString() {
        return "Alert{" +
                "alertId=" + alertId +
                ", severity='" + severity + '\'' +
                ", message='" + message + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
