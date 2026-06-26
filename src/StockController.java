import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class StockController {
    private StockDataFile db = new StockDataFile();

    public String addStock(String centreID, String vacName, String batch, int qty, String expiry) {
        if (!db.verifyCentreExists(centreID)) return "E1: Centre ID not found";
        if (!validateQuantity(qty)) return "E3: Quantity must be a strictly positive integer";
        if (!validateExpiry(expiry)) return "E2: Cannot add expired medical supplies";

        VaccineStock stockObj = new VaccineStock(centreID, vacName, batch, qty, expiry);
        db.appendStock(stockObj);

        int newTotal = db.recalculateTotalInventory(centreID);
        int limit = db.getMinimumThreshold();
        if (newTotal >= limit) {
            db.clearLowStockAlert(centreID);
        }
        return "Stock successfully updated and recorded.";
    }

    private boolean validateQuantity(int qty) { return qty > 0; }
    private boolean validateExpiry(String expiry) {
        try {
            LocalDate expDate = LocalDate.parse(expiry, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            return expDate.isAfter(LocalDate.now());
        } catch (Exception e) { return false; }
    }
}