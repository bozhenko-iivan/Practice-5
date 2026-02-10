public interface SmsNotifier {
    default void send(String msg) {
        System.out.println("Sending via sms: " + msg);
    }
}
