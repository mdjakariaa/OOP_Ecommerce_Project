package payments;

import exceptions.InvalidPaymentException;

public class CardPayment implements Payable {
    private String cardNumber;
    public CardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(double amount) throws InvalidPaymentException {
        if (amount <= 0) throw new InvalidPaymentException("Invalid amount");
        if (cardNumber == null || cardNumber.length() < 8) {
            throw new InvalidPaymentException("Invalid card number");
        }
        printReceipt(amount);
    }
}