public class MultiNotifier implements SmsNotifier, EmailNotifier {
    @Override
    public void send(String msg) {
        System.out.println("MultiNotifier");
        EmailNotifier.super.send(msg);
        SmsNotifier.super.send(msg);
        System.out.println("Message sent");
    }
}
