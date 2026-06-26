import java.io.*;

public class StockDataFile implements DataHandler {
    private final String STOCK_FILE = "stocks.txt";

    public boolean verifyCentreExists(String centreID) {
        // Stub: Assume centres "C01", "C02" exist. In real world, reads centres.txt
        return centreID.equals("C01") || centreID.equals("C02");
    }

    public boolean appendStock(VaccineStock stock) {
        try (FileWriter fw = new FileWriter(STOCK_FILE, true)) {
            fw.write(stock.getCentreID() + "|" + stock.getVacName() + "|" + stock.getBatch() + "|" + 
                     stock.getQty() + "|" + stock.getExpiry() + "\n");
            return true;
        } catch (IOException e) { return false; }
    }

    public int recalculateTotalInventory(String centreID) {
        int total = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(STOCK_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split("\\|");
                if (d[0].equals(centreID)) total += Integer.parseInt(d[3]);
            }
        } catch (IOException e) { }
        return total;
    }

    public int getMinimumThreshold() { return SystemConfig.getMinimumThreshold(); }
    
    public boolean clearLowStockAlert(String centreID) {
        // Logic to clear alert from system
        return true; 
    }
    
    @Override public void readData() {}
    @Override public void writeData() {}
}
