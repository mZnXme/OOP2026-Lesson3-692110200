public class StoreReport {
    String storeName;                    // must stay an instance field
    static int reportsPrinted = 0;       // must stay static

    StoreReport(String storeName) {
        this.storeName = storeName;
    }

    void printHeader() {
        System.out.println("=== " + storeName + " ===");
        reportsPrinted++;
    }

    void printFooter() {
        System.out.println("Reports printed: " + reportsPrinted);
    }

    static int getReportsPrinted() {     // must stay static
        return reportsPrinted;
    }

    public static void main(String[] args) {
        StoreReport r = new StoreReport("Campus Store");
        r.printHeader();
        r.printFooter();
    }
}
