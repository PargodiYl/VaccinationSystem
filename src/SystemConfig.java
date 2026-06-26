public class SystemConfig {
    private static int minimumStockThreshold = 50; // default threshold

    public static int getMinimumThreshold() { return minimumStockThreshold; }
    public static void setMinimumThreshold(int limit) { minimumStockThreshold = limit; }
}
