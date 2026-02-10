public class Main {
    public static void main(String[] args) {
        PaymentMethod card = new CardPayment();
        PaymentMethod payPall = new PayPalPayment();
        PaymentProcessor paymentProcessor = new PaymentProcessor();

        System.out.println("Task 1\n");
        paymentProcessor.process(card, 200);
        paymentProcessor.process(payPall, 200);

        System.out.println("Default");
        card.payWithFee(200, 50);

        System.out.println("\nTask 2\n");
        DailyReport dailyReport = new DailyReport();
        dailyReport.generate();

        System.out.println("\nTask 3\n");
        MultiNotifier multiNotifier = new MultiNotifier();
        multiNotifier.send("Hello World");
    }
}