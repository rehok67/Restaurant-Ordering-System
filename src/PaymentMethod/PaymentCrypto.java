package PaymentMethod;

import PaymentTypes.Crypto;

public class PaymentCrypto implements PaymentMethod {
    private Crypto crypto;

    public PaymentCrypto(Crypto crypto) {
        this.crypto = crypto;
    }

    @Override
    public void pay(double price) {
        if (isValidAmount(price)) {
            crypto.setAmount(crypto.getAmount() - price);
            System.out.println("Paid " + price + " using Cryptocurrency.");
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    @Override
    public boolean isValidAmount(double amount) {
        if (crypto.getAmount() >= amount) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean isValid() {
        return crypto != null && crypto.getAmount() > 0;
    }
    
}
