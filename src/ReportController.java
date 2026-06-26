import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ReportController {
    private FileIO db = new FileIO();

    public DailyReport generateReport(String targetDate) {
        if (!validateDate(targetDate)) throw new IllegalArgumentException("Syntax Error: Date must follow dd/MM/yyyy format");

        try {
            List<Appointment> appts = db.readAppointments(targetDate);
            List<VaccineStock> stocks = db.readStockData();
            
            if (stocks == null) {
                handleMissingStockFile();
                stocks = new ArrayList<>(); 
            }
            
            if (appts.isEmpty()) flagEmptyAppointments(); 

            DailyReport reportObj = new DailyReport();
            
            return reportObj.calculateMetrics(appts, stocks);

        } catch (IOException e) {
            throw new RuntimeException("Critical Error: Data file corrupted. Report generation aborted.");
        }
    }

    private boolean validateDate(String date) {
        return date.equals("today") || date.matches("\\d{2}/\\d{2}/\\d{4}");
    }
    
    private void flagEmptyAppointments() { System.out.println("Warning: No transactional data found."); }
    private void handleMissingStockFile() { System.out.println("Warning: N/A - File Missing."); }
}