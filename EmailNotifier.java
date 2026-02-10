public interface EmailNotifier {
    default void send(String msg) {
        System.out.println("Sending via email: " + msg);
    }
}
