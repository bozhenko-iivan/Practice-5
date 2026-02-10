public class PaymentProcessor {
    public void process(PaymentMethod method, int amount) {
        System.out.println("Payment method: " + method.name());
        method.pay(amount);
        System.out.println("Successfully paid " + amount);
    }
}
