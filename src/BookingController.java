import java.util.List;

public class BookingController {
    private DataStore db = new DataStore();
    private AuditLogger logger = new AuditLogger();

    public boolean checkActiveAppointment(String userID) {
        return db.hasActiveAppointment(userID);
    }
    public List<VaccinationCentre> getActiveCentres() { return db.retrieveActiveCentres(); }
    public List<String> getAvailableDates(String centreID) { return db.fetchDates(centreID); }
    public List<String> getAvailableTimeSlots(String centreID, String date) { return db.fetchTimeSlots(centreID, date); }

    public String processBooking(String userID, String centreID, String date, String timeSlot, String vaccineType) {
        int stock = db.getVaccineStock(centreID, vaccineType);
        if (stock <= 0) return "E1"; // Insufficient Vaccine Stock

        db.decrementStock(centreID, vaccineType, 1); // Inventory reservation

        Appointment apptObj = new Appointment(userID, centreID, date, timeSlot, vaccineType);
        boolean saved = db.saveAppointment(apptObj);

        if (!saved) {
            db.incrementStock(centreID, vaccineType, 1); // Rollback
            return "E2"; // Concurrent Booking Collision (I/O Error)
        }

        logger.logTransaction("Appointment Booked", apptObj);
        return apptObj.getApptID();
    }
}
