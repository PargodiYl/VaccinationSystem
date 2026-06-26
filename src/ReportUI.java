class ReportUI {
    private ReportController ctrl = new ReportController();

    // --- CLASS DIAGRAM METHODS ---
    public void requestDailyReport(String targetDate) {
        try {
            DailyReport report = ctrl.generateReport(targetDate);
            
            // Trigger A1: No Appointments Found warning
            if (report.getTotalBookings() == 0) {
                displayWarning();
            }

            renderTable(report);
            displayConfirmation();
            
        } catch (RuntimeException e) {
            displayError(e.getMessage());
        }
    }

    public void renderTable(DailyReport reportDataObj) {
        System.out.println("\n---------------------------------");
        System.out.println("         DAILY REPORT            ");
        System.out.println("---------------------------------");
        System.out.println("Total Bookings : " + reportDataObj.getTotalBookings());
        System.out.println("Remaining Stock: " + reportDataObj.getRemainingStock());
        System.out.println("---------------------------------");
    }

    public void displayError(String msg) {
        System.out.println("\n[ERROR] " + msg);
    }

    public void displayWarning() {
        System.out.println("\n[WARNING] No transactional data found for this date. Report will reflect zero values.");
    }

    public void displayConfirmation() {
        System.out.println("\n[SUCCESS] Report generation complete.");
    }
}