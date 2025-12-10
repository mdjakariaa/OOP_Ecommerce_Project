package payments;

import exceptions.InvalidPaymentException;

public class WalletPayment implements Payable {
    private double balance;

    public WalletPayment(double balance) {
        this.balance = balance;
    }

    @Override
    public void pay(double amount) throws InvalidPaymentException {
        if (amount <= 0) throw new InvalidPaymentException("Invalid amount");
        if (balance < amount) throw new InvalidPaymentException("Insufficient wallet balance");
        balance -= amount;
        printReceipt(amount);
    }

    public double getBalance() { return balance; }
}