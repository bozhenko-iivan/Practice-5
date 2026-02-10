public interface PaymentMethod {
    String name();
    void pay(int amount);

    default void payWithFee(int amount, int fee) {
        System.out.println("Paying with fee " + fee + " and amount " + amount);
        pay(amount + fee);
    }
}
