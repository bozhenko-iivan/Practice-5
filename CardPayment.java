public class CardPayment implements PaymentMethod {
    @Override
    public String name() {
        return "CreditCard payment";
    }

    @Override
    public void pay(int amount) {
        System.out.println("Paying with credit card " + amount);
    }
}
