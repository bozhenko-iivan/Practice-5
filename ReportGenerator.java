public abstract class ReportGenerator {
    public final void generate() {
        System.out.println("Generating report");
        collectData();
        reportData();
        System.out.println("Done");
    }

    protected abstract void collectData();
    protected abstract void reportData();
}
