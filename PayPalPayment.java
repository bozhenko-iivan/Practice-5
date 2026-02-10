public class PayPalPayment implements PaymentMethod{
    @Override
    public String name() {
        return "PayPal payment";
    }

    @Override
    public void pay(int amount) {
        System.out.println("Paying via PayPal " + amount);
    }
}
