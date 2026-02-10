public class DailyReport extends ReportGenerator {
    @Override
    protected void collectData() {
        System.out.println("Collecting data");
    }

    @Override
    protected void reportData() {
        System.out.println("Sending report");
    }
}