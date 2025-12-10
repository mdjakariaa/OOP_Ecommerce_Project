package payments;

public interface Payable {
    void pay(double amount) throws Exception;
    default void printReceipt(double amount) {
        System.out.println("Payment Successful. Amount: " + amount);
    }
}