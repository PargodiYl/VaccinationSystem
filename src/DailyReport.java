import java.util.List;

public class DailyReport {
    private int totalBookings = 0;
    private int remainingStock = 0;

    public DailyReport calculateMetrics(List<Appointment> appointmentsList, List<VaccineStock> stockDataList) {
        
        // Calculate Total Bookings
        this.totalBookings = appointmentsList.size();
        
        // Calculate Remaining Stock
        this.remainingStock = 0;
        for (VaccineStock stock : stockDataList) {
            this.remainingStock += stock.getQty();
        }
        
        return this;
    }

    // Encapsulation Getters (Required to print the report UI)
    public int getTotalBookings() { 
        return totalBookings; 
    }
    
    public int getRemainingStock() { 
        return remainingStock; 
    }
}