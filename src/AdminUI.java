import java.util.Scanner;

class AdminUI {
    private StockController stockCtrl = new StockController();
    private ReportUI reportUI = new ReportUI();

    // CLI helper menu (Translates CLI text to UML method calls)
    public void showMenu(Scanner sc) {
        System.out.println("\n--- Admin Dashboard ---");
        System.out.println("1. Manage Stock\n2. Generate Daily Report");
        int choice = Main.getIntInput(sc);

        if (choice == 1) {
            System.out.print("Centre ID: "); String cid = sc.next();
            System.out.print("Vaccine Name: "); String vName = sc.next();
            System.out.print("Batch Number: "); String batch = sc.next();
            System.out.print("Quantity: "); int qty = Main.getIntInput(sc);
            System.out.print("Expiry (dd/MM/yyyy): "); String exp = sc.next();
            
            // Calls the official UML Method
            submitNewStock(cid, vName, batch, qty, exp); 
        } 
        else if (choice == 2) {
            System.out.print("Enter target date (dd/MM/yyyy) or 'today': ");
            String date = sc.next();
            reportUI.requestDailyReport(date);
        }
    }

    // --- CLASS DIAGRAM METHODS ---
    public void submitNewStock(String centreID, String vacName, String batch, int qty, String expiry) {
        String result = stockCtrl.addStock(centreID, vacName, batch, qty, expiry);
        displayMessage(result);
    }

    public void displayMessage(String message) {
        System.out.println("\n[SYSTEM] " + message);
    }
}