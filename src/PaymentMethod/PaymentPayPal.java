package PaymentMethod;

import PaymentTypes.PayPal;

public class PaymentPayPal implements PaymentMethod {
    PayPal payPal;
    public PaymentPayPal(PayPal payPal) {
        this.payPal = payPal;
    }

    @Override
    public void pay(double price) {
        if (isValidAmount(price)) {
            payPal.setAmount(payPal.getAmount() - price);
            System.out.println("Paid " + price + " using PayPal.");
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    @Override
    public boolean isValidAmount(double amount) {
        if (payPal.getAmount() >= amount) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean isValid() {
        return payPal != null && payPal.getAmount() > 0;
    }

    
}
