package payments;

public class CashPayment implements Payable {
    @Override
    public void pay(double amount) throws Exception {
        if (amount <= 0) throw new Exception("Invalid cash amount");
        printReceipt(amount);
    }
}