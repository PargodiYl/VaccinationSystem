public class Appointment {
    private String apptID, userID, centreID, date, timeSlot, vaccineType;

    public Appointment(String userID, String centreID, String date, String timeSlot, String vaccineType) {
        this.apptID = "APT-" + System.currentTimeMillis(); // Generate Unique ID
        this.userID = userID;
        this.centreID = centreID;
        this.date = date;
        this.timeSlot = timeSlot;
        this.vaccineType = vaccineType;
    }
    
    // For loading existing appointments
    public Appointment(String apptID, String userID, String centreID, String date, String timeSlot, String vaccineType) {
        this.apptID = apptID; this.userID = userID; this.centreID = centreID;
        this.date = date; this.timeSlot = timeSlot; this.vaccineType = vaccineType;
    }

    public String getApptID() { return apptID; }
    public String getUserID() { return userID; }
    public String getCentreID() { return centreID; }
    public String getDate() { return date; }
    public String getVaccineType() { return vaccineType; }
    public String getTimeSlot() { return timeSlot; }
}