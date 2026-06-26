public class VaccineStock {
    // Encapsulation: Private access modifiers
    private String centreID;
    private String vacName;
    private String batch;
    private int qty;
    private String expiry;

    public VaccineStock(String centreID, String vacName, String batch, int qty, String expiry) {
        this.centreID = centreID;
        this.vacName = vacName;
        this.batch = batch;
        this.qty = qty;
        this.expiry = expiry;
    }

    // Mutators/Accessors
    public int getQty() { return qty; }
    public void setQty(int qty) { this.qty = qty; }
    public String getExpiry() { return expiry; }
    public String getCentreID() { return centreID; }
    public String getVacName() { return vacName; }
    public String getBatch() { return batch; }
}
